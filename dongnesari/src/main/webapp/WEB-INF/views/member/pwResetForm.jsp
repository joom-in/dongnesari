<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%-- pwResetForm.jsp --%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>동네살이 - 비밀번호 재설정</title>

<link rel="icon" href="${pageContext.request.contextPath}/resources/images/default/동네사리.png" type="image/png">
<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/footer.css">
<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/header.css">


<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.6/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-4Q6Gf2aSP4eDXB8Miphtr37CMZZQ5oXLH2yaXMJ2w8e2ZtHTl7GptT4jmndRuHDT" crossorigin="anonymous">

<script src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.1/jquery.min.js"></script>
<script src="https://cdn.jsdelivr.net/npm/jquery-serializejson@3.2.1/jquery.serializejson.min.js"></script>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.6/dist/js/bootstrap.bundle.min.js" integrity="sha384-j1CDi7MgGQ12Z7Qab0qlWQ/Qqz24Gc6BM0thvEMVjHnfYGF0rmFCozFSxQBxwHKO" crossorigin="anonymous"></script> <%-- xintegrity -> integrity 로 수정 --%>

<%-- 비밀번호 재설정 폼 전용 CSS --%>
<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/pwResetForm.css">

<script>
const contextPath = '<%= request.getContextPath() %>';
</script>

</head>
<body>

<%@ include file="/WEB-INF/views/board/header.jsp"%>

<main>
	<div class="find-container">
		<a href="${pageContext.request.contextPath}/member/lostidpw" class="back-link">계정 찾기로 돌아가기</a>

		<div class="find-header">
			<h1>새 비밀번호 설정</h1>
			<p>
				이제 새로운 비밀번호를 설정해주세요.<br>안전한 비밀번호로 계정을 보호하세요.
			</p>
		</div>

		<form id="pw-reset-form">
			<!-- 아이디 (읽기 전용) -->
			<div class="form-group">
				<label for="user-id-display" class="form-label">아이디</label>
				<input type="text" class="form-input" value="<%=session.getAttribute("pwReset-loginId") %>" disabled>
				<input type="hidden" name="loginId" value="<%=session.getAttribute("pwReset-loginId") %>">
				<div class="form-text">비밀번호를 재설정할 계정입니다</div>
			</div>

			<!-- 새 비밀번호 -->
			<div class="form-group">
				<label for="user-pw" class="form-label">새 비밀번호</label>
				<input type="password" class="form-input" id="user-pw" name="password" placeholder="영문/숫자/특수문자 혼합 8~20글자">
				<div id="pw-msg" class="form-text">영문/숫자/특수문자를 포함하여 8~20글자로 입력해주세요</div>
			</div>

			<!-- 새 비밀번호 확인 -->
			<div class="form-group">
				<label for="user-pw2" class="form-label">새 비밀번호 확인</label>
				<input type="password" class="form-input" id="user-pw2" placeholder="비밀번호를 한번 더 입력하세요">
				<div id="pw2-msg" class="form-text">위에서 입력한 비밀번호를 다시 한번 입력해주세요</div>
			</div>

			<button type="button" class="btn btn-primary" id="pw-reset-btn">비밀번호 변경</button>
		</form>
	</div>
</main>

<!-- footer -->
<%@ include file="/WEB-INF/views/common/footer.jsp"%>

<script src="${pageContext.request.contextPath}/resources/js/member/pwResetForm.js"></script>

</body>
</html>