<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page session="true"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>동네살이 - 아이디&비밀번호 찾기</title>
<link rel="icon" href="${pageContext.request.contextPath}/resources/images/default/동네사리.png" type="image/png">
<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/footer.css">
<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/header.css">

<style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }

        :root {
            --carrot-color: #ff6f00;
            --carrot-hover: #e65100;
            --gray-50: #f9fafb;
            --gray-100: #f3f4f6;
            --gray-200: #e5e7eb;
            --gray-300: #d1d5db;
            --gray-400: #9ca3af;
            --gray-500: #6b7280;
            --gray-700: #374151;
            --gray-900: #111827;
            --shadow-md: 0 4px 6px -1px rgba(0, 0, 0, 0.1), 0 2px 4px -1px rgba(0, 0, 0, 0.06);
            --shadow-lg: 0 10px 15px -3px rgba(0, 0, 0, 0.1), 0 4px 6px -2px rgba(0, 0, 0, 0.05);
        }

        body {
            font-family: 'Inter', 'Pretendard', -apple-system, BlinkMacSystemFont, 'Segoe UI', sans-serif;
            background: var(--gray-50);
            color: var(--gray-900);
            line-height: 1.6;
        }

        main {
            display: flex;
            align-items: center;
            justify-content: center;
            min-height: 60vh;
            padding: 3rem 1rem;
        }

        .find-container {
            background: white;
            border-radius: 16px;
            box-shadow: var(--shadow-lg);
            padding: 3rem;
            max-width: 720px;
            width: 100%;
        }

        .find-header {
            text-align: center;
            margin-bottom: 3rem;
        }

        .find-header .icon {
            width: 80px;
            height: 80px;
            background: linear-gradient(135deg, var(--carrot-color), var(--carrot-hover));
            border-radius: 50%;
            display: flex;
            align-items: center;
            justify-content: center;
            margin: 0 auto 1.5rem;
            font-size: 2rem;
            color: white;
        }

        .find-header h1 {
            font-size: 1.875rem;
            font-weight: 700;
            color: var(--gray-900);
            margin-bottom: 0.75rem;
        }

        .find-header p {
            color: var(--gray-500);
            font-size: 1rem;
            line-height: 1.6;
        }

        .find-options {
            display: grid;
            grid-template-columns: 1fr auto 1fr;
            gap: 2rem;
            align-items: center;
        }

        .find-option {
            border: 2px solid var(--gray-200);
            border-radius: 12px;
            padding: 2rem;
            text-align: center;
            transition: all 0.3s ease;
            cursor: pointer;
            background: white;
            color: inherit;
            font-family: inherit;
            font-size: inherit;
        }

        .find-option:hover {
            border-color: var(--carrot-color);
            background: var(--gray-50);
            transform: translateY(-2px);
            box-shadow: var(--shadow-md);
        }

        .find-option .option-icon {
            width: 60px;
            height: 60px;
            background: var(--gray-100);
            border-radius: 50%;
            display: flex;
            align-items: center;
            justify-content: center;
            margin: 0 auto 1rem;
            font-size: 1.5rem;
            transition: all 0.3s ease;
        }

        .find-option:hover .option-icon {
            background: var(--carrot-color);
            color: white;
        }

        .find-option h3 {
            font-size: 1.25rem;
            font-weight: 600;
            color: var(--gray-900);
            margin-bottom: 0.5rem;
        }

        .find-option p {
            color: var(--gray-500);
            font-size: 0.875rem;
            line-height: 1.5;
        }

        .divider {
            display: flex;
            flex-direction: column;
            align-items: center;
            justify-content: center;
            height: 100%;
            min-height: 120px;
        }

        .divider::before,
        .divider::after {
            content: '';
            width: 1px;
            height: 40px;
            background: var(--gray-200);
        }

        .divider span {
            padding: 1rem 0;
            color: var(--gray-400);
            font-size: 0.875rem;
            font-weight: 500;
        }

        /* 반응형 */
        @media (max-width: 768px) {
            .find-container {
                max-width: 480px;
                padding: 2rem 1.5rem;
                margin: 1rem;
                border-radius: 12px;
            }

            .find-options {
                grid-template-columns: 1fr;
                gap: 1.5rem;
            }

            .divider {
                flex-direction: row;
                min-height: auto;
                margin: 1rem 0;
            }

            .divider::before,
            .divider::after {
                width: auto;
                height: 1px;
                flex: 1;
            }

            .divider span {
                padding: 0 1rem;
            }

            .find-header h1 {
                font-size: 1.5rem;
            }

            .find-option {
                padding: 1.5rem;
            }

            .find-option .option-icon {
                width: 50px;
                height: 50px;
                font-size: 1.25rem;
            }
        }

        /* 접근성 */
        .find-option:focus {
            outline: 2px solid var(--carrot-color);
            outline-offset: 2px;
        }
</style>

<script src="<%=request.getContextPath()%>/resources/js/member/lostidpw.js"></script>

</head>
<body data-context="<%=request.getContextPath()%>">

<%@ include file="/WEB-INF/views/board/header.jsp" %>

<main>
    <div class="find-container">
        <div class="find-header">
            <div class="icon">🔍</div>
            <h1>계정 찾기</h1>
            <p>걱정하지 마세요! 아이디나 비밀번호를<br>쉽게 찾을 수 있어요.</p>
        </div>

        <div class="find-options">
            <button type="button" class="find-option" id="id-find-btn">
                <div class="option-icon">👤</div>
                <h3>아이디 찾기</h3>
                <p>등록한 이메일 주소로<br>아이디를 확인할 수 있어요</p>
            </button>

            <div class="divider">
                <span>또는</span>
            </div>

            <button type="button" class="find-option" id="pw-reset-btn">
                <div class="option-icon">🔑</div>
                <h3>비밀번호 재설정</h3>
                <p>새로운 비밀번호를<br>안전하게 설정해보세요</p>
            </button>
        </div>
    </div>
</main>

<!-- footer -->
<%@ include file="/WEB-INF/views/common/footer.jsp" %>
</body>
</html>