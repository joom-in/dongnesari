<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.dongnesari.comm.member.dto.SessionDTO"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/header.css">

<header>
<div class="header-container">
  <div class="logo">
  <a href="${pageContext.request.contextPath}/main/home">
    <img src="${pageContext.request.contextPath}/resources/images/default/동네사리문구.png"
         alt="동네살이 로고" class="logo-img" />
    </a> 
  </div>
  

  <div class="nav">
    <!-- <a href="/dongnesari/board/list?board_name=테스트">테스트게시판</a> -->
    <a href="/dongnesari/board/list?board_name=동네생활">동네생활</a>
    <a href="/dongnesari/board/list?board_name=시설신고">시설물 신고</a>
    <a href="/dongnesari/board/list?board_name=소모임">소모임</a>
    <a href="/dongnesari/board/list?board_name=중고거래">중고거래</a>
    <a href="/dongnesari/board/list?board_name=소식">소식</a>
  </div>

  <c:set var="sessionDTO" value="${sessionScope['login_data']}" />

  <c:choose>
    <c:when test="${not empty sessionScope['login_data']}">
      <div class="profile-container">
        <img src="<c:choose>
           <c:when test='${not empty sessionScope.login_data.picOrder and sessionScope.login_data.picOrder != 0}'>
             <%-- 로그인한 사용자의 사진이 있으면 그걸 보여줌 --%>
             ${pageContext.request.contextPath}/image/view?picOrder=${sessionScope.login_data.picOrder}
           </c:when>
           <c:otherwise>
             <%-- 없으면 378번 기본 프로필 사진을 보여줌 --%>
             ${pageContext.request.contextPath}/image/view?picOrder=1
           </c:otherwise>
         </c:choose>"
     class="profile-img" id="profileIcon" />
        <div class="profile-dropdown" id="dropdownMenu">
          <div class="user-info">
            <strong>${sessionScope['login_data'].nickname}</strong>
            <span>${sessionScope['login_data'].loginId}</span><br><br>
          </div>
          <div class="mypage">
          <a href="${pageContext.request.contextPath}/member/mypage">마이페이지</a>
          </div>
          <hr>
          <div class="logout">
            <a href="${pageContext.request.contextPath}/member/logout">로그아웃</a>
          </div>
        </div>
      </div>
    </c:when>
    <c:otherwise>
      <div class="login-container">
        <a href="${pageContext.request.contextPath}/member/login" class="login-btn">로그인</a>
      </div>
    </c:otherwise>
  </c:choose>
  </div>
  
  <script>
document.addEventListener('DOMContentLoaded', function() {
    const profileContainer = document.querySelector('.profile-container');
    const profileImg = document.querySelector('.profile-img');
    
    if (profileImg && profileContainer) {
        // 프로필 이미지 클릭 시 드롭다운 토글
        profileImg.addEventListener('click', function(e) {
            e.stopPropagation();
            profileContainer.classList.toggle('active');
        });
        
        // 드롭다운 외부 클릭 시 닫기
        document.addEventListener('click', function(e) {
            if (!profileContainer.contains(e.target)) {
                profileContainer.classList.remove('active');
            }
        });
    }
});
</script>
  
</header>