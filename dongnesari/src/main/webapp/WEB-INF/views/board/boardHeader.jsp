<%@page import="com.dongnesari.comm.util.하드코딩방지.어트리븉"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.dongnesari.comm.member.dto.SessionDTO"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/header.css">
<header>
    <!-- <div class="logo">  
        <div class="logo-text">동<span class="blue">네</span>살<span class="green">이</span></div>
    </div> -->
    
    <div class="logo">
    <img src="${pageContext.request.contextPath}/resources/img/dongnesari_logo.png" 
         alt="동네살이 로고" class="logo-img" />
  	</div>
    
    <div class="nav">
        <a href="/dongnesari/board/list?board_name=테스트">테스트게시판</a>
        <a href="/dongnesari/board/list?board_name=시설신고">시설물 신고</a>
        <a href="/dongnesari/board/list?board_name=칭찬">칭찬</a>
        <a href="/dongnesari/board/list?board_name=소모임">소모임</a>
        <a href="/dongnesari/board/list?board_name=사건사고">사건사고</a>
        <a href="/dongnesari/board/list?board_name=중고거래">중고거래</a>
        <a href="/dongnesari/board/list?board_name=동네생활">동네생활</a>
        <a href="/dongnesari/board/list?board_name=소식">소식</a>
    </div>
    
    <c:set var="sessionDTO" value="${sessionScope['login_data']}" />

    <c:choose>
        <c:when test="${not empty sessionScope['login_data']}">
            <div class="profile-container">
                <img src="<c:choose>
                     <c:when test='${not empty sessionScope.login_data.picOrder and sessionScope.login_data.picOrder != 0}'>
                       ${pageContext.request.contextPath}/image/view?picOrder=${sessionScope.login_data.picOrder}
                     </c:when>
                     <c:otherwise>
                       ${pageContext.request.contextPath}/image/view?picOrder=1
                     </c:otherwise>
                   </c:choose>"
               class="profile-img" id="profileIcon" />
                <div class="profile-dropdown" id="dropdownMenu">
                    <div class="user-info">
                        <strong>${sessionScope['login_data'].nickname}</strong><br>
                        <span>${sessionScope['login_data'].loginId}</span><br><br>
                    </div>
                    <div class="mypage">마이페이지</div>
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
</header>