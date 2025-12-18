<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>공지사항 - 동네살이</title>
<link rel="icon" href="${pageContext.request.contextPath}/resources/images/default/동네사리.png" type="image/png">
<link rel="stylesheet" href="<%=request.getContextPath()%>/resources/css/postDetail.css">
<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/footer.css">
<link rel="stylesheet" href="<%=request.getContextPath()%>/resources/css/header.css">

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script src="<%=request.getContextPath()%>/resources/js/post/postDetail.js"></script>

<style>
.report-info {
  margin-top: 20px;
  padding: 15px 20px;
  background-color: #f9f9f9;
  border-left: 4px solid #4DAEFF;
  border-radius: 8px;
  font-family: 'Segoe UI', sans-serif;
}

.report-progress {
  font-size: 16px;
  margin-bottom: 10px;
}

.admin-reply {
  font-size: 15px;
  background-color: #fff;
  padding: 10px;
  border-radius: 6px;
  border: 1px solid #ddd;
}
.admin-reply p {
  margin: 5px 0 0;
  white-space: pre-wrap;
}

.status-label {
  display: inline-block;
  padding: 4px 10px;
  margin-left: 6px;
  border-radius: 12px;
  color: white;
  font-size: 14px;
  font-weight: bold;
  min-width: 70px;
  text-align: center;
}

/* 상태별 배경색 */
.status-label.UNREAD {
  background-color: #888;
}

.status-label.TRANSFER {
  background-color: #4DAEFF;
}

.status-label.DONE {
  background-color: #4CAF50;
}

.status-label.REJECT {
  background-color: #F44336;
}
</style>

</head>

<body data-context-path="<%=request.getContextPath()%>">

	<jsp:include page="/WEB-INF/views/board/header.jsp" />
	
	<div class="container">
		<h1>공지사항</h1>

		<!-- 게시글 헤더 -->
		<div class="post-header">
			<div
				style="display: flex; justify-content: space-between; align-items: flex-start;">
				<div class="post-title">${notice.noticeTitle}</div>
				
			</div>
			<div class="post-info">
				<div>
					<strong>작성자:</strong> ${notice.admName}
				</div>
			</div>
		</div>

		<!-- 게시글 내용 -->
		<div class="post-content-area">
		
			<c:if test="${not empty notice.pictures}">
			<div class="post_imgs">
				<c:forEach var="pic" items="${notice.pictures}">
				    <img src="${pageContext.request.contextPath}/image/view?picOrder=${pic.picOrder}" alt="이미지" />
				</c:forEach>
			</div>
			</c:if>
			 
			<!-- 게시글 본문 -->
			<div class="post-content">${notice.content}</div>
			
		</div>

	</div>

<jsp:include page="/WEB-INF/views/common/footer.jsp" />

</body>


</html>