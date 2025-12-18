$(function () {
	
	const statusMap = {
  	    ACTIVE: '[공개]활성',
  	    DELETE: '[회원]삭제',
  	    HIDE: '[회원]숨김',
  	    ADMDEL: '[관리]삭제',
  	    ADMHIDE: '[관리]숨김'
  	  };
	  
	  const progressMap = {
	    UNREAD: '처리전',
	    TRANSFER: '이관',
	    DONE: '처리됨',
	    REJECT: '반려됨'
	  };
  // jQuery가 잘 로드됐는지 확인
  console.log("jQuery 로딩 확인:", typeof $);

  let currentPage = 1; //페이지 리로딩용 전역 변수로 선언
  let selectedPostId = null; // 외부 변수로 postId 저장

  // 문서가 다 불러졌을 때 실행할 코드
  loadPage(1);

  // 검색폼에서 제출(submit)될 때 1페이지부터 다시 조회
  $("#postSearchForm").on("submit", function (e) {
    e.preventDefault(); // 폼 기본 동작(새로고침) 막기
    loadPage(1);
  });

  // 게시글 데이터 요청 함수 (페이지 번호에 따라 요청 범위 다름)
  function loadPage(page) {
    currentPage = page;  // 전역값 갱신

    const pageSize = 10;  // 한 페이지당 10개씩 보여줌
	const searchType = 'facility';

    // 검색조건 + 페이징 정보 담기
    const searchData = {
      page: page,
      pageSize: pageSize,
      keyword: $("#keyword").val(),
      searchType: $("#searchType").val(),
      rptCategoryId: $("#rptCategoryId").val(),
      rptSubCategoryId: $("#rptSubCategoryId").val(),
      postStat: $("#postStat").val(),
      startDate: $("#startDate").val(),
      endDate: $("#endDate").val(),
	  type: searchType
    };

    // AJAX로 서버에 게시글 요청
    $.ajax({
      url: "/dongnesari/admin/reportpostlist.do",
      method: "POST",
      data: searchData,
      success: function (res) {
        console.log("응답 데이터:", res);

        const postList = res.postList || [];      // 게시글 목록
        const totalCount = res.totalCount || 0;   // 전체 게시글 수

        console.log("게시글 수:", postList.length);

        // 테이블 그리기
        drawPostTable(postList);

        // 페이지네이션 그리기
        drawPagination(totalCount, page, pageSize);
      },
      error: function (xhr, status, err) {
        alert("게시글 불러오기 실패: " + err);
        console.error(xhr.responseText);
      }
    });
  }

  // 테이블에 게시글 데이터 채우기
  function drawPostTable(list) {
    const tbody = $("#postTable tbody");

    if (tbody.length === 0) {
      alert("⚠️ tbody 요소가 없습니다. postTable id 확인해보세요!");
      return;
    }

    tbody.empty(); // 기존 내용 지우기

    // 게시글이 없을 경우 안내 문구 추가
    if (!list || list.length === 0) {
      tbody.append("<tr><td colspan='7'>게시글이 없습니다.</td></tr>");
      return;
    }

    // 각 게시글 정보를 <tr> 태그로 만들어서 테이블에 추가
    list.forEach(function (post) {

      //문자열(특수문자)오류 제거용 변수 
      // 오류 내용 : Uncaught SyntaxError: Failed to execute 'appendChild' on 'Node': Invalid or unexpected token
      const safe = (val) => (val == null ? "" : String(val).replaceAll("<", "&lt;").replaceAll(">", "&gt;"));

	  
	  
      const row = `
        <tr>
          <td>${safe(post.postId)}</td>
          <td><a href="#" class="post-link" data-id="${post.postId}">${safe(post.postTitle)}</a></td>
          <td>${safe(post.nickname)}</td>
		  <td>${safe(post.rptCategoryName)}</td>
		  <td>${safe(post.rptSubCategoryName)}</td>
          <td>${safe(post.createAt)}</td>
		  <td>
		  <button class="btn ${post.progress} progress-btn" data-id="${post.postId}">
		  ${safe(progressMap[post.progress] || post.progress)}
		  </button>
		  </td>
          <td>${safe(statusMap[post.postStat] || post.postStat)}</td>
          <td>
            <button class="btn btn-danger delete-btn" data-id="${post.postId}">삭제</button>
          </td>
        </tr>
      `;
      tbody.append(row); // 테이블에 행 추가
    });

    // 게시글 제목 클릭 시 상세페이지를 content 영역에 불러오기
    // 기존 링크 이동 방식이 아니라, adminMain.jsp 내부 전환 구조로 유지
    $(".post-link").off("click").on("click", function (e) {
      e.preventDefault();
      const postId = $(this).data("id");
      $("#content").load(`/dongnesari/admin/postdetail?postId=${postId}`);
    });

    // 삭제 버튼 클릭 시 모달 열기
    $(".delete-btn").off("click").on("click", function () {
      selectedPostId = $(this).data("id");
      $("#deleteModal").fadeIn();
	  document.getElementById("progressModal").style.display = "none";
    });
	
    // 진행상태 버튼 클릭 시 모달 열기
    $(".progress-btn").off("click").on("click", function () {
      selectedPostId = $(this).data("id");
      $("#progressModal").fadeIn();
	  document.getElementById("deleteModal").style.display = "none";
    });
  }

  
  // 페이지네이션 버튼 동적으로 생성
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

  // 삭제 모달 열기
  window.openDeleteModal = function (postId) {
	document.getElementById("deleteModal").style.display = "block";
    selectedPostId = postId;
  }

  // 삭제 모달 닫기
  window.closeModal = function () {
    selectedPostId = null;
    document.getElementById("deleteModal").style.display = "none";
  }

  // 삭제 상태 전송
  window.submitDeleteStatus = function (status) {
    if (!selectedPostId) return;

    $.ajax({
      type: "POST",
      url: "/dongnesari/admin/adminpostdelete.do",
      data: {
        postId: selectedPostId,
        postStat: status
      },
      success: function (res) {
        if (res.success) {
          alert("게시글 처리 완료");
          loadPage(currentPage);
        } else {
          alert("삭제 실패: " + (res.message || "서버 오류"));
        }
        window.closeModal();
      },
      error: function () {
        alert("서버 오류 발생");
        window.closeModal();
      }
    });
  }
  
  // 처리 모달 열기
  window.openProgressModal = function (postId) {
	document.getElementById("progressModal").style.display = "block";
    selectedPostId = postId;    
  }

  // 처리 모달 닫기
  window.closeProgressModal = function () {
    selectedPostId = null;
    document.getElementById("progressModal").style.display = "none";
  }

  // 처리 상태 전송 - > 수정중
  window.submitProgressStatus = function (status) {
    if (!selectedPostId) return;
	console.log(status);

    $.ajax({
      type: "POST",
      url: "/dongnesari/admin/switchprogress.do",
      data: {
        postId: selectedPostId,
        postStat: status,
		adminReply : $('#adminReply').val()
      },
      success: function (response) {
        if (response.status === 'ok') {
          alert(selectedPostId + '번 글의 상태가 ' + progressMap[status] + '로 변경되었습니다.');
          loadPage(currentPage);
        } else {
          alert("변경 실패: " + (response.message || "서버 오류"));
        }
        window.closeProgressModal();
      },
      error: function () {
        alert("서버 오류 발생");
        window.closeModal();
      }
    });
  }

});
