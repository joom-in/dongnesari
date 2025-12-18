$(function () {

  let currentPage = 1;
  const pageSize = 10;

  // 첫 로딩 시 공지 목록 불러오기
  loadPage(1);

  // 검색폼 제출 시 1페이지부터 다시 조회
  $("#noticeSearchForm").on("submit", function (e) {
    e.preventDefault();
    loadPage(1);
  });

  // 전체 선택/해제
  $("#checkAll").on("click", function () {
    $(".row-checkbox").prop("checked", this.checked);
  });

  // 선택 삭제 버튼 클릭
  $("#content").on("click", "#deleteSelectedBtn", function () {
    const selectedIds = $('.row-checkbox:checked').map(function () {
      return $(this).val();
    }).get();

    if (selectedIds.length === 0) {
      alert("삭제할 항목을 선택하세요.");
      return;
    }

    if (!confirm(`${selectedIds.length}개 공지사항을 삭제하시겠습니까?`)) return;

    $.ajax({
      url: "/dongnesari/admin/noticedelete.do",
      method: "POST",
      contentType: "application/json",
      data: JSON.stringify(selectedIds),
      success: function (res) {
        if (res === "success") {
          alert("삭제 성공");
          loadPage(currentPage); // 현재 페이지 새로고침
        } else {
          alert("삭제 실패");
        }
      },
      error: function () {
        alert("서버 오류가 발생했습니다.");
      }
    });
  });

  // 공지사항 목록 요청
  function loadPage(page) {
    currentPage = page;

    const searchData = {
      page: page,
      pageSize: pageSize,
      keyword: $("#keyword").val(),
      searchField: $("#searchField").val(),
      categoryId: $("#categoryId").val(),
      isUsing: $("#isUsing").val(),
      startDate: $("#startDate").val(),
      endDate: $("#endDate").val()
    };

    $.ajax({
      url: "/dongnesari/admin/noticelist.do",
      method: "POST",
      dataType: "json",
      data: searchData,
      success: function (data) {
        console.log("✅ 공지사항 응답 데이터:", data);

        const noticeList = data.noticeList || [];
        const totalCount = data.totalCount || 0;

        drawNoticeTable(noticeList);
        drawPagination(totalCount, currentPage, pageSize);
      },
      error: function (xhr) {
        console.error("❌ 공지사항 로딩 실패:", xhr.responseText);
        alert("공지사항을 불러오는 데 실패했습니다.");
      }
    });
  }

  // 테이블에 공지사항 출력
  function drawNoticeTable(list) {
    const $tbody = $("#noticeTable tbody").empty();

    if (!list || list.length === 0) {
      $tbody.html("<tr><td colspan='8'>📭 등록된 공지사항이 없습니다.</td></tr>");
      return;
    }

    list.forEach(function (notice) {
      const {
        noticeId = "-",
        noticeTitle = "-",
        createAt = "-",
        isUsing = "N",
        categoryName,
        admName
      } = notice;

      const isUsingText = isUsing === 'Y' ? '<span class="notice-state-badge">ON</span>' : '<span class="notice-state-badge off">OFF</span>';
      const category = categoryName || '카테고리 없음';
      const admin = admName || '관리자 미지정';
      const toggleBtnText = isUsing === 'Y' ? '비활성화' : '활성화';
      const nextStatus = isUsing === 'Y' ? 'N' : 'Y';

      const tr = `
        <tr data-notice-id="${noticeId}">
          
          <td>${noticeId}</td>
          <td>${category}</td>
          <td>
            <a href="/dongnesari/admin/noticedetail?noticeId=${noticeId}" class="text-decoration-none text-primary">
              ${noticeTitle}
            </a>
          </td>
          <td>${admin}</td>
          <td>${createAt}</td>
          <td>${isUsingText}</td>
          <td>
            <button class="btn btn-sm btn-outline-${isUsing === 'Y' ? 'danger' : 'success'} status-toggle-btn"
                    data-status="${nextStatus}">
              ${toggleBtnText}
            </button>
          </td>
		  <td><input type="checkbox" class="row-checkbox" value="${noticeId}"></td>
        </tr>
      `;
      $tbody.append(tr);
    });
  }

  // 사용 여부 상태 변경 버튼 이벤트
  $("#noticeTable").on("click", ".status-toggle-btn", function () {
    const $btn = $(this);
    const $tr = $btn.closest("tr");
    const noticeId = $tr.data("notice-id");
    const newStatus = $btn.data("status");

    if (!confirm(`정말로 이 공지사항을 '${newStatus === 'Y' ? '사용' : '미사용'}' 상태로 변경하시겠습니까?`)) {
      return;
    }

    $.ajax({
      url: "/dongnesari/admin/noticestatus.do",
      method: "POST",
      data: {
        noticeId: noticeId,
        isUsing: newStatus
      },
      success: function (res) {
        if (res === "success") {
          alert("✅ 상태가 변경되었습니다.");
          loadPage(currentPage); // 상태 변경 후 새로고침
        } else {
          alert("⚠️ 상태 변경 실패: " + res);
        }
      },
      error: function (xhr) {
        console.error("❌ 상태 변경 오류:", xhr.responseText);
        alert("서버 오류로 상태 변경에 실패했습니다.");
      }
    });
  });

  // 페이지네이션 버튼 생성
  function drawPagination(totalCount, currentPage, pageSize) {
    const pageCount = Math.ceil(totalCount / pageSize);
    const $pagination = $("#pagination");
    $pagination.empty();

    if (pageCount <= 1) return;

    const maxButtons = 5;
    const half = Math.floor(maxButtons / 2);
    let startPage = Math.max(1, currentPage - half);
    let endPage = Math.min(pageCount, currentPage + half);

    if (endPage - startPage + 1 < maxButtons) {
      if (startPage === 1) {
        endPage = Math.min(pageCount, startPage + maxButtons - 1);
      } else if (endPage === pageCount) {
        startPage = Math.max(1, endPage - maxButtons + 1);
      }
    }

    if (currentPage > 1) {
      const prevBtn = $("<button>")
        .text("◀ 이전")
        .addClass("btn btn-sm btn-outline-secondary mx-1")
        .on("click", function () {
          loadPage(currentPage - 1);
        });
      $pagination.append(prevBtn);
    }

    for (let i = startPage; i <= endPage; i++) {
      const btn = $("<button>")
        .text(i)
        .addClass("btn btn-sm btn-outline-primary mx-1")
        .toggleClass("active", i === currentPage)
        .on("click", function () {
          loadPage(i);
        });
      $pagination.append(btn);
    }

    if (currentPage < pageCount) {
      const nextBtn = $("<button>")
        .text("다음 ▶")
        .addClass("btn btn-sm btn-outline-secondary mx-1")
        .on("click", function () {
          loadPage(currentPage + 1);
        });
      $pagination.append(nextBtn);
    }
  }

});
