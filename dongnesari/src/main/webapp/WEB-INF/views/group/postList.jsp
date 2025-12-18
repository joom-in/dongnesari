<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<c:set var="ctx" value="${pageContext.request.contextPath}" />

<%-- controller 에서 반드시 groupId 파라미터를 넘겨줘야 합니다. --%>
<%
    String groupId = request.getParameter("groupId");
%>

<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>모임 게시판</title>
    <link rel="stylesheet" href="${ctx}/resources/css/header.css" />
    <link rel="stylesheet" href="${ctx}/resources/css/footer.css" />
    <link rel="stylesheet" href="${ctx}/resources/css/group-board.css" />
</head>
<body>
  <jsp:include page="/WEB-INF/views/common/header.jsp" />

  <div class="group-board-container">
      <h2>모임 게시글 목록</h2>
      <div class="action-bar">
          <a href="${ctx}/group/posts/create?groupId=${groupId}" class="btn btn-write">글쓰기</a>
      </div>
      <table class="board-list">
          <thead>
              <tr>
                  <th>번호</th>
                  <th>제목</th>      
                  <th>내용</th>
                  <th>작성자</th>
                  <th>작성일</th>
                  <th>댓글</th>
              </tr>
          </thead>
          <tbody>
              <c:choose>
                 
                  <c:when test="${not empty posts}">
                      <c:forEach var="post" items="${posts}" varStatus="st">
                          <tr>
                              <td>${st.count}</td>
                              <td><c:out value="${post.title}" /></td>      
                              <td>
                                  <a href="${ctx}/group/posts/view?postId=${post.postId}&groupId=${groupId}">
                                      <c:out value="${post.content}" />
                                  </a>
                              </td>
                              <td><c:out value="${post.authorId}" /></td>
                              <td>
							  <fmt:formatDate value="${post.createdDate}" pattern="yyyy-MM-dd HH:mm" />
							</td>
                              <td><c:out value="${post.commentCount}" /></td>
                          </tr>
                      </c:forEach>
                  </c:when>
                  <c:otherwise>
                      <tr>
                          <td colspan="6" style="text-align:center;">게시글이 없습니다.</td>
                      </tr>
                  </c:otherwise>
              </c:choose>
          </tbody>
      </table>
  </div>

  <jsp:include page="/WEB-INF/views/common/footer.jsp" />
  <script src="${ctx}/resources/js/group/group-post-list.js" defer></script>
</body>
</html>