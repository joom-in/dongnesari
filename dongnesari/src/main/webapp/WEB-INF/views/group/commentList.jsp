<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<c:set var="ctx" value="${pageContext.request.contextPath}" />

<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="UTF-8">
  <title>댓글 목록</title>
  <link rel="stylesheet" href="${ctx}/resources/css/header.css">
  <link rel="stylesheet" href="${ctx}/resources/css/footer.css">
  <link rel="stylesheet" href="${ctx}/resources/css/group-comment.css">
</head>
<body style="display:flex; flex-direction:column; min-height:100vh;">

  <!-- 헤더 include -->
  <jsp:include page="/WEB-INF/views/common/header.jsp" />

  <div class="comment-list-container" style="flex:1;">
    <h3>댓글</h3>

    <c:choose>
      <!-- 컨트롤러에서 comments 라는 이름으로 넘겨주셨으니 items 도 comments -->
      <c:when test="${not empty comments}">
        <ul class="comment-list">
          <c:forEach var="comment" items="${comments}">
            <li class="comment-item">
              <span class="comment-author">${comment.authorId}</span>
              <span class="comment-content">${comment.content}</span>
              <span class="comment-date">
                <fmt:formatDate value="${comment.createdAt}" pattern="yyyy-MM-dd HH:mm" />
              </span>
            </li>
          </c:forEach>
        </ul>
      </c:when>
      <c:otherwise>
        <div class="empty-msg">등록된 댓글이 없습니다.</div>
      </c:otherwise>
    </c:choose>

    <hr/>

    <form action="${ctx}/group/comments/create" method="post" class="comment-form">
      <input type="hidden" name="groupId" value="${param.groupId}" />
      <input type="hidden" name="postId"  value="${param.postId}" />
      <textarea name="content" rows="3" placeholder="댓글을 입력하세요" required></textarea>
      <button type="submit" class="btn">댓글 등록</button>
    </form>
  </div>

  <!-- footer include -->
  <jsp:include page="/WEB-INF/views/common/footer.jsp" />

</body>
</html>