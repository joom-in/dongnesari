<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page session="true"%>

<!DOCTYPE html>
<html lang="ko">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>동네살이 - 로그인</title>
<link rel="icon" href="${pageContext.request.contextPath}/resources/images/default/동네사리.png" type="image/png">
<script src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.1/jquery.min.js"></script>
<script src="https://cdn.jsdelivr.net/npm/jquery-serializejson@3.2.1/jquery.serializejson.min.js"></script>
<script src="https://developers.kakao.com/sdk/js/kakao.js"></script>
<style>
* {
    margin: 0;
    padding: 0;
    box-sizing: border-box;
}

body {
    font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, 'Helvetica Neue', Arial, sans-serif;
    height: 100vh;
    background: linear-gradient(135deg, #f8f9fa 0%, #e9ecef 100%);
}

.login-container {
    display: flex;
    height: 100vh;
    box-shadow: 0 0 50px rgba(0, 0, 0, 0.1);
}

/* 왼쪽 브랜딩 영역 */
.branding-section {
    flex: 1;
    background: linear-gradient(135deg, #ff6f00 0%, #ff9100 100%);
    display: flex;
    flex-direction: column;
    justify-content: center;
    align-items: center;
    color: white;
    position: relative;
    overflow: hidden;
}

.branding-section::before {
    content: '';
    position: absolute;
    top: -50%;
    left: -50%;
    width: 200%;
    height: 200%;
    background: url('data:image/svg+xml,<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 100 100"><circle cx="20" cy="20" r="2" fill="rgba(255,255,255,0.1)"/><circle cx="80" cy="80" r="2" fill="rgba(255,255,255,0.1)"/><circle cx="40" cy="60" r="1" fill="rgba(255,255,255,0.1)"/><circle cx="60" cy="40" r="1" fill="rgba(255,255,255,0.1)"/></svg>');
    animation: float 20s infinite linear;
}

@keyframes float {
    0% { transform: translateX(-100px) translateY(-100px); }
    100% { transform: translateX(100px) translateY(100px); }
}

.logo-section {
    text-align: center;
    z-index: 2;
}

.logo {
    font-size: 48px;
    font-weight: 700;
    margin-bottom: 16px;
    animation: fadeInUp 1s ease-out;
}

.tagline {
    font-size: 20px;
    font-weight: 400;
    margin-bottom: 40px;
    opacity: 0.9;
    animation: fadeInUp 1s ease-out 0.2s both;
    min-height: 30px;
}

.features-preview {
    display: flex;
    gap: 24px;
    animation: fadeInUp 1s ease-out 0.4s both;
}

.feature-item {
    text-align: center;
    padding: 16px;
    background: rgba(255, 255, 255, 0.1);
    border-radius: 12px;
    backdrop-filter: blur(10px);
    transition: transform 0.3s ease;
}

.feature-item:hover {
    transform: translateY(-5px);
}

.feature-icon {
    font-size: 28px;
    margin-bottom: 8px;
}

.feature-text {
    font-size: 14px;
    font-weight: 500;
}

/* 오른쪽 로그인 폼 */
.login-section {
    flex: 1;
    background: white;
    display: flex;
    flex-direction: column;
    justify-content: center;
    padding: 60px;
    position: relative;
    overflow-y: auto;
}

.login-header {
    text-align: center;
    margin-bottom: 40px;
}

.login-title {
    font-size: 32px;
    font-weight: 700;
    color: #212529;
    margin-bottom: 8px;
}

.login-subtitle {
    font-size: 16px;
    color: #6c757d;
}

.login-form {
    max-width: 400px;
    margin: 0 auto;
    width: 100%;
}

.form-group {
    margin-bottom: 24px;
}

.form-floating {
    position: relative;
}

.form-control {
    width: 100%;
    padding: 16px 20px;
    border: 2px solid #e9ecef;
    border-radius: 12px;
    font-size: 16px;
    transition: all 0.3s ease;
    background: #fafbfc;
}

.form-control:focus {
    outline: none;
    border-color: #ff6f00;
    background: white;
    box-shadow: 0 0 0 3px rgba(255, 111, 0, 0.1);
}

.form-label {
    position: absolute;
    top: 16px;
    left: 20px;
    color: #6c757d;
    font-size: 16px;
    transition: all 0.3s ease;
    pointer-events: none;
    background: #fafbfc;
    padding: 0 4px;
}

.form-control:focus + .form-label,
.form-control:not(:placeholder-shown) + .form-label {
    top: -8px;
    left: 16px;
    font-size: 12px;
    color: #ff6f00;
    background: white;
}

.btn-primary {
    width: 100%;
    background: #ff6f00;
    border: none;
    border-radius: 12px;
    padding: 16px;
    font-size: 16px;
    font-weight: 600;
    color: white;
    cursor: pointer;
    transition: all 0.3s ease;
    margin-bottom: 20px;
}

.btn-primary:hover {
    background: #ff9100;
    transform: translateY(-2px);
    box-shadow: 0 8px 25px rgba(255, 111, 0, 0.3);
}

.divider {
    display: flex;
    align-items: center;
    margin: 24px 0;
    color: #6c757d;
    font-size: 14px;
}

.divider::before,
.divider::after {
    content: '';
    flex: 1;
    height: 1px;
    background: #e9ecef;
}

.divider span {
    margin: 0 16px;
}

.btn-kakao {
    width: 100%;
    background: #FEE500;
    border: none;
    border-radius: 12px;
    padding: 16px;
    display: flex;
    align-items: center;
    justify-content: center;
    gap: 12px;
    font-size: 16px;
    font-weight: 600;
    color: #000;
    cursor: pointer;
    transition: all 0.3s ease;
    margin-bottom: 24px;
}

.btn-kakao:hover {
    background: #FDD500;
    transform: translateY(-2px);
    box-shadow: 0 8px 25px rgba(254, 229, 0, 0.3);
}

.action-links {
    display: flex;
    justify-content: space-between;
    margin-top: 24px;
}

.action-link {
    color: #6c757d;
    text-decoration: none;
    font-size: 14px;
    font-weight: 500;
    transition: color 0.3s ease;
}

.action-link:hover {
    color: #ff6f00;
}

.error-message {
    background: #fff5f5;
    color: #dc3545;
    padding: 12px 16px;
    border-radius: 8px;
    font-size: 14px;
    margin-bottom: 20px;
    border: 1px solid #f5c6cb;
    display: none;
}

.debug-section {
    margin-top: 40px;
    padding-top: 24px;
    border-top: 1px solid #e9ecef;
}

.debug-title {
    font-size: 14px;
    font-weight: 600;
    color: #6c757d;
    margin-bottom: 16px;
    text-align: center;
}

.debug-buttons {
    display: grid;
    grid-template-columns: 1fr 1fr;
    gap: 8px;
}

.btn-debug {
    background: #f8f9fa;
    border: 1px solid #dee2e6;
    border-radius: 8px;
    padding: 8px 12px;
    font-size: 12px;
    color: #495057;
    cursor: pointer;
    transition: all 0.3s ease;
}

.btn-debug:hover {
    background: #e9ecef;
}

/* 반응형 */
@media (max-width: 768px) {
    body {
        overflow: auto;
    }
    
    .login-container {
        flex-direction: column;
        height: auto;
        min-height: 100vh;
    }
    
    .branding-section {
        flex: 0 0 40vh;
        padding: 40px 20px;
        min-height: 300px;
    }
    
    .logo {
        font-size: 36px;
    }
    
    .tagline {
        font-size: 18px;
    }
    
    .features-preview {
        gap: 16px;
        flex-wrap: wrap;
        justify-content: center;
    }
    
    .login-section {
        padding: 40px 20px;
        min-height: 60vh;
    }
    
    .login-title {
        font-size: 28px;
    }
    
    .debug-buttons {
        grid-template-columns: 1fr;
    }
}

@keyframes fadeInUp {
    from {
        opacity: 0;
        transform: translateY(30px);
    }
    to {
        opacity: 1;
        transform: translateY(0);
    }
}

/* 타이핑 효과 */
.typing-animation {
    border-right: 2px solid rgba(255, 255, 255, 0.8);
    animation: blinkCursor 0.7s infinite;
}

@keyframes blinkCursor {
    0% { border-right-color: rgba(255, 255, 255, 0.8); }
    50% { border-right-color: transparent; }
    100% { border-right-color: rgba(255, 255, 255, 0.8); }
}
</style>
</head>
<body data-context="/dongnesari">

<div class="login-container">
    <!-- 왼쪽 브랜딩 영역 -->
    <div class="branding-section">
        <div class="logo-section">
            <div class="logo">🏠 동네살이</div>
            <div class="tagline">
                <span id="typingText" class="typing-animation"></span>
            </div>
            
            <div class="features-preview">
                <div class="feature-item">
                    <div class="feature-icon">🏘️</div>
                    <div class="feature-text">동네 커뮤니티</div>
                </div>
                <div class="feature-item">
                    <div class="feature-icon">📢</div>
                    <div class="feature-text">실시간 소식</div>
                </div>
                <div class="feature-item">
                    <div class="feature-icon">🤝</div>
                    <div class="feature-text">따뜻한 나눔</div>
                </div>
            </div>
        </div>
    </div>
    
    <!-- 오른쪽 로그인 폼 -->
    <div class="login-section">
        <div class="login-header">
            <h1 class="login-title">환영합니다</h1>
            <p class="login-subtitle">우리 동네와 다시 연결되세요</p>
        </div>
        
        <form class="login-form" id="login-form">
            <div id="error-msg" class="error-message">
                아이디와 비밀번호를 확인해주세요.
            </div>
            
            <div class="form-group">
                <div class="form-floating">
                    <input type="text" class="form-control" id="user-id" name="loginId" placeholder=" ">
                    <label class="form-label" for="user-id">아이디</label>
                </div>
            </div>
            
            <div class="form-group">
                <div class="form-floating">
                    <input type="password" class="form-control" id="user-pw" name="password" placeholder=" ">
                    <label class="form-label" for="user-pw">비밀번호</label>
                </div>
            </div>
            
            <button type="submit" class="btn-primary" id="login-btn">
                로그인
            </button>
            
            <div class="divider">
                <span>또는</span>
            </div>
            
            <button type="button" class="btn-kakao" onclick="kakaoLogin()">
                <svg width="18" height="18" viewBox="0 0 24 24" fill="currentColor">
                    <path d="M12 3c5.799 0 10.5 3.664 10.5 8.199 0 4.535-4.701 8.199-10.5 8.199a13.5 13.5 0 01-3.6-.495l-3.9 2.955V18.75c-2.2-1.539-3.5-3.831-3.5-6.551C1.5 6.664 6.201 3 12 3z"/>
                </svg>
                카카오로 간편 로그인
            </button>
            
            <div class="action-links">
                <a href="#" class="action-link" id="register-btn">회원가입</a>
                <a href="#" class="action-link" id="idpw-find-btn">ID/PW 찾기</a>
            </div>
            
            <!-- 디버그 섹션 -->
          <!-- <div class="debug-section">
                <div class="debug-title">개발자 도구</div>
                <div class="debug-buttons">
                    <button type="button" class="btn-debug" id="debug-login-btn">송 계정</button>
                    <button type="button" class="btn-debug" id="debug-login-btn2">김 계정</button>
                    <button type="button" class="btn-debug" id="debug-login-btn3">윤 계정</button>
                    <button type="button" class="btn-debug" id="debug-login-btn4">슈퍼팀장</button>
                </div>
            </div>  -->
        </form>
    </div>
</div>

<script>
// Kakao SDK 초기화
Kakao.init('82cbde8664e74fafacb4d8afb5971403');
console.log('Kakao SDK 초기화:', Kakao.isInitialized());

function kakaoLogin() {
    Kakao.Auth.authorize({
        redirectUri: window.location.protocol + '//' + window.location.host + '/dongnesari/member/kakaoCallback.do',
    });
}

// 타이핑 애니메이션
const messages = [
    "우리 동네의 모든 생활 정보",
    "이웃과 함께하는 따뜻한 소통",
    "안전하고 신뢰할 수 있는 커뮤니티",
    "실시간으로 공유하는 동네 소식"
];

const typingEl = document.getElementById("typingText");
let msgIndex = 0;
let charIndex = 0;

function type() {
    if (!typingEl) return;
    
    const currentMsg = messages[msgIndex];
    
    if (charIndex <= currentMsg.length) {
        typingEl.textContent = currentMsg.substring(0, charIndex);
        charIndex++;
        setTimeout(type, 100);
    } else {
        setTimeout(() => {
            erase();
        }, 2000);
    }
}

function erase() {
    if (!typingEl) return;
    
    const currentMsg = messages[msgIndex];
    
    if (charIndex >= 0) {
        typingEl.textContent = currentMsg.substring(0, charIndex);
        charIndex--;
        setTimeout(erase, 50);
    } else {
        msgIndex = (msgIndex + 1) % messages.length;
        charIndex = 0;
        setTimeout(type, 300);
    }
}

// 폼 유효성 검사
document.getElementById('login-form').addEventListener('submit', function(e) {
    e.preventDefault();
    
    const userId = document.getElementById('user-id').value.trim();
    const userPw = document.getElementById('user-pw').value.trim();
    const errorMsg = document.getElementById('error-msg');
    
    if (!userId || !userPw) {
        errorMsg.style.display = 'block';
        errorMsg.textContent = '아이디와 비밀번호를 입력해주세요.';
        return;
    }
    
    errorMsg.style.display = 'none';
    
    // 실제 로그인 처리 (기존 loginForm.js와 연동)
    console.log('로그인 시도:', { loginId: userId, password: userPw });
});

// 입력 시 에러 메시지 숨김
document.getElementById('user-id').addEventListener('input', function() {
    document.getElementById('error-msg').style.display = 'none';
});

document.getElementById('user-pw').addEventListener('input', function() {
    document.getElementById('error-msg').style.display = 'none';
});

// 페이지 로드 시 타이핑 애니메이션 시작
window.addEventListener('DOMContentLoaded', () => {
    setTimeout(type, 1000);
});

// 엔터키로 로그인
document.addEventListener('keypress', function(e) {
    if (e.key === 'Enter') {
        document.getElementById('login-form').dispatchEvent(new Event('submit'));
    }
});
</script>

<!-- 기존 로그인 스크립트 연결 -->
<script src="/dongnesari/resources/js/member/loginForm.js"></script>

</body>
</html>