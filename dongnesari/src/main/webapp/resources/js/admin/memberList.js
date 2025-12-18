$(function () {
  const mypath = document.querySelector("meta[name='contextPath']").getAttribute("content");

  // 최초 페이지 로딩 시 1페이지 불러오기
  loadMemberList(1);

  // 검색 폼 제출시 1페이지부터 다시
  $('#searchForm').on('submit', function (e) {
    e.preventDefault();
    loadMemberList(1);
  });

  // 관리 버튼 클릭
  $(document).off('click', '.manage-btn').on('click', '.manage-btn', function () {
    const memId = $(this).data('id');
    window.location.href = `${mypath}/admin/memberdetail?loginId=${memId}`;
  });

  // 페이지네이션 클릭 이벤트 (동적 생성이므로 document에 위임)
  $(document).on('click', '.page-link', function (e) {
    e.preventDefault();
    const page = $(this).data('page');
    console.log("페이지네이션 클릭됨, page =", page);
    if (page) loadMemberList(page);
  });

  // 회원 리스트 불러오기(페이지 파라미터 추가)
  function loadMemberList(page) {
    const keyword = $('input[name="keyword"]').val();
    const condition = $('select[name="condition"]').val();
    const startAt = $('input[name="startAt"]').val();
    const endAt = $('input[name="endAt"]').val();

    $.ajax({
      url: `${mypath}/admin/memberlist.do`,
      method: 'POST',
      contentType: 'application/json',
      // **여기 반드시 page로 보내야 서버 DTO(page)와 일치함!!**
      data: JSON.stringify({
        keyword: keyword,
        condition: condition,
        startAt: startAt,
        endAt: endAt,
        page: page || 1
      }),
      dataType: 'json',
      success: function (data) {
        // 서버에서 내려주는 key명 정확히 맞추기!
        // 예시: { list: [...], totalCount: 23, pagination: {...} }
        const list = data.list;             // 배열: 회원 목록
        const totalCount = data.totalCount; // 전체 회원 수
        const p = data.pagination;          // PaginationVO 객체 (currentPage, startPage, ...)

        console.log("서버 응답 = ", data);  // 디버깅 필수

        // 회원 리스트 테이블 출력
        let html = '';
        if (!list || list.length === 0) {
          html = '<tr><td colspan="9" class="text-center">검색 결과가 없습니다.</td></tr>';
        } else {
          $.each(list, function (i, member) {
            html += `
              <tr>
                <td>${p ? (p.startRow + i) : (i + 1)}</td>
                <td>${member.loginId}</td>
                <td>${member.name}</td>
                <td>${member.nickname}</td>
                <td>${member.email}</td>
                <td>${member.address ? (member.address.baseAddr + " " + member.address.plusAddr) : ""}</td>
                <td>${member.joinAt ? member.joinAt.replace("T", " ") : ""}</td>
                <td>
					<button type="button" class="btn btn-admin-action manage-btn" data-id="${member.loginId}">
					  <i class="bi bi-person-gear"></i> 관리
					</button>
                </td>
              </tr>
            `;
          });
        }
        $('#memberList').html(html);

        // 전체 회원수 표시
        $("#totalCount").text(totalCount || 0);

        // 페이지네이션 그리기
        renderPagination(p);
      },
      error: function () {
        alert('회원 조회 중 오류가 발생했습니다.');
      }
    });
  }

  // 페이지네이션 UI 함수
  // 페이지네이션 UI 함수
  function renderPagination(p) {
    if (!p || p.totalPage < 2) {
      $("#pagination").html("");
      return;
    }
    let html = `<ul class="pagination justify-content-center pagination-lg my-2">`;

    // << 처음
    html += `<li class="page-item${p.currentPage === 1 ? ' disabled' : ''}">
      <a class="page-link px-2" href="#" data-page="1" aria-label="처음">
        <i class="bi bi-chevron-double-left"></i>
      </a>
    </li>`;
    // < 이전
    html += `<li class="page-item${p.currentPage === 1 ? ' disabled' : ''}">
      <a class="page-link px-2" href="#" data-page="${p.currentPage - 1}" aria-label="이전">
        <i class="bi bi-chevron-left"></i>
      </a>
    </li>`;

    // 페이지 번호들
    for (let i = p.startPage; i <= p.endPage; i++) {
      html += `<li class="page-item${i == p.currentPage ? " active" : ""}">
        <a class="page-link fw-bold" href="#" data-page="${i}" style="min-width:44px;">${i}</a>
      </li>`;
    }

    // > 다음
    html += `<li class="page-item${p.currentPage === p.totalPage ? ' disabled' : ''}">
      <a class="page-link px-2" href="#" data-page="${p.currentPage + 1}" aria-label="다음">
        <i class="bi bi-chevron-right"></i>
      </a>
    </li>`;
    // >> 끝
    html += `<li class="page-item${p.currentPage === p.totalPage ? ' disabled' : ''}">
      <a class="page-link px-2" href="#" data-page="${p.totalPage}" aria-label="끝">
        <i class="bi bi-chevron-double-right"></i>
      </a>
    </li>`;

    html += `</ul>`;
    $("#pagination").html(html);
  }
  
  
});
