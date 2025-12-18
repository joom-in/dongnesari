<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page session="true"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>회원가입</title>
<link rel="icon" href="${pageContext.request.contextPath}/resources/images/default/동네사리.png" type="image/png">
<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/header.css">
<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/registerForm.css">
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.6/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-4Q6Gf2aSP4eDXB8Miphtr37CMZZQ5oXLH2yaXMJ2w8e2ZtHTl7GptT4jmndRuHDT" crossorigin="anonymous">
<%-- <link rel="stylesheet" href="<%=request.getContextPath()%>/resources/css/registerForm.css"> --%>

<script src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.1/jquery.min.js"></script>
<script src="https://cdn.jsdelivr.net/npm/jquery-serializejson@3.2.1/jquery.serializejson.min.js"></script>
<script src="//t1.daumcdn.net/mapjsapi/bundle/postcode/prod/postcode.v2.js"></script>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.6/dist/js/bootstrap.bundle.min.js" integrity="sha384-j1CDi7MgGQ12Z7Qab0qlWQ/Qqz24Gc6BM0thvEMVjHnfYGF0rmFCozFSxQBxwHKO" crossorigin="anonymous"></script>
<script src="<%=request.getContextPath()%>/resources/js/member/registerForm.js"></script>



</head>
<body data-context="<%=request.getContextPath()%>">
<%@ include file="/WEB-INF/views/board/header.jsp" %>

<main>
    <div class="register-container">
        <div class="register-header">
            <h1>회원가입</h1>
            <p>동네살이에 오신 것을 환영합니다</p>
        </div>
        
        <div class="register-form">
            <form id="login-form">
                <!-- 아이디 -->
                <div class="form-row">
                    <div class="form-group">
                        <label for="user-id" class="form-label">아이디</label>
                        <div class="form-input-wrapper">
                            <input type="text" class="form-control" id="user-id" name="loginId" placeholder="영문/숫자 혼합 6~20글자">
                            <div id="id-msg" class="form-text">영문/숫자 혼합 6~20글자</div>
                        </div>
                    </div>
                </div>

                <!-- 비밀번호 -->
                <div class="form-row">
                    <div class="form-group">
                        <label for="user-pw" class="form-label">비밀번호</label>
                        <div class="form-input-wrapper">
                            <input type="password" class="form-control" id="user-pw" name="password" placeholder="영문/숫자 혼합 8~20글자">
                            <div id="pw-msg" class="form-text">영문/숫자 혼합 8~20글자</div>
                        </div>
                    </div>
                </div>

                <!-- 비밀번호 확인 -->
                <div class="form-row">
                    <div class="form-group">
                        <label for="user-pw2" class="form-label">비밀번호 확인</label>
                        <div class="form-input-wrapper">
                            <input type="password" class="form-control" id="user-pw2" placeholder="비밀번호를 한번 더 입력하세요">
                            <div id="pw2-msg" class="form-text">비밀번호를 한번 더 입력하세요</div>
                        </div>
                    </div>
                </div>

                <!-- 이름 -->
                <div class="form-row">
                    <div class="form-group">
                        <label for="user-name" class="form-label">이름</label>
                        <div class="form-input-wrapper">
                            <input type="text" class="form-control" id="user-name" name="name" placeholder="실명을 입력해주세요">
                            <div id="name-msg" class="form-text">실명을 입력해주세요</div>
                        </div>
                    </div>
                </div>

                <!-- 닉네임 -->
                <div class="form-row">
                    <div class="form-group">
                        <label for="nickname" class="form-label">닉네임</label>
                        <div class="form-input-wrapper">
                            <input type="text" class="form-control" id="nickname" name="nickname" placeholder="사용하실 닉네임을 입력하세요">
                            <div id="nick-msg" class="form-text">사용하실 닉네임을 입력하세요</div>
                        </div>
                    </div>
                </div>

                <!-- 주소 섹션 -->
                <div class="address-section">
                    <!-- 우편번호 -->
                    <div class="form-row">
                        <div class="form-group">
                            <label for="zipcode" class="form-label">우편번호</label>
                            <div class="form-input-wrapper">
                                <div class="input-group">
                                    <input type="text" class="form-control" id="zipcode" name="zipcode" placeholder="우편번호" readonly>
                                    <button type="button" class="btn btn-secondary" id="zipcode-search">우편번호 검색</button>
                                </div>
                            </div>
                        </div>
                    </div>

                    <!-- 기본주소 -->
                    <div class="form-row">
                        <div class="form-group">
                            <label for="base-addr" class="form-label">기본주소</label>
                            <div class="form-input-wrapper">
                                <input type="text" class="form-control" id="base-addr" name="baseAddr" placeholder="기본주소" readonly>
                            </div>
                        </div>
                    </div>

                    <!-- 상세주소 -->
                    <div class="form-row">
                        <div class="form-group">
                            <label for="plus-addr" class="form-label optional">상세주소</label>
                            <div class="form-input-wrapper">
                                <input type="text" class="form-control" id="plus-addr" name="plusAddr" placeholder="상세주소를 입력하세요">
                            </div>
                        </div>
                    </div>
                </div>

                <!-- 이메일 -->
                <div class="form-row">
                    <div class="form-group">
                        <label for="email" class="form-label">이메일</label>
                        <div class="form-input-wrapper">
                            <div class="input-group">
                                <input type="email" class="form-control" id="email" name="email" placeholder="이메일 주소를 입력하세요">
                                <button type="button" class="btn btn-primary" id="email-btn" disabled>인증번호 전송</button>
                                <div class="spinner visually-hidden" id="email-spin"></div>
                            </div>
                            <div id="email-msg" class="form-text">이메일 주소를 입력하세요</div>
                            
                            <!-- 이메일 인증 섹션 -->
                            <div class="verification-section collapse" id="veri-code-container">
                                <div class="input-group">
                                    <input type="text" class="form-control" id="veri-code" placeholder="인증코드를 입력하세요">
                                    <div class="timer-display" id="timer-box">05:00</div>
                                    <button type="button" class="btn btn-primary" id="code-btn">인증</button>
                                </div>
                                <div id="veri-msg" class="form-text"></div>
                            </div>
                        </div>
                    </div>
                </div>

                <button type="button" class="register-submit" id="register-btn" disabled>
                    회원가입
                </button>
            </form>
        </div>
    </div>
    
    <!-- 회원가입 완료 모달 -->
<div class="modal-overlay" id="success-modal">
    <div class="modal">
        <div class="modal-icon">✓</div>
        <h3>회원가입이 완료되었습니다!</h3>
        <p>동네살이에 가입해주셔서 감사합니다.<br>이제 로그인하여 서비스를 이용하실 수 있습니다.</p>
        <div class="modal-actions">
            <button type="button" class="btn btn-primary" id="go-login">로그인하러 가기</button>
        </div>
    </div>
</div>
    
</main>


</body>
</html>