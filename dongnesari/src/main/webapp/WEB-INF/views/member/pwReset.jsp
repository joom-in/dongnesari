<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page session="true"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>동네살이 - 비밀번호 재설정</title>

<link rel="icon" href="${pageContext.request.contextPath}/resources/images/default/동네사리.png" type="image/png">
<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/footer.css">
<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/header.css">

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.6/dist/css/bootstrap.min.css" rel="stylesheet"
	integrity="sha384-4Q6Gf2aSP4eDXB8Miphtr37CMZZQ5oXLH2yaXMJ2w8e2ZtHTl7GptT4jmndRuHDT" crossorigin="anonymous">
<script src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.1/jquery.min.js"></script>
<script src="https://cdn.jsdelivr.net/npm/jquery-serializejson@3.2.1/jquery.serializejson.min.js"></script>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.6/dist/js/bootstrap.bundle.min.js" integrity="sha384-j1CDi7MgGQ12Z7Qab0qlWQ/Qqz24Gc6BM0thvEMVjHnfYGF0rmFCozFSxQBxwHKO" crossorigin="anonymous"></script>
<script src="<%=request.getContextPath()%>/resources/js/member/pwReset.js"></script>

<style>
:root {
	--carrot-color: #ff6f00;
	--carrot-hover: #e65100;
	--gray-50: #f9fafb;
	--gray-200: #e5e7eb;
	--gray-300: #d1d5db;
	--gray-500: #6b7280;
	--gray-700: #374151;
	--gray-900: #111827;
	--error-color: #ef4444;
}

body {
	font-family: 'Inter', 'Pretendard', -apple-system, BlinkMacSystemFont,
		'Segoe UI', sans-serif !important;
	color: var(--gray-900) !important;
}

main {
	display: flex !important;
	align-items: center !important;
	justify-content: center !important;
	min-height: 70vh !important;
	padding: 2rem 1rem !important;
}

.find-container {
	background: white !important;
	border-radius: 16px !important;
	border: 1px solid var(--gray-200) !important;
	padding: 3rem !important;
	max-width: 600px !important;
	width: 100% !important;
	box-shadow: none !important;
}

.find-header {
	text-align: center !important;
	margin-bottom: 2.5rem !important;
}

.find-header h1 {
	font-size: 1.75rem !important;
	font-weight: 700 !important;
	color: var(--gray-900) !important;
	margin-bottom: 1rem !important;
}

.find-header p {
	color: var(--gray-500) !important;
	font-size: 0.95rem !important;
	line-height: 1.5 !important;
}

.form-group {
	margin-bottom: 1.5rem !important;
}

.form-label {
	display: block !important;
	font-weight: 600 !important;
	font-size: 0.875rem !important;
	color: var(--gray-700) !important;
	margin-bottom: 0.5rem !important;
	text-transform: uppercase !important;
	letter-spacing: 0.025em !important;
}

.form-input {
	width: 100% !important;
	padding: 0.875rem 1rem !important;
	border: 2px solid var(--gray-200) !important;
	border-radius: 8px !important;
	font-size: 1rem !important;
	background: white !important;
	outline: none !important;
	box-shadow: none !important;
	height: 48px !important;
}

.form-input:focus {
	border-color: var(--carrot-color) !important;
	box-shadow: 0 0 0 3px rgba(255, 111, 0, 0.1) !important;
}

.input-group {
	display: flex !important;
	gap: 0.75rem !important;
	align-items: center !important;
}

.input-group .form-input {
	flex: 1 !important;
}

.btn-primary {
    background: var(--carrot-color) !important;
    color: white !important;
    border: none !important;
    border-radius: 8px !important;
    padding: 0.875rem 1.5rem !important;
    font-size: 0.875rem !important;
    font-weight: 600 !important;
    white-space: nowrap !important;
    height: 48px !important;
    display: flex !important;
    align-items: center !important;
    justify-content: center !important;
    transition: all 0.2s ease !important;
}

.btn-primary:hover {
    background: var(--carrot-hover) !important;
    transform: translateY(-1px) !important;
    box-shadow: 0 4px 12px rgba(255, 111, 0, 0.3) !important;
}

.btn-primary:disabled {
	background: var(--gray-300) !important;
	color: var(--gray-500) !important;
	transform: none !important;
	box-shadow: none !important;
	cursor: not-allowed !important;
}

.timer-display {
	color: var(--error-color) !important;
	padding: 0.875rem 1rem !important;
	border-radius: 8px !important;
	font-weight: 600 !important;
	font-size: 0.875rem !important;
	min-width: 80px !important;
	text-align: center !important;
	height: 48px !important;
	display: flex !important;
	align-items: center !important;
	justify-content: center !important;
}

.form-text {
	margin-top: 0.5rem !important;
	font-size: 0.875rem !important;
	color: var(--gray-500) !important;
}

.back-link {
	display: inline-flex !important;
	align-items: center !important;
	color: var(--gray-500) !important;
	text-decoration: none !important;
	font-size: 0.875rem !important;
	margin-bottom: 2rem !important;
}

.back-link:hover {
	color: var(--carrot-color) !important;
	text-decoration: none !important;
}

.back-link::before {
	content: '←';
	margin-right: 0.5rem;
}

/* 부트스트랩 collapse 기능 유지 */
.collapse {
	display: none;
}

.collapse.show {
	display: block;
	animation: slideDown 0.3s ease;
}

@keyframes slideDown {
	from { opacity: 0; transform: translateY(-10px); }
	to { opacity: 1; transform: translateY(0); }
}

#veri-code-container {
	background: var(--gray-50) !important;
	border-radius: 12px !important;
	padding: 1.5rem !important;
	margin-top: 1.5rem !important;
	border: 1px solid var(--gray-200) !important;
}

/* 반응형 */
@media (max-width: 640px) {
	.find-container {
		padding: 2rem 1.5rem !important;
		margin: 1rem !important;
	}
	.input-group {
		flex-direction: column !important;
		gap: 0.75rem !important;
		align-items: stretch !important;
	}
	.btn-primary {
		width: 100% !important;
	}
}
</style>

</head>
<body data-context="<%=request.getContextPath()%>">

<%@ include file="/WEB-INF/views/board/header.jsp"%>

<main>
	<div class="find-container">
		<a href="${pageContext.request.contextPath}/member/lostidpw" class="back-link">계정 찾기로 돌아가기</a>

		<div class="find-header">
			<h1>비밀번호 재설정</h1>
			<p>
				아이디와 가입시 사용한 이메일 주소를 입력하시면<br>새로운 비밀번호를 설정하실 수 있어요.
			</p>
		</div>

		<form id="pw-reset-form">
			<!-- 아이디 입력 -->
			<div class="form-group">
				<label for="user-id" class="form-label">아이디</label>
				<input type="text" class="form-input" id="user-id" name="loginId" placeholder="아이디를 입력하세요">
				<div class="form-text">비밀번호를 재설정할 계정의 아이디를 입력해주세요</div>
			</div>

			<!-- 이메일 입력 -->
			<div class="form-group">
				<label for="email" class="form-label">이메일 주소</label>
				<div class="input-group">
					<input type="email" class="form-input" id="email" name="email" placeholder="example@dongnesari.com">
					<button type="button" class="btn btn-primary" id="email-btn">인증번호 전송</button>
					<div class="spinner-border text-success visually-hidden" role="status" id="email-spin">
						<span class="visually-hidden">Loading...</span>
					</div>
				</div>
				<div class="form-text">가입시 사용한 이메일 주소를 정확히 입력해주세요</div>
			</div>

			<!-- 이메일 인증 섹션 -->
			<div class="collapse" id="veri-code-container">
				<div class="form-group">
					<label for="veri-code" class="form-label">인증 코드</label>
					<div class="input-group">
						<input type="text" class="form-input" id="veri-code" name="code" placeholder="6자리 인증코드 입력">
						<div class="timer-display" id="timer-box">05:00</div>
						<button type="button" class="btn btn-primary" id="code-btn">인증 확인</button>
					</div>
					<div id="veri-msg" class="form-text">이메일로 전송된 6자리 인증코드를 입력해주세요</div>
				</div>
			</div>
		</form>
	</div>
</main>

<!-- footer -->
<%@ include file="/WEB-INF/views/common/footer.jsp"%>

</body>
</html>