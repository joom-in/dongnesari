<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>

<c:set var="ctx" value="${pageContext.request.contextPath}" />

<%-- 1. 최상위 div의 클래스 이름을 CSS에 맞게 'mypage-summary-container'로 변경 --%>
<div class="mypage-summary-container">

  <%-- 2. 프로필 헤더 부분의 클래스 이름을 CSS에 맞게 수정 --%>
  <div class="mypage-summary-header">
    <div class="mypage-summary-img-wrapper">
      <img src="<c:choose>
                 <c:when test='${not empty myPageInfo.profile.picOrder and myPageInfo.profile.picOrder != 0}'>
                   ${ctx}/image/view?picOrder=${fn:escapeXml(myPageInfo.profile.picOrder)}
                 </c:when>
                 <c:otherwise>
                   ${ctx}/image/view?picOrder=1
                 </c:otherwise>
               </c:choose>"
           alt="${fn:escapeXml(myPageInfo.nickname)} 프로필" />
    </div>
    <div class="mypage-summary-text">
      <h3><c:out value="${myPageInfo.nickname}" /></h3>
      <p>
        <c:choose>
          <c:when test="${not empty myPageInfo.bio}">
            <c:out value="${myPageInfo.bio}" />
          </c:when>
          <c:otherwise>
            소개말이 아직 없습니다.
          </c:otherwise>
        </c:choose>
      </p>
    </div>
  </div>

  <%-- 3. 기본 정보 테이블 부분의 클래스 이름을 CSS에 맞게 수정 --%>
  <div class="mypage-summary-table-wrapper">
    <h4>회원 기본 정보</h4>
    <table class="mypage-summary-table">
      <tr><th>아이디</th><td><c:out value="${myPageInfo.loginId}" /></td></tr>
      <tr><th>이름</th><td><c:out value="${myPageInfo.name}" /></td></tr>
      <tr><th>이메일</th><td><c:out value="${myPageInfo.email}" /></td></tr>
      <tr><th>가입일</th><td><c:out value="${myPageInfo.joinDate}" /></td></tr>
    </table>
  </div>

  <%-- 4. 내가 작성한 글 부분의 클래스 이름을 CSS에 맞게 수정 --%>
  <div class="mypage-posts">
    <h4>내가 작성한 글</h4>
    <c:choose>
      <c:when test="${not empty myPagePosts}">
        <ul class="mypage-post-list">
          <c:forEach var="post" items="${myPagePosts}">
            <li>
              <a href="${ctx}/board/detail?post_id=${post.postId}">
                <c:out value="${post.postTitle}" />
              </a>
              <span class="post-date">(<c:out value="${post.createAt}" />)</span>
            </li>
          </c:forEach>
        </ul>
      </c:when>
      <c:otherwise>
        <p class="no-posts">아직 작성하신 글이 없습니다.</p>
      </c:otherwise>
    </c:choose>
  </div>
</div>