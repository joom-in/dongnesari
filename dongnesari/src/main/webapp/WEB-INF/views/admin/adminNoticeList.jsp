<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>공지사항 목록</title>
    <meta name="contextPath" content="<%=request.getContextPath()%>">

    <!-- Bootstrap CDN -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css" rel="stylesheet">
    <style>
    body {
      background: linear-gradient(145deg, #ffeac3 0%, #fff7ea 100%);
      font-family: 'Roboto', 'Apple SD Gothic Neo', 'Noto Sans KR', sans-serif;
      min-height: 100vh;
    }
    .container {
      max-width: 1300px;
    }
    /* 타이틀 박스 */
    .notice-list-title-wrap {
      background: #fff8e2;
      border-radius: 20px;
      box-shadow: 0 2px 18px #ffecbf22;
      padding: 1.2em 1em 1em 2em;
      margin-bottom: 32px;
      display: flex;
      align-items: center;
      gap: 12px;
    }
    .notice-list-title-wrap h3 {
      color: #ff8800;
      font-size: 2.1rem;
      font-weight: 900;
      margin: 0;
      letter-spacing: -1.5px;
      text-shadow: 0 2px 0 #fff6e0;
    }
    .card {
      border-radius: 24px;
      box-shadow: 0 4px 28px #ffe2b88c;
      border: 2px solid #ffecd3;
      background: #fff;
    }
    .table {
      background: #fffefc;
      border-radius: 14px;
      border: 2px solid #ffecd3;
      margin-bottom: 0;
      min-width: 1100px;
      font-size: 1.06em;
    }
    .table th, .table td {
      vertical-align: middle;
      border-top: none;
      border-bottom: 1.2px solid #ffe7c7;
      color: #2e2107;
      background: none;
      text-align: center;
      white-space: nowrap;
      padding: 0.84em 0.7em;
    }
    .table thead th {
      background: #fff9ec;
      color: #ff8800;
      font-weight: 700;
      border-bottom: 2px solid #ffecd3;
      font-size: 1.08em;
      letter-spacing: 0.7px;
    }
    .table-hover tbody tr:hover {
      background: #fff5e2 !important;
      transition: background 0.12s;
    }
    /* 글제목 링크 - 검정/호버시 주황 */
    #noticeTable td a, #noticeTable td a:visited {
      color: #111 !important;
      text-decoration: none;
      font-weight: 700;
      border-bottom: none;
      background: none;
      transition: color 0.16s cubic-bezier(0.55,0.06,0.68,0.19);
    }
    #noticeTable td a:hover, #noticeTable td a:focus {
      color: #ff9800 !important;
      text-decoration: none;
      border-bottom: none;
      background: none;
    }
    /* 카테고리 */
    .notice-category-badge {
      display: inline-block;
      background: #f3f3f7;
      color: #595c61;
      font-size: 1em;
      font-weight: 600;
      padding: 6px 14px 6px 14px;
      border-radius: 12px;
      border: 1.3px solid #e2e3e9;
      margin-left: 2px;
      letter-spacing: 1.1px;
      vertical-align: middle;
    }
    /* 사용여부 버튼 - 초록/빨강 단색 */
    .btn-using {
      background: #22c661 !important;
      color: #fff !important;
      border: none;
      font-weight: 600;
      padding: 5px 20px;
      border-radius: 12px;
      font-size: 1.01em;
      box-shadow: none;
    }
    .btn-not-using {
      background: #e03e3e !important;
      color: #fff !important;
      border: none;
      font-weight: 600;
      padding: 5px 20px;
      border-radius: 12px;
      font-size: 1.01em;
      box-shadow: none;
    }
    /* 선택삭제 */
    #deleteSelectedBtn {
      background: #eb4848;
      border: none;
      font-weight: 700;
      border-radius: 12px;
      padding: 7px 22px;
      font-size: 1.06em;
      color: #fff;
      box-shadow: 0 2px 10px #ffd6d6b2;
      transition: background .14s;
    }
    #deleteSelectedBtn:hover {
      background: #bc2525;
      color: #fff;
    }
    /* 글쓰기 버튼 */
    .btn-primary {
      background: #ffa724;
      border: none;
      color: #fff !important;
      font-weight: 700;
      border-radius: 14px;
      box-shadow: 0 2px 10px 0 rgba(255,168,0,0.09);
      transition: background 0.15s;
    }
    .btn-primary:hover {
      background: #ff8800;
      color: #fff !important;
    }
    /* 검색 카드 내부 스타일 */
    .card .form-label { color: #ff8800; font-weight: 500; }
    .card .form-select, .card .form-control { border-radius: 10px; border: 1.5px solid #ffecd3; }
    /* 체크박스 위치 개선 */
    #checkAll {
      accent-color: #ffa724;
      width: 1.15em; height: 1.15em;
      vertical-align: middle;
    }
    @media (max-width: 1100px) {
      .container { padding: 2vw; min-width: 97vw;}
      .table { min-width: 90vw;}
    }
    @media (max-width: 700px) {
      .card { padding: 7px 2px; }
      .btn-primary, #deleteSelectedBtn { width: 100%; }
      .notice-list-title-wrap { padding: 0.8em 0.2em 0.8em 0.9em; }
      .notice-list-title-wrap h3 { font-size: 1.15rem;}
    }
    
	.notice-state-badge {
	  display: inline-block;
	  min-width: 44px;           /* 더 작게 */
	  padding: 2.5px 0 1.5px 0;  /* 위아래 패딩 줄임 */
	  border-radius: 9px;        /* 둥글기 축소 */
	  font-weight: 700;
	  font-size: 0.97em;         /* 글자크기 살짝 축소 */
	  letter-spacing: 0.6px;
	  text-align: center;
	  border: 1.5px solid #18be64;
	  background: #e2ffe9;
	  color: #18be64;
	  box-shadow: 0 2px 7px #9fffbb33;
	  transition: background 0.17s, color 0.17s, border 0.17s;
	}
	.notice-state-badge.off {
	  background: #ffe4e4;
	  color: #ff2d2d;
	  border: 1.5px solid #ff2d2d;
	  font-weight: 700;
	  box-shadow: 0 2px 7px #ffb1b133;
	}

    </style>
    <script src="<%=request.getContextPath()%>/resources/js/jquery-3.7.1.js"></script>
</head>
<body>

<div class="container mt-5">
    <div class="notice-list-title-wrap">
      <i class="bi bi-megaphone-fill text-danger" style="font-size:2.1rem;"></i>
      <h3 class="mb-0">공지사항 목록</h3>
    </div>

    <!-- 🔍 검색 필터 영역 -->
    <div class="card mb-4">
        <div class="card-body">
            <form id="noticeSearchForm" class="row g-3 align-items-end">
                <!-- 날짜 범위 선택 -->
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
                <div class="col-md-4">
                  <label for="keyword" class="form-label">검색어</label>
                  <input type="text" class="form-control" id="keyword" name="keyword" placeholder="검색어 입력">
                </div>
                <div class="col-md-2">
                  <label for="searchField" class="form-label">검색 조건</label>
                  <select class="form-select" id="searchField" name="searchField">
                      <option value="title">제목</option>
                      <option value="admName">작성자</option>
                  </select>
                </div>
                <div class="col-md-2">
                  <label for="isUsing" class="form-label">사용 여부</label>
                  <select class="form-select" id="isUsing" name="isUsing">
                      <option value="">전체</option>
                      <option value="Y">사용중</option>
                      <option value="N">비활성화</option>
                  </select>
                </div>
                <div class="col-md-2">
                  <label for="categoryId" class="form-label">카테고리</label>
                  <select class="form-select" id="categoryId" name="categoryId">
                      <option value="">게시판을 선택하세요</option>
                      <option value="21">시설물 신고</option>
                      <option value="41">중고거래</option>
                      <option value="23">동네생활</option>
                      <option value="24">소식</option>
                      <option value="1">관리자 내부 공지</option>
                  </select>
                </div>
                <div class="col-md-2">
                  <button type="submit" class="btn btn-primary w-100">검색</button>
                </div>
            </form>
        </div>
    </div>

    <!-- 🔽 게시글 목록 테이블 -->
    <div class="card shadow-sm">
        <div class="card-body">
        	<div class="d-flex justify-content-end mb-2">
        		<a href="<%=request.getContextPath()%>/admin/noticewrite" class="btn btn-primary">✍ 글쓰기</a>
        	</div>
            <table class="table table-bordered table-hover text-center" id="noticeTable">
                <thead class="table-light">
                    <tr>
                        <th>번호</th>
                        <th>카테고리</th>
                        <th>제목</th>
                        <th>작성자</th>
                        <th>작성일</th>
                        <th>사용여부</th>
                        <th>비고</th>
                        <th>전체 <input type="checkbox" id="checkAll"></th>
                    </tr>
                </thead>
                <tbody>
                    <!-- JS로 채워짐 / 카테고리: <span class="notice-category-badge">${categoryName}</span> / 사용여부: <button class="btn-using">사용중</button> 또는 <button class="btn-not-using">비활성화</button> 로 출력-->
                </tbody>
            </table>
			<div id="pagination" class="mt-3 text-center"></div>
            <div class="d-flex justify-content-end mt-2">
                <button id="deleteSelectedBtn" class="btn">선택 삭제</button>
            </div>
        </div>
    </div>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script src="<%=request.getContextPath()%>/resources/js/admin/noticeList.js"></script>
</body>
</html>
