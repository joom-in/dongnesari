<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>관리자 게시글 목록</title>

<!-- 내부 jQuery 로드 -->
<script src="<%=request.getContextPath()%>/resources/js/jquery-3.7.1.js"></script>

<!-- 부트스트랩 + 구글폰트 + 아이콘 -->
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
	rel="stylesheet">
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css"
	rel="stylesheet">
<link
	href="https://fonts.googleapis.com/css2?family=Roboto:wght@400;700&display=swap"
	rel="stylesheet">

<style>
body {
	background: linear-gradient(145deg, #ffeac3 0%, #fff7ea 100%);
	font-family: 'Roboto', 'Apple SD Gothic Neo', 'Noto Sans KR', sans-serif;
	min-height: 100vh;
}

.admin-list-wrap {
	background: #fff;
	border-radius: 34px;
	box-shadow: 0 8px 42px 0 rgba(255, 168, 0, 0.14), 0 4px 18px 0
		rgba(100, 100, 100, 0.05);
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
	box-shadow: 0 2px 11px 0 rgba(255, 168, 0, 0.08);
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

.table tr:last-child td {
	border-bottom: none;
}

#pagination {
	display: flex;
	justify-content: center;
}

.page-link {
	color: #ffa724;
	border-radius: 8px !important;
	margin: 0 2px;
	border: 1px solid #ffe2b8;
}

.page-link:hover, .page-item.active .page-link {
	background: linear-gradient(90deg, #ffa724 20%, #ffbb42 100%);
	color: #fff;
	border-color: #ffb94a;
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

/* 오렌지 계열 버튼 */
.btn-orange {
	background: linear-gradient(90deg, #ffeb90 0%, #ffb94a 70%, #ffa724 100%);
	color: #fff !important;
	font-weight: 600;
	border: none;
	border-radius: 1.5em;
	padding: 0.37em 1.3em;
	font-size: 1.01em;
	box-shadow: 0 1.5px 7px 0 rgba(255, 168, 0, 0.07);
	transition: background 0.15s, box-shadow 0.15s;
}

.btn-orange:hover, .btn-orange.active {
	background: linear-gradient(90deg, #ffd269 0%, #ffa724 60%, #ff8800 100%);
	color: #fff !important;
	box-shadow: 0 2px 12px 0 rgba(255, 168, 0, 0.14);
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
	background: linear-gradient(90deg, #ffe09c 0%, #ffbb42 80%);
	color: #fff !important;
	border-color: #ffa724;
}

.card .form-label {
	color: #ff8800;
	font-weight: 500;
}

.card .btn-primary {
	background: linear-gradient(90deg, #ffb94a 0%, #ffa724 100%);
	border: none;
	color: #fff;
	font-weight: 600;
	border-radius: 14px;
	box-shadow: 0 2px 10px 0 rgba(255, 168, 0, 0.07);
	transition: background 0.15s;
}

.card .btn-primary:hover {
	background: linear-gradient(90deg, #ffa724 15%, #ff8800 100%);
	color: #fff;
}

/* 삭제 모달 스타일 */
#deleteModal {
	display: none;
	position: fixed;
	top: 50%;
	left: 50%;
	transform: translate(-50%, -50%);
	background: white;
	padding: 30px 25px;
	border: 1px solid #ccc;
	border-radius: 12px;
	box-shadow: 0 4px 20px rgba(0, 0, 0, 0.2);
	z-index: 9999;
	text-align: center;
	min-width: 280px;
	font-family: 'Segoe UI', sans-serif;
}

#deleteModal p {
	margin-bottom: 20px;
	font-size: 18px;
	font-weight: 600;
}

#deleteModal button {
	padding: 8px 14px;
	margin: 8px 5px 0;
	border-radius: 6px;
	cursor: pointer;
	font-size: 14px;
	font-weight: 500;
}

#deleteModal button:nth-child(2) {
	background-color: #dc3545;
	color: white;
	border: none;
}

#deleteModal button:nth-child(3) {
	background-color: #6c757d;
	color: white;
	border: none;
}

#deleteModal button:nth-child(4) {
	background-color: #f8f9fa;
	color: #212529;
	border: 1px solid #ccc;
	width: 100%;
}


/* 모달 기본 스타일 */
#progressModal {
  display: none;
  position: fixed;
  top: 50%;
  left: 50%;
  transform: translate(-50%, -50%);
  background: white;
  padding: 30px 25px 20px;
  border: 1px solid #ccc;
  border-radius: 12px;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.2);
  z-index: 9999;
  text-align: center;
  min-width: 300px;
  font-family: 'Segoe UI', sans-serif;
}

/* 닫기 버튼 (X) */
.modal-close {
  position: absolute;
  top: 10px;
  right: 12px;
  border: none;
  background: none;
  font-size: 20px;
  cursor: pointer;
  color: #999;
}
.modal-close:hover {
  color: #333;
}

/* 상태 버튼 스타일 */
.status-buttons {
  margin: 15px 0;
}
.status-buttons .btn {
  margin: 5px;
  padding: 8px 16px;
  border: none;
  border-radius: 6px;
  color: white;
  cursor: pointer;
  font-size: 14px;
}
.status-buttons .gray {
  background-color: #888;
}
.status-buttons .blue {
  background-color: #4DAEFF;
}
.status-buttons .green {
  background-color: #4CAF50;
}
.status-buttons .red {
  background-color: #F44336;
}
.status-buttons .btn:hover {
  opacity: 0.9;
}

/* 텍스트 에어리어 스타일 */
#adminReply {
  width: 100%;
  height: 80px;
  resize: none;
  padding: 8px;
  font-size: 14px;
  border: 1px solid #ccc;
  border-radius: 6px;
  margin-top: 10px;
  box-sizing: border-box;
}

#postTable .btn {
  margin: 5px;
  padding: 8px 16px;
  border: none;
  border-radius: 6px;
  color: white;
  cursor: pointer;
  font-size: 14px;
}

#postTable .UNREAD {
  background-color: #888;      /* gray */
}

#postTable .TRANSFER {
  background-color: #4DAEFF;   /* blue */
}

#postTable .DONE {
  background-color: #4CAF50;   /* green */
}

#postTable .REJECT {
  background-color: #F44336;   /* red */
}

#postTable .btn:hover {
  opacity: 0.9;
}

#postTable td a, #postTable td a:visited {
  color: #222 !important;    /* 검정/짙은 갈색 계열 */
  text-decoration: none;
  font-weight: 700;
  border-bottom: none;
  background: none;
  transition: color 0.16s cubic-bezier(0.55,0.06,0.68,0.19);
}
#postTable td a:hover, #postTable td a:focus {
  color: #ff8800 !important; /* 오렌지 */
  text-decoration: none;
  border-bottom: none;
  background: none;
}
</style>


</head>

<body class="bg-admin-back" style="font-family: 'Roboto', sans-serif;">
	<!-- 전체 카드 박스 시작 -->
	<div class="admin-list-wrap mx-auto">

		<div class="admin-list-header text-center mb-4 mt-5">
		    <h2 class="mb-0">📋 시설 신고 목록</h2>
		</div>

			<!-- 검색 필터 영역 -->
			<div class="card mb-4">
				<div class="card-body">
					<form id="postSearchForm" class="row g-3 align-items-end">

						<!-- 날짜 범위 선택 -->
						<div class="col-md-2">
							<label for="startDate" class="form-label">작성일(시작)</label> <input
								type="date" class="form-control" id="startDate" name="startDate">
						</div>

						<div class="col-md-2">
							<label for="endDate" class="form-label">작성일(종료)</label> <input
								type="date" class="form-control" id="endDate" name="endDate">
						</div>
						<!-- 칸밀기용 div 부트스트랩으로 만든 폼이라 이거 말고는 미는 방법을 모르곘음!! -->
						<div class="col-md-8"></div>

						<!-- 검색 조건 선택 -->
						<div class="col-md-1">
							<label for="searchType" class="form-label">검색 조건</label> <select
								class="form-select" id="searchType" name="searchType">
								<option value="ALL">전체</option>
								<option value="TITLE">제목</option>
								<option value="CONTENT">내용</option>
								<option value="NICKNAME">작성자</option>
							</select>
						</div>

						<!-- 검색어 입력 -->
						<div class="col-md-3">
							<label for="keyword" class="form-label">검색어</label> <input
								type="text" class="form-control" id="keyword" name="keyword"
								placeholder="검색어 입력">
						</div>

						<div class="col-md-1"></div>


						<!-- 신고 카테고리 대분류 선택 -->
						<div class="col-md-2">
							<label for="rptCategoryId" class="form-label">대분류</label> <select
								class="form-select" id="rptCategoryId" name="rptCategoryId">
								<option value="">전체</option>
								<c:forEach var="r_category" items="${report_categories}">
									<c:if test="${r_category.parentId == null}">
										<option value="${r_category.categoryId}">${r_category.categoryName}</option>
									</c:if>
								</c:forEach>
							</select>
						</div>

						<!-- 신고 카테고리 소분류 선택 -->
						<div class="col-md-3">
							<label for="rptSubCategoryId" class="form-label">소분류</label> <select
								class="form-select" id="rptSubCategoryId"
								name="rptSubCategoryId">
								<option value="">전체</option>
							</select>
						</div>

						<!-- 게시글 상태 필터 -->
						<div class="col-md-1">
							<label for="postStat" class="form-label">글 상태</label> <select
								class="form-select" id="postStat" name="postStat">
								<option value="">전체</option>
								<option value="ACTIVE">[공개]활성</option>
								<option value="HIDE">[회원]숨김</option>
								<option value="DELETE">[회원]삭제</option>
								<option value="ADMDEL">[관리]삭제</option>
							</select>
						</div>


						<!-- 검색 버튼 -->
						<div class="col-md-1">
							<button type="submit" class="btn btn-primary w-100">검색</button>
						</div>

					</form>
				</div>
			</div>






			<div class="card shadow-sm">
				<div class="card-body">
					<div class="table-responsive">
						<table id="postTable"
							class="table table-bordered table-hover text-center align-middle">
							<thead class="table-light">
								<tr>
									<th>글번호</th>
									<th>제목</th>
									<th>작성자</th>
									<th>상위</th>
									<th>하위</th>
									<th>작성일</th>
									<th>처리상태</th>
									<th>글상태</th>
									<th>삭제</th>
								</tr>
							</thead>
							<tbody>
								<!-- JS가 비동기로 채워줌 -->
							</tbody>
						</table>

						<!-- 여기 페이지네이션 추가 -->
						<div id="pagination" class="mt-3 text-center"></div>

					</div>
				</div>
			</div>
		</div>
	</div>

	<!-- 삭제 상태 선택 모달 -->
	<div id="deleteModal"
		style="display: none; position: fixed; top: 30%; left: 50%; transform: translate(-50%, -50%); background: white; padding: 20px; border: 1px solid #ccc; border-radius: 8px; z-index: 9999;">
		<p>신고글을 삭제할까요?</p>
		<button onclick="submitDeleteStatus('ADMDEL')">삭제</button>
		<button onclick="closeModal()">취소</button>
	</div>

	<div id="progressModal">
		<button class="modal-close" onclick="closeProgressModal()">×</button>
		<p>변경할 처리 상태를 선택하세요</p>
		<div class="status-buttons">
			<button class="btn gray" onclick="submitProgressStatus('UNREAD')">처리전</button>
			<button class="btn blue" onclick="submitProgressStatus('TRANSFER')">이관</button>
			<button class="btn green" onclick="submitProgressStatus('DONE')">처리됨</button>
			<button class="btn red" onclick="submitProgressStatus('REJECT')">반려됨</button>
		</div>
		<textarea id="adminReply" placeholder="신고자에게 전달할 사항"></textarea>
	</div>


	<!-- Bootstrap JS -->
	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
	<!-- 관리자 게시글 JS -->
	<script
		src="<%=request.getContextPath()%>/resources/js/admin/facilityReportList.js"></script>

	<script>
//신고 카테고리 대분류 - 소분류 선택
const categories = [
    <c:forEach var="r_category" items="${report_categories}" varStatus="loop">
      {
        id: '${r_category.categoryId}',
        parentId: '${r_category.parentId != null ? r_category.parentId : ""}',
        name: '${r_category.categoryName}'
      }<c:if test="${!loop.last}">,</c:if>
    </c:forEach>
  ];
console.log(categories);

  const parentSelect = document.getElementById('rptCategoryId');
  const childSelect = document.getElementById('rptSubCategoryId');

  
  
  parentSelect.addEventListener('change', () => {
    const selectedParentId = parentSelect.value;
    console.log(selectedParentId);

    if (!selectedParentId) {
      childSelect.innerHTML = '<option value="">소분류 선택</option>';
      return;
    }

    const filteredChildren = categories.filter(cat => cat.parentId === selectedParentId);

    childSelect.innerHTML = '<option value="">소분류 선택</option>';

    filteredChildren.forEach(child => {
      const option = document.createElement('option');
      option.value = child.id;
      option.textContent = child.name;
      childSelect.appendChild(option);
    });
  });

  window.addEventListener('DOMContentLoaded', () => {
    parentSelect.dispatchEvent(new Event('change'));
  });

</script>

</body>
</html>
