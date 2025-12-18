<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>

<c:set var="ctx" value="${pageContext.request.contextPath}" />
<c:set var="loginUser" value="${requestScope.loginUser}" />

<%
    String groupId = request.getParameter("groupId");
    String postId  = request.getParameter("postId");
%>

<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="UTF-8">
  <title>${fn:escapeXml(post.title)}</title>
  <link rel="stylesheet" href="${ctx}/resources/css/header.css">
  <link rel="stylesheet" href="${ctx}/resources/css/footer.css">
  <link rel="stylesheet" href="${ctx}/resources/css/group-board.css">
</head>
<body style="display:flex; flex-direction:column; min-height:100vh;">

  <jsp:include page="/WEB-INF/views/common/header.jsp"/>

  <main style="flex:1; padding:2rem; max-width:800px; margin:0 auto;">

    <c:if test="${not empty post}">

      <div style="display:flex; justify-content:space-between; align-items:center; margin-bottom:1rem;">
        <h2 style="margin:0;">${fn:escapeXml(post.title)}</h2>
        <a href="${ctx}/group/info?groupId=${groupId}"
           class="btn"
           style="padding:.4rem .8rem; font-size:.9rem;">목록</a>
      </div>


      <div style="color:#666; font-size:.9rem; margin-bottom:1.5rem;">
        <span>작성자: ${fn:escapeXml(post.authorNickname)}</span> |
        <span>작성일:
          <fmt:formatDate value="${post.createdAt}" pattern="yyyy-MM-dd HH:mm"/>
        </span>
      </div>


      <div style="margin-bottom:1.5rem;">
        <pre style="white-space:pre-wrap; word-break:break-word; line-height:1.5;">
${fn:escapeXml(post.content)}
        </pre>
      </div>


      <c:if test="${not empty imageList}">
        <div style="display:flex; flex-wrap:wrap; gap:1rem; margin-bottom:1.5rem;">
          <c:forEach var="imgUrl" items="${imageList}">
            <img src="${imgUrl}"
                 alt="첨부 이미지"
                 style="max-width:100%; height:auto; border:1px solid #eee; border-radius:4px;"/>
          </c:forEach>
        </div>
      </c:if>


      <div style="margin-bottom:2rem;">
        <c:if test="${loginUser != null && loginUser.memId == post.authorId}">
          <a href="${ctx}/group/posts/edit?postId=${postId}&groupId=${groupId}"
             class="btn">수정</a>
          <a href="${ctx}/group/posts/delete?postId=${postId}&groupId=${groupId}"
             class="btn" onclick="return confirm('정말 삭제할까요?');">삭제</a>
        </c:if>
      </div>

      <section style="border-top:1px solid #eee; padding-top:1.5rem;">
        <h3 style="margin-bottom:1rem;">댓글</h3>

        <c:choose>

          <c:when test="${not empty comments}">
            <ul style="list-style:none; padding:0; margin:0 0 1.5rem 0;">
              <c:forEach var="cmt" items="${comments}">
                <li style="padding:1rem 0; border-bottom:1px solid #f0f0f0;">
                  <div style="font-size:.9rem; color:#444; margin-bottom:.5rem;">
                    <strong>${fn:escapeXml(cmt.authorId)}</strong>
                    <span style="color:#999; margin-left:.5rem;">
                      <fmt:formatDate value="${cmt.createdAt}" pattern="yyyy-MM-dd HH:mm"/>
                    </span>
                  </div>
                  <div style="font-size:.95rem; white-space:pre-wrap; word-break:break-word;">
                    ${fn:escapeXml(cmt.content)}
                  </div>
                </li>
              </c:forEach>
            </ul>
          </c:when>
          <c:otherwise>
            <p style="color:#777; margin-bottom:1.5rem;">등록된 댓글이 없습니다.</p>
          </c:otherwise>
        </c:choose>


        <c:if test="${loginUser != null}">
          <form method="post"
                action="${ctx}/group/comments/create"
                style="margin-top:1rem;">
            <input type="hidden" name="groupId" value="${groupId}" />
            <input type="hidden" name="postId"   value="${postId}"  />
            <textarea name="content"
                      rows="3"
                      required
                      placeholder="댓글을 입력하세요"
                      style="width:100%; padding:.5rem; border:1px solid #ccc; border-radius:4px; resize:vertical;"></textarea>
            <button type="submit"
                    class="btn"
                    style="margin-top:.5rem; float:right;">등록</button>
          </form>
        </c:if>
      </section>
    </c:if>

    <c:if test="${empty post}">
      <p>존재하지 않는 게시글입니다.</p>
    </c:if>
  </main>

  <jsp:include page="/WEB-INF/views/common/footer.jsp"/>
</body>
</html>