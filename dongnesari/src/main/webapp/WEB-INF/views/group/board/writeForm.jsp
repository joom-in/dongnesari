<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>소모임 글쓰기</title>
    <!-- Tailwind CSS CDN -->
    <script src="https://cdn.tailwindcss.com"></script>
    <!-- Google Fonts: Inter -->
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700&display=swap" rel="stylesheet">
    <!-- Icon Library: Phosphor Icons -->
    <script src="https://unpkg.com/@phosphor-icons/web"></script>
    <style>
        body {
            font-family: 'Inter', sans-serif;
            background-color: #f8f9fa;
        }
        .btn-karrot {
            background-color: #ff6f0f;
            color: white;
            transition: background-color 0.2s;
        }
        .btn-karrot:hover {
            background-color: #f0650e;
        }
        .form-input {
            width: 100%;
            padding: 0.75rem;
            border: 1px solid #d1d5db; /* gray-300 */
            border-radius: 0.5rem; /* rounded-lg */
            transition: border-color 0.2s, box-shadow 0.2s;
        }
        .form-input:focus {
            outline: none;
            border-color: #f97316; /* orange-500 */
            box-shadow: 0 0 0 2px #fb923c; /* orange-400 with opacity */
        }
    </style>
</head>
<body class="bg-gray-50">

    <div class="max-w-xl mx-auto bg-white min-h-screen pb-24">
        <!-- 헤더 -->
        <header class="p-4 border-b sticky top-0 bg-white z-10 flex items-center">
            <a href="<c:url value='/group/board/list?groupId=${param.groupId}'/>" class="text-gray-600">
                <i class="ph-arrow-left text-2xl"></i>
            </a>
            <h1 class="text-xl font-bold text-gray-800 text-center flex-grow">글쓰기</h1>
            <div class="w-8"></div> <!-- 오른쪽 공간 균형 맞추기용 더미 div -->
        </header>

        <!-- 글쓰기 폼 -->
        <main class="p-5">
            <form id="writeForm" action="<c:url value='/group/board/write'/>" method="post">
                <!-- groupId와 author는 사용자에게 보이지 않지만, 서버로 전송되어야 함 -->
                <input type="hidden" name="groupId" value="${param.groupId}"/>
                <input type="hidden" name="author" value="${sessionScope.login_data.loginId}"/>

                <div class="mb-6">
                    <label for="title" class="block text-lg font-semibold text-gray-700 mb-2">제목</label>
                    <input type="text" id="title" name="title" class="form-input" placeholder="글 제목을 입력해주세요" required/>
                </div>
                
                <div class="mb-4">
                    <label for="content" class="block text-lg font-semibold text-gray-700 mb-2">내용</label>
                    <textarea id="content" name="content" class="form-input" rows="12" placeholder="소모임 멤버들과 공유하고 싶은 이야기를 나눠보세요." required></textarea>
                </div>
            </form>
        </main>
        
    </div>

    <!-- 하단 고정 작성 완료 버튼 -->
    <footer class="fixed bottom-0 left-0 right-0 max-w-xl mx-auto bg-white p-4 border-t">
        <button type="submit" form="writeForm" class="w-full btn-karrot font-bold py-3 rounded-lg text-lg">
            작성 완료
        </button>
    </footer>

</body>
</html>