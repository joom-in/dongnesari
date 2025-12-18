<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>관리자 관리</title>
<meta name="viewport" content="width=device-width, initial-scale=1">
<meta name="contextPath" content="<%=request.getContextPath()%>">
<!-- Bootstrap -->
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
<!-- Icons -->
<link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.5/font/bootstrap-icons.css" rel="stylesheet">
<style>

body {
  background: #fffbe9;
  font-family: 'Noto Sans KR', 'Apple SD Gothic Neo', sans-serif;
}
.daangn-header {
  background: #fff;
  border-bottom: 1px solid #f3ede4;
  padding: 1.5rem 0 1.1rem 0;
  margin-bottom: 20px;
  box-shadow: 0 4px 14px 0 rgba(255,168,0,0.08);
}
.daangn-logo {
  font-size: 2.1rem;
  color: #ff8800;
  font-weight: bold;
  letter-spacing: -2px;
}
.dashboard-summary {
  display: flex;
  gap: 16px;
  margin-bottom: 34px;
}
.summary-card {
  flex: 1 1 0;
  background: #fff;
  border-radius: 18px;
  box-shadow: 0 4px 14px 0 rgba(255,168,0,0.10);
  padding: 1.1rem 1.5rem 1rem 1.5rem;
  display: flex;
  align-items: center;
  gap: 18px;
}
.summary-icon {
  font-size: 2.5rem;
  color: #ffa724;
  background: #fff8f1;
  border-radius: 14px;
  padding: 0.7rem;
}
.summary-text {
  font-size: 1.09rem;
  color: #876445;
  margin-bottom: 4px;
}
.summary-num {
  font-size: 1.6rem;
  font-weight: 700;
  color: #ff8800;
  letter-spacing: -1px;
}

.admin-table-section {
  background: #fff;
  border-radius: 22px;
  box-shadow: 0 2px 16px 0 rgba(255,168,0,0.12);
  padding: 2.5rem 2.5rem 1.7rem 2.5rem;
  margin-bottom: 36px;
  overflow: hidden;
}

.table.admin-table {
  background: #fffef9;
  border-radius: 20px;
  box-shadow: 0 6px 24px 0 rgba(255,168,0,0.12), 0 1.5px 4px 0 rgba(100,100,100,0.05);
  overflow: hidden;
  margin: 0;
  border: 2.5px solid #ffecd3;  /* 오렌지빛 테두리 */
  /* 기존보다 border 강조! */
  /* 입체감 강조 위해 box-shadow 2개 */
}
.table.admin-table thead th {
  background: #ffefda !important;
  color: #ff8800;
  font-weight: 700;
  border-bottom: none !important;
  border-top: none !important;
  font-size: 1.08em;
}
.table.admin-table th, .table.admin-table td {
  border-top: none !important;
  border-bottom: 1.8px solid #ffe7c7;
  background: none;
}
.table.admin-table tbody tr {
  background: #fff;
  transition: background 0.15s;
}

/* 행 hover시 입체감/쉐도우 업! */
.table-hover.admin-table tbody tr:hover {
  background: #fff7ea !important;
  box-shadow: 0 4px 22px 0 rgba(255,168,0,0.17);
  transform: translateY(-2px) scale(1.012);  /* 약간 떠오르는 느낌 */
  z-index: 2;
  position: relative;
  transition: box-shadow 0.19s, transform 0.15s;
}

/* 마지막 행 구분 */
.table.admin-table tr:last-child td {
  border-bottom: none;
}

/* 카드 느낌 강조용 */
.admin-table-section .table {
  border-radius: 20px !important;
  overflow: hidden;
  margin-bottom: 0;
}

.admin-profile-img {
  width: 36px;
  height: 36px;
  object-fit: cover;
  border-radius: 50%;
  border: 2.2px solid #ffb94a;
  margin-right: 6px;
}
.section-title {
  font-weight: 600;
  font-size: 1.17rem;
  color: #ff8800;
  display: flex;
  align-items: center;
  /* gap: 7px;  // (필요하면 남겨둬도 무방) */
  margin-bottom: 18px;
  justify-content: space-between;  /* ===> 이 한 줄 추가! */
}
.add-admin-btn {
  margin-right: 10px;   /* 살짝 띄워주기 */
  background: linear-gradient(90deg,#ffb94a 0%,#ffa724 90%);
  border: none;
  color: #fff;
  font-weight: 500;
  border-radius: 16px;
  padding: 0.5rem 1.25rem;
  font-size: 1.06rem;
  box-shadow: 0 2px 10px 0 rgba(255,168,0,.08);
  transition: 0.18s;
}
.add-admin-btn:hover {
  background: linear-gradient(90deg,#ffa724 10%,#ff8800 100%);
  color: #fff;
  box-shadow: 0 4px 16px 0 rgba(255,168,0,.13);
}
@media (max-width: 768px) {
  .dashboard-summary { flex-direction: column; }
  .admin-table-section { padding: 1rem 0.4rem 1rem 0.4rem; }
}
.modal-header {
  background: #fff6e0;
  border-bottom: 1px solid #ffe3bb;
}
.modal-title {
  color: #ff8800;
  font-weight: 700;
  letter-spacing: -0.5px;
}

/* --------- 관리버튼 오렌지 컬러 --------- */
.btn-admin-action {
  background: linear-gradient(90deg,#ffb94a 0%,#ffa724 100%);
  color: #fff !important;
  border: none;
  font-weight: 500;
  border-radius: 1.5em;
  padding: 0.42em 1.1em;
  font-size: 1em;
  margin-right: 5px;
  box-shadow: 0 2px 8px 0 rgba(255,168,0,.07);
  transition: background 0.13s;
}
.btn-admin-action:last-child { margin-right: 0; }
.btn-admin-action:hover {
  background: linear-gradient(90deg,#ffa724 30%,#ff8800 100%);
  color: #fff !important;
  filter: brightness(1.04);
  box-shadow: 0 2px 12px 0 rgba(255,168,0,0.17);
}


</style>
</head>
<body>
<!-- 헤더 -->
<nav class="daangn-header text-center">
  <span class="daangn-logo"><i class="bi bi-shop"></i> 동네살이 관리자</span>
</nav>

<div class="container">

 

  <!-- 관리자 목록 섹션 -->
  <div class="admin-table-section">
    <div class="section-title mb-3">
      <div class="title-left">
	    <i class="bi bi-people-fill"></i>
	    <span>관리자 목록</span>
      </div>
      <button type="button" class="add-admin-btn" data-bs-toggle="modal" data-bs-target="#addAdminModal">
        + 관리자 추가
      </button>
    </div>
		<table class="table admin-table align-middle">
		  <thead>
		    <tr>
		      <th style="width:7%;">번호</th>
		      <th style="width:25%;">로그인 ID</th>
		      <th style="width:20%;">이름</th>
		      <th style="width:20%;">관리</th>
		    </tr>
		  </thead>
		  <tbody id="adminList"></tbody>
		</table>
  </div>
</div>

<!-- 관리자 추가 모달 -->
<div class="modal fade" id="addAdminModal" tabindex="-1" aria-labelledby="addAdminModalLabel" aria-hidden="true">
  <div class="modal-dialog">
    <div class="modal-content">
      <form id="addAdminForm">
        <div class="modal-header">
          <h5 class="modal-title" id="addAdminModalLabel"><i class="bi bi-person-plus"></i> 관리자 추가</h5>
          <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="닫기"></button>
        </div>
        <div class="modal-body">
          <div class="mb-3">
            <label class="form-label">관리자 로그인 ID</label>
            <div class="input-group">
              <input type="text" class="form-control" name="admLoginid" id="admLoginid" required>
              <button type="button" class="btn btn-outline-primary" id="checkIdBtn">중복확인</button>
            </div>
            <div id="idCheckResult" class="form-text"></div>
          </div>
          <div class="mb-3">
            <label class="form-label">비밀번호</label>
            <input type="password" class="form-control" name="admPw" id="admPw" required>
          </div>
          <div class="mb-3">
            <label class="form-label">비밀번호 확인</label>
            <input type="password" class="form-control" id="admPwCheck" required>
            <div id="pwCheckResult" class="form-text"></div>
          </div>
          <div class="mb-3">
            <label class="form-label">이름</label>
            <input type="text" class="form-control" name="admName" required>
          </div>
          <div class="mb-3">
            <label class="form-label">주민등록번호</label>
            <input type="text" class="form-control" name="rsdntNum" required>
          </div>
        </div>
        <div class="modal-footer">
          <button type="submit" class="btn btn-warning">저장</button>
          <button type="button" class="btn btn-light" data-bs-dismiss="modal">취소</button>
        </div>
      </form>
    </div>
  </div>
</div>

<!-- JS (본인 JS 파일 연결) -->
<script src="<%=request.getContextPath()%>/resources/js/jquery-3.7.1.js"></script>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
<script src="<%=request.getContextPath()%>/resources/js/admin/adminList.js"></script>
</body>
</html>
