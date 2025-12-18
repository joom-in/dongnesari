<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>관리자페이지 회원 리스트 조회</title>
<meta name="viewport" content="width=device-width, initial-scale=1">
<meta name="contextPath" content="<%=request.getContextPath()%>">
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
<link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css" rel="stylesheet">

<style>
body {
  background: #fff7ea;
  font-family: 'Noto Sans KR', 'Apple SD Gothic Neo', sans-serif;
  margin: 0;
  padding: 0;
}
.bg-box-wrap {
  background: #fff;
  border-radius: 36px;
  box-shadow: 0 8px 40px 0 rgba(255,168,0,0.10), 0 3px 14px 0 rgba(100,100,100,0.04);
  padding: 3.2rem 2.6rem 2.5rem 2.6rem;
  margin: 50px auto 46px auto;
  width: 98vw;
  max-width: 1500px;   /* ⭐️ 최대폭 넓힘 */
  min-width: 320px;
  transition: padding-left 0.33s;
  box-sizing: border-box;
  overflow-x: visible; /* ⭐️ 가로 스크롤 막기 */
}
@media (max-width: 1399px) {
  .bg-box-wrap { max-width: 100vw; padding: 1.6rem 0.6rem; }
}
@media (max-width: 991px) {
  .main-content-area { padding-left: 0 !important; }
  .bg-box-wrap { max-width: 100vw; border-radius: 16px; }
}
@media (max-width: 767px) {
  .bg-box-wrap { padding: 1rem 0.2rem; margin: 10px 0; }
  .table { font-size: 0.93rem; }
  h2, h5 { font-size: 1.04rem; }
}
.card {
  border-radius: 20px;
  border: 2px solid #ffecd3;
  background: #fffefb;
  box-shadow: 0 6px 28px 0 rgba(255,168,0,0.11), 0 1.5px 4px 0 rgba(100,100,100,0.04);
}
.card .form-label { color: #ff8800; font-weight: 500; letter-spacing: -0.3px; }
.card .btn-outline-secondary,
.card .btn-primary { border-radius: 12px; font-weight: 500; }
.card .btn-outline-secondary { border: 1.4px solid #ffa724; color: #ffa724; background: #fffdfa; transition: background 0.16s, color 0.14s; }
.card .btn-outline-secondary:hover,
.card .btn-outline-secondary:active { background: #ffa724; color: #fff; }
.card .btn-primary { background: linear-gradient(90deg,#ffb94a 0%,#ffa724 100%); border: none; color: #fff; box-shadow: 0 2px 10px 0 rgba(255,168,0,0.08); transition: background 0.17s; }
.card .btn-primary:hover { background: linear-gradient(90deg,#ffa724 10%,#ff8800 100%); color: #fff; }

.table-responsive { /* 데스크탑에서는 가로 스크롤 제거 */
  overflow-x: unset !important;
}
.table {
  width: 100%;
  min-width: 1100px;     /* 표가 너무 줄어들지 않게(데스크탑 기준) */
  /* max-width 제거 */
  background: #fffef9;
  border-radius: 16px;
  box-shadow: 0 3px 16px 0 rgba(255,168,0,0.11);
  overflow: visible;
  border: 2px solid #ffecd3;
  table-layout: fixed;
}
.table th, .table td {
  vertical-align: middle;
  border-top: none;
  border-bottom: 1.2px solid #ffe7c7;
  background: none;
  font-size: 1.06rem;
  color: #7d551a;
  white-space: nowrap;
  text-align: center;
  padding: 1.05em 0.65em;  /* 좀 더 넓게 */
  overflow: hidden;
  text-overflow: ellipsis;
}
.table thead th {
  background: #ffefda;
  color: #ff8800;
  font-weight: 600;
  border-bottom: 2px solid #ffecd3;
  font-size: 1.08em;
}
.table-hover tbody tr:hover {
  background: #fff7ea !important;
  box-shadow: 0 2px 18px 0 rgba(255,168,0,0.12);
  transition: background 0.18s, box-shadow 0.18s;
}
.table tr:last-child td { border-bottom: none; }

#pagination {
  display: flex;
  justify-content: center;
  padding: 1.2rem 0 0.3rem 0;
}
.page-link {
  color: #ffa724;
  border-radius: 8px !important;
  margin: 0 2px;
  border: 1px solid #ffe2b8;
}
.page-link:hover, .page-item.active .page-link {
  background: linear-gradient(90deg,#ffa724 20%,#ffbb42 100%);
  color: #fff;
  border-color: #ffb94a;
}

h2, h5 {
  color: #ff8800;
  font-weight: bold;
  letter-spacing: -1px;
}
h5 { margin-top: 8px; }

/* 사이드바 있는 레이아웃 대응 (예시: 아이콘모드 72px, 펼침 220px) */
.main-content-area {
  transition: padding-left 0.33s;
  /* 아래 padding-left는 JS에서 동적으로 조절해도 됨! */
}
@media (max-width: 991px) {
  .main-content-area { padding-left: 0 !important; }
  .bg-box-wrap { max-width: 100%; }
}

/* 관리 버튼 스타일 */
.btn-admin-action {
  background: linear-gradient(90deg,#ffb94a 0%,#ffa724 100%);
  color: #fff !important;
  border: none;
  font-weight: 500;
  border-radius: 1.5em;
  padding: 0.37em 1.15em;
  font-size: 0.97em;
  min-width: 82px;
  height: 2.2em;
  white-space: nowrap;
  box-shadow: 0 2px 8px 0 rgba(255,168,0,.07);
  display: inline-flex;
  align-items: center;
  justify-content: center;
  transition: background 0.13s;
}
.btn-admin-action:last-child { margin-right: 0; }
.btn-admin-action:hover {
  background: linear-gradient(90deg,#ffa724 30%,#ff8800 100%);
  color: #fff !important;
  filter: brightness(1.04);
  box-shadow: 0 2px 12px 0 rgba(255,168,0,0.17);
}

/* 표 안 버튼 맞춤 */
.table th, .table td {
  white-space: nowrap;   /* 줄바꿈 X */
  text-align: center;    /* 모두 가운데 정렬 */
  vertical-align: middle;
}


</style>
</head>

<body>
<!-- 👇🏻 layout에서는 main-content-area에 사이드바+컨텐츠 영역을 wrap해주고, 이 jsp는 box만 출력 -->
<div class="main-content-area">
  <div class="bg-box-wrap">
    <h2 class="mb-4"><i class="bi bi-people"></i> 회원 리스트 조회</h2>
    <!-- 검색 필터 영역 -->
    <div class="card mb-4 p-4">
      <div class="card-body p-0">
        <form id="searchForm" class="row g-3 align-items-end">
          <!-- 가입일 직접 입력 -->
          <div class="col-md-2">
            <label for="startAt" class="form-label">시작일</label>
            <input type="date" class="form-control" id="startDate" name="startAt">
          </div>
          <div class="col-md-2">
            <label for="endAt" class="form-label">종료일</label>
            <input type="date" class="form-control" id="endDate" name="endAt">
          </div>
          <!-- 가입일 범위 선택 버튼 -->
          <div class="col-md-4">
            <label class="form-label">가입일 범위</label>
            <div class="d-flex flex-wrap gap-2">
              <button type="button" class="btn btn-outline-secondary date-range-btn" data-range="1">1개월</button>
              <button type="button" class="btn btn-outline-secondary date-range-btn" data-range="3">3개월</button>
              <button type="button" class="btn btn-outline-secondary date-range-btn" data-range="6">6개월</button>
              <button type="button" class="btn btn-outline-secondary date-range-btn" data-range="12">1년</button>
            </div>
          </div>
          <div class="col-md-3"></div>
          <!-- 검색어 -->
          <div class="col-md-3">
            <label for="keyword" class="form-label">검색어 입력</label>
            <input type="text" class="form-control" id="keyword" name="keyword" placeholder="검색어를 입력하세요">
          </div>
          <!-- 검색 조건 + 입력 -->
          <div class="col-md-3">
            <label for="condition" class="form-label">검색 조건</label>
            <select class="form-select" id="searchField" name="condition">
              <option value="name">이름</option>
              <option value="login_id">아이디</option>
              <option value="nickname">닉네임</option>
              <option value="email">이메일</option>
              <option value="full_addr">주소</option> 
            </select>
          </div>
          <!-- 회원유형 선택 -->
          <div class="col-md-2">
            <label for="memberType" class="form-label">회원 유형</label>
            <select class="form-select" id="memberType" name="memberType">
              <option value="">전체</option>
              <option value="일반">일반</option>
              <option value="카카오">카카오</option>
            </select>
          </div>
          <!-- 검색 버튼 -->
          <div class="col-md-2">
            <button type="submit" class="btn btn-primary w-100">검색</button>
          </div>
        </form>
      </div>
    </div>
    
    <!-- 회원수 표시 -->
    <div class="d-flex justify-content-between align-items-center my-3">
      <h5 class="mb-0"><i class="bi bi-123"></i> 전체 회원수: <span id="totalCount" style="color:#f38b18;">0</span>명</h5>
    </div>
  
    <!-- 회원 조회 리스트 -->
    <div class="table-responsive">
	  <table class="table table-hover align-middle">
	    <colgroup>
	      <col style="width: 6%;">
	      <col style="width: 13%;">
	      <col style="width: 11%;">
	      <col style="width: 13%;">
	      <col style="width: 17%;">
	      <col style="width: 22%;">
	      <col style="width: 13%;">
	      <col style="width: 8%;">
	    </colgroup>
	    <thead>
	      <tr>
	        <th>번호</th>
	        <th>아이디</th>
	        <th>이름</th>
	        <th>닉네임</th>
	        <th>이메일</th>
	        <th>주소</th>
	        <th>가입날짜</th>
	        <th>관리</th>
	      </tr>
	    </thead>
	    <tbody id="memberList"></tbody>
	  </table>
	</div>
    
    <!-- 페이지네이션 -->
    <div id="pagination"></div>
  </div>
</div>

<script src="<%=request.getContextPath()%>/resources/js/jquery-3.7.1.js"></script>
<script src="<%=request.getContextPath()%>/resources/js/admin/memberList.js"></script>

<!-- 👇🏻 사이드바 대응용(메뉴 width 동적으로 감지) -->
<script>
// 아래 값은 사이드바 width에 맞게 수정 (ex: 닫힘72px, 열림220px)
const SIDE_MIN = 72; // 아이콘모드 최소
const SIDE_MAX = 220; // 펼침모드 최대
const mainArea = document.querySelector('.main-content-area');
function updateSidebarPadding(sideWidth) {
  mainArea.style.paddingLeft = (window.innerWidth > 991 ? sideWidth + 'px' : '0');
}
// 만약 사이드바의 width가 JS로 관리된다면, 이벤트로 위 함수 호출!
// 예시: updateSidebarPadding(220); // 펼침
// 예시: updateSidebarPadding(72); // 최소
// 예시: updateSidebarPadding(0);  // 숨김
</script>
</body>
</html>
