<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page session="true"%>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<% String contextPath = request.getContextPath(); %>

<nav class="navbar navbar-expand-lg bg-body-tertiary">
	<div class="container-fluid" style="background-color: orange; height: 60px;">
		<a class="navbar-brand" href="#">디버깅용 헤더</a>
		<button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav" aria-controls="navbarNav" aria-expanded="false" aria-label="Toggle navigation">
			<span class="navbar-toggler-icon"></span>
		</button>
		<div class="collapse navbar-collapse" id="navbarNav">
			<ul class="navbar-nav">
				<li class="nav-item">
					<a class="nav-link active"aria-current="page" href="<%=contextPath%>/board/main">메인화면</a>
				</li>
				
				<li class="nav-item dropdown">
					<a class="nav-link dropdown-toggle" href="#" role="button" data-bs-toggle="dropdown" aria-expanded="false">회원</a>
					<ul class="dropdown-menu">
						<li><a class="dropdown-item" href="<%=contextPath%>/member/login">로그인</a></li>
						<li><a class="dropdown-item" href="<%=contextPath%>/member/register">회원가입</a></li>
						<li><a class="dropdown-item" href="<%=contextPath%>/member/lostidpw">아이디/비번찾기</a></li>
						<li><a class="dropdown-item" href="<%=contextPath%>/member/profile?memId=${sessionScope.login_data.memId}">내 프로필</a></li>
						<li><a class="dropdown-item" href="<%=contextPath%>/member/mypage">마이페이지</a></li>
					</ul>
				</li>
				
				<li class="nav-item dropdown">
					<a class="nav-link dropdown-toggle" href="#" role="button" data-bs-toggle="dropdown" aria-expanded="false">게시판</a>
					<ul class="dropdown-menu">
						<li><a class="dropdown-item" href="/dongnesari/board/list?board_name=테스트">테스트게시판</a></li>
						<li><a class="dropdown-item"  href="/dongnesari/board/list?board_name=시설신고">시설물 신고</a></li>
					</ul>
				</li>
				
				<li class="nav-item dropdown">
					<a class="nav-link dropdown-toggle" href="#" role="button" data-bs-toggle="dropdown" aria-expanded="false">관리자</a>
					<ul class="dropdown-menu">
						<li><a class="dropdown-item" href="#">알아서</a></li>
						<li><a class="dropdown-item" href="#">채우십쇼</a></li>
					</ul>
				</li>
				
				<li class="nav-item dropdown">
					<a class="nav-link dropdown-toggle" href="#" role="button" data-bs-toggle="dropdown" aria-expanded="false">개발중</a>
					<ul class="dropdown-menu">
						<li><a class="dropdown-item" href="#">회원탈퇴</a></li>
					</ul>
				</li>
			</ul>
		</div>

<c:choose>
	<c:when test="${not empty sessionScope.login_data}">
		<span>회원번호 : ${login_data.memId}</span>
		<span>아이디 : ${login_data.loginId}</span>
		<span>닉네임 : ${login_data.nickname}</span>
		<button type="button" class="btn btn-warning"
			onclick="location.href='${pageContext.request.contextPath}/member/logout'">로그아웃</button>
	</c:when>
	<c:otherwise>
		<button type="button" class="btn btn-success"
			onclick="location.href='${pageContext.request.contextPath}/member/login'">로그인</button>
	</c:otherwise>
</c:choose>
		</div>
</nav>

</body>
</html>