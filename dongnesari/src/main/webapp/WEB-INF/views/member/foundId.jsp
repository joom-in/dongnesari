<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>동네살이 - 아이디 찾기 결과</title>

<link rel="icon" href="${pageContext.request.contextPath}/resources/images/default/동네사리.png" type="image/png">
<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/footer.css">
<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/header.css">

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.6/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-4Q6Gf2aSP4eDXB8Miphtr37CMZZQ5oXLH2yaXMJ2w8e2ZtHTl7GptT4jmndRuHDT" crossorigin="anonymous">

<style>
:root {
    --carrot-color: #ff6f00;
    --carrot-hover: #e65100;
    --success-color: #10b981;
    --gray-50: #f9fafb;
    --gray-100: #f3f4f6;
    --gray-200: #e5e7eb;
    --gray-300: #d1d5db;
    --gray-500: #6b7280;
    --gray-700: #374151;
    --gray-900: #111827;
}

body {
    font-family: 'Inter', 'Pretendard', -apple-system, BlinkMacSystemFont, 'Segoe UI', sans-serif !important;
    color: var(--gray-900) !important;
}

main {
    display: flex !important;
    align-items: center !important;
    justify-content: center !important;
    min-height: 70vh !important;
    padding: 2rem 1rem !important;
}

.result-container {
    background: white !important;
    border-radius: 16px !important;
    border: 1px solid var(--gray-200) !important;
    padding: 3rem !important;
    max-width: 500px !important;
    width: 100% !important;
    text-align: center !important;
}

.result-header {
    margin-bottom: 2rem !important;
}

.success-icon {
    width: 64px;
    height: 64px;
    background: #32AAFF;
    border-radius: 50%;
    display: flex;
    align-items: center;
    justify-content: center;
    margin: 0 auto 1.5rem;
    font-size: 1.5rem;
    color: white;
}

.error-icon {
    width: 64px;
    height: 64px;
    background: #ef4444;
    border-radius: 50%;
    display: flex;
    align-items: center;
    justify-content: center;
    margin: 0 auto 1.5rem;
    font-size: 1.5rem;
    color: white;
}

.result-title {
    font-size: 1.5rem !important;
    font-weight: 700 !important;
    color: var(--gray-900) !important;
    margin-bottom: 0.75rem !important;
}

.result-description {
    color: var(--gray-500) !important;
    font-size: 0.95rem !important;
    margin-bottom: 2rem !important;
}

.id-list {
    background: var(--gray-50) !important;
    border-radius: 12px !important;
    padding: 1.5rem !important;
    margin: 2rem 0 !important;
    border: 1px solid var(--gray-200) !important;
}

.id-item {
    background: white !important;
    border: 1px solid var(--gray-200) !important;
    border-radius: 8px !important;
    padding: 1rem 1.5rem !important;
    margin: 0.75rem 0 !important;
    font-weight: 600 !important;
    font-size: 1.1rem !important;
    color: var(--gray-900) !important;
    letter-spacing: 0.5px !important;
}

.action-buttons {
    display: flex !important;
    gap: 0.75rem !important;
    justify-content: center !important;
    margin-top: 2rem !important;
}

.btn {
    padding: 0.875rem 1.5rem !important;
    border-radius: 8px !important;
    font-size: 0.875rem !important;
    font-weight: 600 !important;
    text-decoration: none !important;
    display: inline-flex !important;
    align-items: center !important;
    justify-content: center !important;
    transition: all 0.2s ease !important;
    border: none !important;
}

.btn-primary {
    background: #2563eb !important;  /* 조금 더 진한 파란색 */
    color: white !important;
}

.btn-primary:hover {
    background: #1d4ed8 !important;  /* 호버시 더 진한 파란색 */
    transform: translateY(-1px) !important;
    color: white !important;
    text-decoration: none !important;
    box-shadow: 0 4px 12px rgba(37, 99, 235, 0.3) !important;  /* 파란색 그림자 */
}

.btn-secondary {
    background: var(--gray-100) !important;
    color: var(--gray-700) !important;
    border: 1px solid var(--gray-300) !important;
}

.btn-secondary:hover {
    background: var(--gray-200) !important;
    color: var(--gray-700) !important;
    text-decoration: none !important;
}

.no-result {
    color: var(--gray-500) !important;
    font-size: 1rem !important;
    margin: 1rem 0 !important;
}

/* 반응형 */
@media (max-width: 640px) {
    .result-container {
        padding: 2rem 1.5rem !important;
        margin: 1rem !important;
    }
    
    .action-buttons {
        flex-direction: column !important;
    }
    
    .btn {
        width: 100% !important;
    }
}
</style>

</head>
<body data-context="<%=request.getContextPath()%>">

<%@ include file="/WEB-INF/views/board/header.jsp"%>

<main>
    <div class="result-container">
        <c:choose>
            <c:when test="${not empty requestScope.found_ids}">
                <div class="result-header">
                    <div class="success-icon">✓</div>
                    <h1 class="result-title">아이디를 찾았습니다!</h1>
                    <p class="result-description">등록된 이메일로 다음 아이디를 찾았어요.</p>
                </div>
                
                <div class="id-list">
                    <c:forEach var="id" items="${requestScope.found_ids}">
                        <div class="id-item">${id}</div>
                    </c:forEach>
                </div>
                
                <div class="action-buttons">
                    <a href="${pageContext.request.contextPath}/member/login" class="btn btn-primary">로그인하러 가기</a>
                    <a href="${pageContext.request.contextPath}/member/pwreset" class="btn btn-secondary">비밀번호 재설정</a>
                </div>
            </c:when>
            
            <c:otherwise>
                <div class="result-header">
                    <div class="error-icon">✗</div>
                    <h1 class="result-title">아이디를 찾을 수 없습니다</h1>
                    <p class="result-description">입력하신 이메일로 가입된 계정이 없어요.</p>
                </div>
                
                <div class="no-result">
                    <p>• 이메일 주소를 다시 확인해보세요</p>
                    <p>• 다른 이메일로 가입하셨을 수도 있어요</p>
                </div>
                
                <div class="action-buttons">
                    <a href="${pageContext.request.contextPath}/member/idfind" class="btn btn-primary">다시 찾기</a>
                    <a href="${pageContext.request.contextPath}/member/register" class="btn btn-secondary">회원가입</a>
                </div>
            </c:otherwise>
        </c:choose>
    </div>
</main>

<!-- footer -->
<%@ include file="/WEB-INF/views/common/footer.jsp"%>

</body>
</html>