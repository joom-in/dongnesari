<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>프로필 페이지</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/profile.css"/>
</head>
<body>
    <jsp:include page="/WEB-INF/views/common/header.jsp"/>

    <div class="profile-wrapper">
        <c:choose>
          <c:when test="${not empty profile.profile.picDir}">
            <img
              src="${pageContext.request.contextPath}/resources/img/${profile.profile.picDir}"
              alt="${profile.nickname} 프로필"
              class="profile-img-circle"/>
          </c:when>
          <c:otherwise>
            <img
              src="${pageContext.request.contextPath}/resources/img/default_profile.webp"
              alt="기본 프로필"
              class="profile-img-circle"/>
          </c:otherwise>
        </c:choose>

      <h1 class="profile-nickname">${profile.nickname}</h1>
      <p class="profile-bio">
        <c:choose>
          <c:when test="${not empty profile.bio}">${profile.bio}</c:when>
          <c:otherwise>아직 자기소개가 없습니다.</c:otherwise>
        </c:choose>
      </p>


    <c:if test="${sessionScope.login_data.memId == profile.memId}">
		  <button
		    type="button"
		    class="btn-profile-edit"
		    onclick="location.href='${pageContext.request.contextPath}/member/mypage'">
		    마이페이지
		  </button>
		</c:if>

    </div>
</body>
</html>