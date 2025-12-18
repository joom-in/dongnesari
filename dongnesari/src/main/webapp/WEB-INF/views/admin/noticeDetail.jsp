<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="UTF-8">
  <title>공지사항 상세보기</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
  <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css" rel="stylesheet">
  <style>
    body {
      background: linear-gradient(145deg, #ffeac3 0%, #fff7ea 100%);
      font-family: 'Roboto', 'Apple SD Gothic Neo', 'Noto Sans KR', sans-serif;
      min-height: 100vh;
    }
    .notice-detail-container {
      max-width: 880px;
      margin: 50px auto 60px auto;
      background: #fff;
      border-radius: 28px;
      box-shadow: 0 4px 30px #ffe2b87e;
      padding: 46px 36px 44px 36px;
    }
    .notice-title-wrap {
      background: linear-gradient(90deg,#fff6df 55%,#fffbe9 100%);
      border-radius: 18px 18px 0 0;
      border-bottom: 2.5px solid #ffe1a9;
      box-shadow: 0 1.5px 8px #ffecbf12;
      padding: 27px 32px 19px 32px;
      margin-bottom: 14px;
      display: flex;
      align-items: flex-end;
      gap: 18px;
    }
    .notice-title {
      font-size: 2.1rem;
      font-weight: 900;
      color: #ff9800;
      flex: 1;
      word-break: break-all;
      margin: 0;
      line-height: 1.25;
      letter-spacing: -1.1px;
      text-shadow: 0 1px 0 #fff7e8;
    }
    .notice-category-badge {
      display: inline-block;
      background: #f5f6fa;
      color: #606877;
      font-size: 1.09em;
      font-weight: 700;
      padding: 8px 20px 8px 18px;
      border-radius: 14px;
      border: 1.2px solid #d3dae6;
      margin-bottom: 2px;
      letter-spacing: 0.8px;
    }
    .notice-info-table {
      margin-bottom: 22px;
    }
    .notice-info-table th {
      width: 19%;
      background: #fff9ec;
      color: #ff8800;
      font-weight: 600;
      border-bottom: 2px solid #ffe1a9;
      border-right: none;
      vertical-align: middle;
    }
    .notice-info-table td {
      background: #fffefc;
      border-bottom: 2px solid #ffe1a9;
      border-left: none;
      vertical-align: middle;
    }
    .notice-state-badge {
     font-size: 1.00em;
     font-weight: 800;
     letter-spacing: 1.2px;
     color: #23b558;
     background: none !important;
     border: none !important;
     box-shadow: none !important;
    }
    .notice-state-badge.off {
    color: #e94141;
    background: none !important;
    border: none !important;
    box-shadow: none !important;
    }
    .notice-img-thumb {
      max-width: 230px;
      max-height: 230px;
      border-radius: 14px;
      border: 1.5px solid #ffe1a9;
      box-shadow: 0 2px 10px #ffe9c595;
      background: #fffefc;
    }
    .notice-content-block {
	  background: #fffaf4;
	  border-radius: 13px;
	  border: 1.3px solid #ffe8c5;
	  padding: 44px 30px 40px 30px;   /* ← 패딩 넓게 */
	  font-size: 1.34em;              /* ← 더 큼직하게 */
	  color: #443017;
	  line-height: 1.85;
	  min-height: 300px;
	  margin-bottom: 14px;
	  white-space: pre-line;
	  word-break: break-all;
	  font-weight: 500;
    }
    /* 하단 버튼 */
    .notice-btn-bar {
      margin-top: 42px;
      display: flex;
      justify-content: space-between;
      gap: 1.1em;
      align-items: center;
    }
    .notice-btn-bar .btn {
      min-width: 95px;
      font-weight: 700;
      font-size: 1.05em;
      border-radius: 13px;
      padding: 8px 0;
      box-shadow: 0 1px 7px #ffebb34a;
      letter-spacing: -0.4px;
      transition: background 0.14s, color 0.14s;
    }
    .notice-btn-bar .btn-primary {
      background: linear-gradient(90deg,#ffb94a 0%,#ffa724 100%);
      border: none;
      color: #fff !important;
    }
    .notice-btn-bar .btn-primary:hover {
      background: linear-gradient(90deg,#ffa724 10%,#ff8800 100%);
      color: #fff !important;
    }
    .notice-btn-bar .btn-secondary {
      background: #eee;
      color: #666;
      border: none;
    }
    .notice-btn-bar .btn-secondary:hover {
      background: #f7e6c3;
      color: #ff8800;
    }
    .notice-btn-bar .btn-danger {
      background: #e03e3e;
      color: #fff;
      border: none;
    }
    .notice-btn-bar .btn-danger:hover {
      background: #bc2525;
      color: #fff;
    }
    @media (max-width: 950px) {
      .notice-detail-container { padding: 14px 5vw 18px 5vw; }
      .notice-title { font-size: 1.2rem;}
    }
    @media (max-width: 650px) {
      .notice-title-wrap { flex-direction: column; align-items: stretch; padding: 17px 2vw 13px 2vw;}
      .notice-detail-container { padding: 0; }
      .notice-btn-bar .btn { width: 100%; margin-bottom: 9px; }
    }
  </style>
</head>
<body>
<div class="notice-detail-container">
  <!-- 제목 + 카테고리 -->
  <div class="notice-title-wrap">
    <div class="notice-title">${notice.noticeTitle}</div>
    <span class="notice-category-badge">${notice.categoryName}</span>
  </div>
  <!-- 상세 테이블 -->
  <table class="table notice-info-table">
    <tr>
      <th>작성자</th>
      <td>${notice.admName}</td>
      <th>작성일</th>
      <td>${notice.createAt}</td>
    </tr>
    <tr>
      <th>상태</th>
      <td>
        <c:choose>
          <c:when test="${notice.isUsing == 'Y'}">
            <span class="notice-state-badge">사용중</span>
          </c:when>
          <c:otherwise>
            <span class="notice-state-badge off">비활성화</span>
          </c:otherwise>
        </c:choose>
      </td>
      <th>첨부파일</th>
      <td>
        <c:if test="${not empty pictureList}">
          <div class="d-flex flex-wrap gap-2">
            <c:forEach var="pic" items="${pictureList}">
              <img src="${pageContext.request.contextPath}${pic.picDir}" alt="첨부이미지" class="notice-img-thumb" />
            </c:forEach>
          </div>
        </c:if>
        <c:if test="${empty pictureList}">
          <span class="text-muted">첨부 이미지 없음</span>
        </c:if>
      </td>
    </tr>
  </table>
  <!-- 내용 블록 -->
  <div class="notice-content-block">${notice.content}</div>

  <!-- 하단 버튼 바 -->
  <div class="notice-btn-bar">
    <a href="${pageContext.request.contextPath}/admin/main?view=noticelist" class="btn btn-secondary">목록으로</a>
    <div class="d-flex gap-2">
      <a href="${pageContext.request.contextPath}/admin/noticeupdate?noticeId=${notice.noticeId}" class="btn btn-primary">수정</a>
      <button type="button" id="deleteNoticeBtn" class="btn btn-danger" data-id="${notice.noticeId}">삭제</button>
    </div>
  </div>
</div>
<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
$(function () {
  $('#deleteNoticeBtn').on('click', function () {
    const noticeId = $(this).data('id');
    if (!confirm('정말 이 공지사항을 삭제하시겠습니까?')) return;
    $.ajax({
      url: "${pageContext.request.contextPath}/admin/noticedelete.do",
      method: "POST",
      contentType: "application/json",
      data: JSON.stringify([noticeId]),
      success: function (res) {
        if (res === "success") {
          alert("삭제 성공");
          location.href = "${pageContext.request.contextPath}/admin/main?view=noticelist";
        } else {
          alert("삭제 실패: " + res);
        }
      },
      error: function () {
        alert("서버 오류로 삭제 실패");
      }
    });
  });
});
</script>
</body>
</html>
