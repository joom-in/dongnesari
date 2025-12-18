<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c"   uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="fn"  uri="http://java.sun.com/jsp/jstl/functions" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>소모임 게시판 - ${post.title}</title>
    <script src="https://cdn.tailwindcss.com"></script>
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700&display=swap" rel="stylesheet">
    <script src="https://unpkg.com/@phosphor-icons/web"></script>
    <style>
        body { font-family: 'Inter', sans-serif; background-color: #f8f9fa; }
        .btn-karrot { background-color: #ff6f0f; color: white; transition: background-color 0.2s; }
        .btn-karrot:hover { background-color: #f0650e; }
        .form-input { width: 100%; padding: 0.75rem; border: 1px solid #d1d5db; border-radius: 0.5rem; transition: border-color 0.2s, box-shadow 0.2s; }
        .form-input:focus { outline: none; border-color: #f97316; box-shadow: 0 0 0 2px #fb923c; }
    </style>
</head>
<body class="bg-white">

    <div class="max-w-xl mx-auto min-h-screen pb-28">
        <!-- 헤더 -->
        <header class="p-4 border-b sticky top-0 bg-white z-10 flex items-center justify-between">
            <a href="<c:url value='/group/board/list?groupId=${post.groupId}'/>" class="text-gray-600">
                <i class="ph-arrow-left text-2xl"></i>
            </a>
            <h1 class="text-lg font-bold text-gray-800 absolute left-1/2 -translate-x-1/2">게시글</h1>
            <c:if test="${sessionScope.login_data.loginId == post.author}">
                <div class="flex items-center space-x-3">
                    <a href="<c:url value='/group/board/edit?groupId=${post.groupId}&postId=${post.postId}'/>" class="text-gray-600 hover:text-gray-900">수정</a>
                    <form id="deleteForm" action="<c:url value='/group/board/delete'/>" method="post" onsubmit="return confirm('정말 삭제하시겠습니까?');">
                        <input type="hidden" name="groupId" value="${post.groupId}" />
                        <input type="hidden" name="postId"   value="${post.postId}" />
                        <button type="submit" class="text-gray-600 hover:text-red-600">삭제</button>
                    </form>
                </div>
            </c:if>
        </header>

        <!-- 게시글 본문 -->
        <main class="p-5">
            <section>
                <h2 class="text-2xl font-bold text-gray-800">${post.title}</h2>
                <div class="flex items-center space-x-2 mt-3 text-sm text-gray-500">
                    <span>${post.author}</span>
                    <span>·</span>
                    <fmt:formatDate value="${post.createdAt}" pattern="yyyy.MM.dd HH:mm"/>
                </div>
                <div class="mt-8 text-gray-700 leading-relaxed text-base whitespace-pre-wrap">${post.content}</div>
            </section>
        </main>
        
        <hr class="border-gray-100 my-2">

        <!-- 댓글 목록 -->
        <section class="p-5">
            <h3 class="font-semibold mb-4">댓글 <c:if test="${not empty post.comments}">${fn:length(post.comments)}</c:if></h3>
            <c:if test="${empty post.comments}">
                <div class="text-center py-10 text-gray-400">
                    <i class="ph-chat-circle-dots text-4xl"></i>
                    <p class="mt-2">가장 먼저 댓글을 남겨보세요.</p>
                </div>
            </c:if>
            <div class="space-y-6">
                <c:forEach var="c" items="${post.comments}">
                    <div>
                        <div class="flex items-center space-x-3">
                            <span class="font-semibold text-gray-800">${c.author}</span>
                            <span class="text-xs text-gray-400"><fmt:formatDate value="${c.createdAt}" pattern="MM.dd HH:mm"/></span>
                        </div>
                        <p class="mt-1 text-gray-700">${c.content}</p>
                    </div>
                </c:forEach>
            </div>
        </section>
    </div>

    <!-- 하단 고정 댓글 입력창 -->
    <footer class="fixed bottom-0 left-0 right-0 max-w-xl mx-auto bg-white p-3 border-t">
        <form id="commentForm" action="<c:url value='/group/board/comment'/>" method="post" class="flex items-center space-x-2" onsubmit="submitComment(event)">
            <input type="hidden" name="postId"  value="${post.postId}"/>
            
            <input type="text" id="commentContent" name="content" class="form-input flex-grow" placeholder="댓글을 입력해주세요." required>
            <button type="submit" class="btn-karrot px-5 py-2 rounded-lg font-semibold">등록</button>
        </form>
    </footer>

    <!-- 외부 JavaScript 파일 로드 -->
    <script>
        // view.js 파일에서 사용할 전역 변수(contextPath)를 설정합니다.
        window.contextPath = '${pageContext.request.contextPath}';
    </script>
    <script src="<c:url value='/resources/js/group/board/view.js'/>"></script>

</body>
</html>