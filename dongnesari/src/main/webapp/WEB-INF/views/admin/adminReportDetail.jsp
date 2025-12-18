<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="post" value="${admin_report_detail.postDetailDTO}" />
<c:set var="report" value="${admin_report_detail.reportDetailDTO}" />
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>📄 신고 내용 확인</title>
<link href="https://fonts.googleapis.com/css2?family=Roboto:wght@400;700&display=swap" rel="stylesheet">
<link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css" rel="stylesheet">
<style>
body {
  background: linear-gradient(145deg, #ffeac3 0%, #fff7ea 100%);
  font-family: 'Roboto', 'Apple SD Gothic Neo', 'Noto Sans KR', sans-serif;
  min-height: 100vh;
}
.post-detail-wrap {
  background: #fff;
  border-radius: 28px;
  box-shadow: 0 2px 22px #ffe2b8a2;
  max-width: 900px;
  margin: 40px auto 48px auto;
  padding: 52px 48px 48px 48px;
}
.post-detail-top {
  margin-bottom: 10px;
}
.post-title-card {
  display: flex;
  align-items: flex-start;
  gap: 14px;
  padding: 26px 30px 22px 32px;
  background: linear-gradient(90deg,#fff6df 50%,#fffbe9 100%);
  border-radius: 17px 17px 0 0;
  border-bottom: 2.5px solid #ffe1a9;
  box-shadow: 0 1.5px 8px #ffecbf0d;
}
.post-title {
  font-size: 2.16rem;
  font-weight: 900;
  color: #ff9800;
  letter-spacing: -1.4px;
  line-height: 1.3;
  flex: 1;
  margin: 0;
  word-break: break-all;
  text-shadow: 0 1px 0 #fff7e8;
}
.post-category-badge {
  display: inline-block;
  background: #f5f6fa;
  color: #606877;
  font-size: 1.02em;
  font-weight: 700;
  padding: 6px 17px 6px 16px;
  border-radius: 15px;
  border: 1.2px solid #d3dae6;
  box-shadow: 0 1px 4px #e5e8ef80;
  margin-left: 12px;
  margin-top: 4px;
  letter-spacing: 0.7px;
  vertical-align: middle;
}
.post-util-btns {
  margin-top: 12px;
  text-align: right;
}
.post-util-btns button {
  font-size: 1.07rem; border-radius: 10px; border: 1px solid #ffe2b8;
  background: #fffaee; color: #c98a2b; margin-left: 7px; padding: 5px 18px;
  font-weight: 700; transition: background .15s;
}
.post-util-btns button:hover { background: #ffe2b8; color: #fff; }
.post-meta {
  font-size: 0.99em; color: #a89772; margin: 16px 0 18px 2px; letter-spacing: -0.3px;
  display: flex; gap: 17px; flex-wrap: wrap;
}
.post-meta span { color: #b89560; font-weight: 500; }
.post-image-wrap {
  margin: 28px 0 20px 0; display: flex; flex-direction: column; gap: 16px;
  align-items: flex-start;
}
.post-image {
  max-width: 500px; width: 100%; border-radius: 15px; border: 2px solid #ffe1a9;
  background: #fffefc;
  box-shadow: 0 4px 22px #ffecb635;
}
.post-content {
  font-size: 1.23em; color: #443017; background: #fffaf4; border-radius: 14px;
  padding: 30px 23px; margin-bottom: 38px; min-height: 145px; line-height: 1.74;
  border: 1.3px solid #ffe8c5;
  word-break: break-all; white-space: pre-line;
}
.post-footer {
  border-top: 1.5px solid #ffefd3; padding-top: 19px;
  display: flex; gap: 38px; font-size: 1.13em; color: #e0a140;
  margin-bottom: 10px;
}
.post-like { margin-right: 16px; font-weight: 600; }
.post-reply { font-weight: 600; }

.comment-block {
  margin-top: 50px;
  background: #fffdfa;
  border-radius: 22px;
  box-shadow: 0 4px 22px #ffe9c547;
  border: 2px solid #ffecd3;
  padding: 34px 40px 28px 40px;
}
.comment-block h3 {
  color: #e19100;
  font-size: 1.22rem;
  font-weight: 900;
  margin-bottom: 18px;
  letter-spacing: -0.7px;
  display: flex;
  align-items: center;
  gap: 10px;
}
.comment-list {
  margin-top: 12px;
}
.comment-item {
  padding: 16px 4px 13px 4px;
  border-bottom: 1.3px solid #ffe7c7;
}
.comment-author {
  font-weight: 700;
  color: #ea9200;
  font-size: 1.08em;
}
.comment-content {
  margin-top: 3px;
  color: #5b4a36;
  font-size: 1.13em;
  line-height: 1.62;
}
.comment-date {
  font-size: 13px;
  color: #b59561;
  margin-top: 4px;
}
.comment-empty {
  color: #b5a285;
  text-align: center;
  padding: 25px 0 18px 0;
  font-size: 1.08em;
  font-weight: 500;
  letter-spacing: -0.5px;
}
.back-btn {
  display: block;
  margin: 38px auto 0 auto;
  padding: 10px 34px;
  background: linear-gradient(90deg,#ffb94a 0%,#ffa724 100%);
  color: #fff;
  border: none;
  border-radius: 12px;
  font-weight: bold;
  font-size: 1.05em;
  letter-spacing: -0.5px;
  box-shadow: 0 2px 10px 0 rgba(255,168,0,0.07);
  text-decoration: none;
  transition: background 0.18s, color 0.18s;
  cursor: pointer;
  width: auto;
  min-width: 96px;
  max-width: 230px;
  text-align: center;
}
.back-btn:hover {
  background: linear-gradient(90deg,#ffa724 10%,#ff8800 100%);
  color: #fff;
}
@media (max-width: 1100px) {
  .post-detail-wrap { max-width: 97vw; padding: 20px 5vw 20px 5vw; }
  .comment-block { padding: 18px 3vw 16px 3vw; }
  .post-image { max-width: 95vw; }
}
@media (max-width: 700px) {
  .post-detail-wrap { padding: 9px 0 18px 0; }
  .comment-block { padding: 10px 1vw 8px 1vw; }
  .back-btn { width: 98vw; padding: 12px 0; }
  .post-title-card { padding: 17px 4vw 13px 5vw; }
}

.report-fixed-panel {
  position: fixed;
  top: 200px;
  right: 100px;
  width: 300px;
  background: #f9f9f9;
  padding: 16px;
  border: 1px solid #ccc;
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0,0,0,0.1);
  z-index: 999;
  font-family: 'Roboto', sans-serif;
}

.report-fixed-panel h4 {
  margin: 12px 0 6px;
  font-size: 16px;
}

.reporter, .report-reason {
  background: #fff;
  padding: 10px;
  border: 1px solid #ddd;
  border-radius: 4px;
  white-space: pre-wrap;
  margin-bottom: 12px;
}

#admin-reply {
  width: 100%;
  height: 100px;
  font-size: 14px;
  resize: none;
  padding: 8px;
  margin-bottom: 12px;
  border: 1px solid #ccc;
  border-radius: 4px;
}

.admin-action-buttons button {
  display: inline-block;
  margin-right: 6px;
  margin-bottom: 4px;
  padding: 8px 12px;
  font-size: 14px;
  font-weight: bold;
  border: none;
  border-radius: 4px;
  cursor: pointer;
}

.btn-hide {
  background-color: #ffc107;
}

.btn-delete {
  background-color: #dc3545;
  color: white;
}

.btn-reject {
  background-color: #6c757d;
  color: white;
}

.admin-action-buttons button:hover {
  opacity: 0.9;
}

</style>
</head>
<body>
<div class="post-detail-wrap">
    <!-- 제목/카테고리/상단 버튼 -->
  <div class="post-title-card">
    <div class="post-title">${post.postTitle}</div>
    <span class="post-category-badge">${post.categoryName}</span>
  </div>
  <div class="post-util-btns">
    <button class="post-del-btn">삭제</button>
  </div>
  <div class="post-meta">
    <span>작성자: ${post.nickname}</span>
    <span>조회수: ${post.viewCnt}</span>
    <span>작성일: ${post.formatedCreateAt}</span>
  </div>
  <!-- 이미지 -->
  <c:if test="${not empty post.imgInfos}">
  <div class="post-image-wrap">
    <c:forEach var="pic" items="${post.imgInfos}">
      <img class="post-image"
           src="${pageContext.request.contextPath}/image/view?picOrder=${pic.picOrder}"
           alt="첨부이미지" />
    </c:forEach>
  </div>
</c:if>
  
  <!-- 본문 -->
  <div class="post-content">${post.content}</div>
  <!-- 하단 좋아요/댓글수 -->
  <div class="post-footer">
    <span class="post-like"><i class="bi bi-heart-fill" style="color:#ff5e5e"></i> 좋아요 ${post.likeCnt}개</span>
    <span class="post-reply">댓글 ${post.replyCnt}개</span>
  </div>

  <!-- 댓글 영역 -->
  <div class="comment-block">
  <h3><i class="bi bi-chat-dots"></i> 댓글</h3>
  <div class="comment-list">
    <c:choose>
      <c:when test="${not empty replyList}">
        <c:forEach var="reply" items="${replyList}">
          <div class="comment-item">
            <div class="comment-author">${reply.nickname}</div>
            <div class="comment-content">${reply.replyContent}</div>
            <div class="comment-date">${reply.formatedCreateAt}</div>
          </div>
        </c:forEach>
      </c:when>
      <c:otherwise>
        <div class="comment-empty">등록된 댓글이 없습니다.</div>
      </c:otherwise>
    </c:choose>
  </div>
</div>
  <!-- 뒤로가기 -->
  <a href="#" class="back-btn"> 목록으로</a>
</div>

<!-- 오른쪽 상단 고정 패널 -->
<div class="report-fixed-panel">
  <h4>📌 신고자</h4>
  <div class="reporter">${report.nickname}</div>

  <h4>📌 신고 사유</h4>
  <div class="report-reason">${report.reason}</div>

  <h4>📝 관리자 답변</h4>
  <textarea id="admin-reply" placeholder="답변 내용을 입력하세요..."></textarea>

  <div class="admin-action-buttons">
    <button class="btn-delete" data-action="ACCEPT">삭제</button>
  	<button class="btn-reject" data-action="REJECT">신고반려</button>
  </div>
</div>

<script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
<script>

	const contextPath = '<%=request.getContextPath()%>';

	$(document).ready(function () {
	$(".back-btn").on("click", function (e) {
	    e.preventDefault();
	    $("#content").load("/dongnesari/admin/reportlist");
	});
    // 수정/삭제 기능은 필요시 JS에서 추가

// 버튼에 따라 실행할 동작을 바꿔서 전달.
$(document).ready(function () {
    $(".admin-action-buttons button").on("click", function () {
        const action = $(this).data("action"); // delete or reject
        const replyContent = $("#admin-reply").val().trim();

        const report = {
        	queryId: "${report.queryId}",
            targetType: "${report.targetType}",
            targetInfo: "${report.targetInfo}",
            reply: replyContent,
            action: action
        };

        handleReport(report);
    });
});
    
// 누른 버튼에 따라 신고에 대한 답변을 남기고,
// 신고를 받아들였을 경우 대상을 삭제 상태로 변경하는 함수.
// 요청이 성공했을 경우 신고 목록 페이지로 돌아간다.
function handleReport(reportData) {
    $.ajax({
        url: contextPath + "/admin/api/handlereport",
        method: "POST",
        contentType: "application/json",
        dataType: "json",
        data: JSON.stringify(reportData),
        success: function (res) {
            if (res.status === 'ok') {
                alert("처리가 완료되었습니다.");
                $("#content").load(contextPath + "/admin/reportlist");
            } else {
                alert(res.message);
            }
        },
        error: function (xhr) {
            alert("서버 오류가 발생했습니다.");
            console.error(xhr);
        }
    });
}
    
});
</script>
</body>
</html>
