<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>관리자 게시글 목록</title>

<!-- 내부 jQuery 로드 -->
<script src="<%=request.getContextPath()%>/resources/js/jquery-3.7.1.js"></script>

<!-- 부트스트랩 + 구글폰트 + 아이콘 -->
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
<link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css" rel="stylesheet">
<link href="https://fonts.googleapis.com/css2?family=Roboto:wght@400;700&display=swap" rel="stylesheet">


<style>
body {
  background: linear-gradient(145deg, #ffeac3 0%, #fff7ea 100%);
  font-family: 'Roboto', 'Apple SD Gothic Neo', 'Noto Sans KR', sans-serif;
  min-height: 100vh;
}

.admin-list-wrap {
  background: #fff;
  border-radius: 34px;
  box-shadow: 0 8px 42px 0 rgba(255,168,0,0.14), 0 4px 18px 0 rgba(100,100,100,0.05);
  padding: 3.5rem 2.4rem 2.7rem 2.4rem;
  margin: 56px auto 46px auto;
  max-width: 1420px;
  min-width: 340px;
  transition: padding-left 0.33s;
}

/* 타이틀 영역 */
.admin-list-header {
  background: linear-gradient(90deg,#fff5e2 0%,#fffbe6 80%);
  border-radius: 22px;
  box-shadow: 0 2px 18px 0 #ffecbf26;
  padding: 1.5rem 0 1.0rem 0;
  margin-bottom: 30px;
}

h2 {
  color: #ff8800;
  font-weight: 700;
  letter-spacing: -1px;
}

.table-responsive {
  border-radius: 20px;
  box-shadow: 0 2px 11px 0 rgba(255,168,0,0.08);
  background: #fffefc;
  padding: 0;
}
.table {
  background: #fffefc;
  border-radius: 14px;
  border: 2px solid #ffecd3;
  margin-bottom: 0;
  min-width: 1180px;
}
.table th, .table td {
  vertical-align: middle;
  border-top: none;
  border-bottom: 1.2px solid #ffe7c7;
  font-size: 1.05rem;
  color: #7d551a;
  background: none;
  text-align: center;
  white-space: nowrap;
  padding: 0.84em 0.7em;
}
.table thead th {
  background: #ffefda;
  color: #ff8800;
  font-weight: 600;
  border-bottom: 2px solid #ffecd3;
}
/* 표 hover 효과 - 은은하고 산뜻하게 */
.table-hover tbody tr:hover {
  background: #fff4db !important;
  box-shadow: 0 2px 15px 0 #ffe3b1a8;
  transition: background 0.12s;
}
.table-hover tbody tr:hover td, .table-hover tbody tr:hover th {
  color: #7d551a;
}
.table tr:last-child td { border-bottom: none; }

#pagination { display: flex; justify-content: center; }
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

/* 검색 필터 카드 */
.card .form-label { color: #ff8800; font-weight: 500; }
.card .btn-primary {
  background: linear-gradient(90deg,#ffb94a 0%,#ffa724 100%);
  border: none;
  color: #fff;
  font-weight: 600;
  border-radius: 14px;
  box-shadow: 0 2px 10px 0 rgba(255,168,0,0.07);
  transition: background 0.15s;
}
.card .btn-primary:hover {
  background: linear-gradient(90deg,#ffa724 15%,#ff8800 100%);
  color: #fff;
}

/* --- 모달 버튼 스타일 --- */
#deleteModal .modal-status-btn {
  font-weight: 600;
  font-size: 1.03em;
  border: none;
  border-radius: 14px;
  padding: 0.43em 1.25em;
  margin: 10px 7px 0 7px;
  min-width: 92px;
  letter-spacing: -0.5px;
  display: inline-block;
  color: #fff !important;
  box-shadow: 0 2px 10px 0 rgba(0,0,0,0.06);
  transition: background 0.15s, filter 0.14s;
}

/* 활성(초록) */
#deleteModal .btn-active {
  background: linear-gradient(90deg,#54d96a 0%, #29bb53 100%);
}
#deleteModal .btn-active:hover {
  background: linear-gradient(90deg,#29bb53 0%, #178c38 100%);
  filter: brightness(1.06);
}

/* 숨김(주황) */
#deleteModal .btn-hide {
  background: linear-gradient(90deg,#ffb94a 0%, #ffa724 100%);
}
#deleteModal .btn-hide:hover {
  background: linear-gradient(90deg, #ffa724 15%, #ff8800 100%);
  filter: brightness(1.07);
}

/* 삭제(빨강) */
#deleteModal .btn-del {
  background: linear-gradient(90deg,#fd5c5c 0%, #e22d2d 100%);
}
#deleteModal .btn-del:hover {
  background: linear-gradient(90deg,#e22d2d 0%, #bb1717 100%);
  filter: brightness(1.05);
}

/* 취소(회색) */
#deleteModal .modal-cancel-btn {
  background: #bbbbbb;
  color: #fff !important;
  border: none;
  border-radius: 14px;
  font-weight: 600;
  padding: 0.43em 1.25em;
  min-width: 92px;
  margin: 10px 7px 0 7px;
  font-size: 1.03em;
  transition: background 0.13s;
  display: inline-block;
}
#deleteModal .modal-cancel-btn:hover {
  background: #7c7c7c;
  color: #fff !important;
}

/* 제목(링크) 스타일: 평소엔 검정, 호버시 글씨만 부드럽게 주황 */
#postTable td a, #postTable td a:visited {
  color: #222 !important;
  text-decoration: none;
  font-weight: 700;
  border-bottom: none;
  background: none;
  transition: color 0.16s cubic-bezier(0.55,0.06,0.68,0.19);
}
#postTable td a:hover, #postTable td a:focus {
  color: #ff8800 !important;
  text-decoration: none;
  border-bottom: none;
  background: none;
}

/* 스크롤바 오렌지로 커스텀 */
.table-responsive::-webkit-scrollbar {
  height: 10px;
  background: #fff7ea;
}
.table-responsive::-webkit-scrollbar-thumb {
  background: #ffe5b6;
  border-radius: 7px;
}

@media (max-width: 1200px) {
  .admin-list-wrap { padding: 1.6rem 0.2rem; max-width: 100vw; }
  .admin-list-header { padding: 1.2rem 0 0.7rem 0; }
  .table { min-width: 900px; }
}
@media (max-width: 900px) {
  .card { padding: 0.7rem 0.4rem; }
  h2 { font-size: 1.13rem; }
  .table { min-width: 760px; }
}

/* 오렌지 계열 버튼 */
.btn-orange {
  background: linear-gradient(90deg,#ffeb90 0%,#ffb94a 70%,#ffa724 100%);
  color: #fff !important;
  font-weight: 600;
  border: none;
  border-radius: 1.5em;
  padding: 0.37em 1.3em;
  font-size: 1.01em;
  box-shadow: 0 1.5px 7px 0 rgba(255,168,0,0.07);
  transition: background 0.15s, box-shadow 0.15s;
}
.btn-orange:hover, .btn-orange.active {
  background: linear-gradient(90deg,#ffd269 0%,#ffa724 60%,#ff8800 100%);
  color: #fff !important;
  box-shadow: 0 2px 12px 0 rgba(255,168,0,0.14);
}
.btn-orange-outline {
  background: #fff;
  border: 2px solid #ffa724;
  color: #ffa724;
  font-weight: 600;
  border-radius: 1.5em;
  padding: 0.37em 1.3em;
  font-size: 1.01em;
  transition: background 0.15s, color 0.15s, border-color 0.15s;
}
.btn-orange-outline:hover, .btn-orange-outline.active {
  background: linear-gradient(90deg,#ffe09c 0%,#ffbb42 80%);
  color: #fff !important;
  border-color: #ffa724;
}
</style>

</head>

<body class="bg-admin-back" style="font-family: 'Roboto', sans-serif;">

  <!-- 전체 카드 박스 시작 -->
  <div class="admin-list-wrap mx-auto">

    <!-- 제목 헤더 영역 -->
    <div class="admin-list-header text-center mb-4">
      <h2 class="mb-0">📋 게시글 목록 관리</h2>
    </div>
    
    <!-- 검색 필터 영역 -->
    <div class="card mb-4">
      <div class="card-body">
        <form id="postSearchForm" class="row g-3 align-items-end">
          <div class="col-md-2">
            <label for="startDate" class="form-label">작성일(시작)</label>
            <input type="date" class="form-control" id="startDate" name="startDate">
          </div>
          <div class="col-md-2">
            <label for="endDate" class="form-label">작성일(종료)</label>
            <input type="date" class="form-control" id="endDate" name="endDate">
          </div>
          <div class="col-md-3"></div>
          <div class="col-md-3"></div>
          <div class="col-md-3">
            <label for="keyword" class="form-label">검색어</label>
            <input type="text" class="form-control" id="keyword" name="keyword" placeholder="검색어 입력">
          </div>
          <div class="col-md-2">
            <label for="searchField" class="form-label">검색 조건</label>
            <select class="form-select" id="searchField" name="searchField">
              <option value="title">제목</option>
              <option value="nickname">작성자</option>
            </select>
          </div>
          <div class="col-md-3">
            <label for="categoryId" class="form-label">카테고리</label>
            <select class="form-select" id="categoryId" name="categoryId">
              <option value="">전체</option>
              <option value="26">일반</option>
              <option value="41">행사</option>
              <option value="42">소식</option>
              <option value="61">칭찬</option>
              <option value="62">사건사고</option>
              <!-- 필요하면 추가 -->
            </select>
          </div>
          <div class="col-md-2">
            <label for="postStat" class="form-label">글 상태</label>
            <select class="form-select" id="postStat" name="postStat">
              <option value="">전체</option>
              <option value="ACTIVE">[공개]활성</option>
              <option value="HIDE">[유저]숨김</option>
              <option value="DELETE">[유저]삭제</option>
              <option value="ADMHIDE">[관리]숨김</option>
              <option value="ADMDEL">[관리]삭제</option>
            </select>
          </div>
          <div class="col-md-2">
            <button type="submit" class="btn btn-primary w-100">검색</button>
          </div>
        </form>
      </div>
    </div>

    <!-- 게시글 표 -->
    <div class="card shadow-sm">
      <div class="card-body">
        <div class="table-responsive">
          <table id="postTable" class="table table-bordered table-hover text-center align-middle">
            <thead class="table-light">
              <tr>
                <th>글번호</th>
                <th>제목</th>
                <th>작성자</th>
                <th>카테고리</th>
                <th>작성일</th>
                <th>상태</th>
                <th>버전</th>
                <th>상태변경</th>
              </tr>
            </thead>
            <tbody>
              <!-- JS가 비동기로 채워줌 -->
            </tbody>
          </table>
          <!-- 페이지네이션 -->
          <div id="pagination" class="mt-3 text-center"></div>
        </div>
      </div>
    </div>
  </div>
  <!-- 전체 카드 박스 끝 -->
  
  <!-- 삭제 상태 선택 모달 -->
  <div id="deleteModal" style="display:none; position:fixed; top:30%; left:50%; transform:translate(-50%, -50%);
    background:white; padding:20px; border:1px solid #ccc; border-radius:8px; z-index:9999;">
    <p>게시글 상태를 변경하시겠습니까?</p>
    <button class="modal-status-btn btn-active" onclick="submitDeleteStatus('ACTIVE')">활성</button>
    <button class="modal-status-btn btn-hide" onclick="submitDeleteStatus('ADMHIDE')">숨김</button>
    <button class="modal-status-btn btn-del" onclick="submitDeleteStatus('ADMDEL')">삭제</button>
    <button class="modal-cancel-btn" onclick="closeModal()">취소</button>
  </div>

  <!-- Bootstrap JS -->
  <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
  <!-- 관리자 게시글 JS -->
  <script src="<%=request.getContextPath()%>/resources/js/admin/postList.js"></script>
</body>
</html>
