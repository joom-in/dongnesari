<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c"   uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>소모임 게시판</title>
    <!-- Tailwind CSS CDN -->
    <script src="https://cdn.tailwindcss.com"></script>
    <!-- Google Fonts: Inter -->
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700&display=swap" rel="stylesheet">
    <!-- Icon Library: Phosphor Icons -->
    <script src="https://unpkg.com/@phosphor-icons/web"></script>
    <!-- 커스텀 CSS -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/group/group_board_list.css">
    <style>
        /* **** 이 <style> 태그 안의 모든 내용은 이제 비어있어야 합니다. **** */
        /* **** 모든 커스텀 CSS 규칙은 group_board_list.css 파일에 있습니다. **** */
    </style>
</head>
<body class="flex flex-col min-h-screen"> <%-- body에 flex-col을 주고 min-h-screen을 적용하여 푸터를 하단에 고정 --%>

    <%-- 헤더 포함 (기존 헤더 JSP가 있다면 여기에 포함) --%>
    <%-- 헤더가 고정(fixed)되어 있다면 body의 padding-top은 헤더 JSP에서 처리해야 합니다. --%>
    <jsp:include page="/WEB-INF/views/common/header.jsp" /> <%-- 헤더를 포함합니다. --%>
    
    <div class="pt-16 flex-grow"> <%-- 헤더 높이만큼 상단 패딩을 주고, 콘텐츠 영역이 유연하게 늘어나도록 --%>
        <div class="container mx-auto px-4 py-8 max-w-3xl"> <%-- 컨테이너 너비 조정 (md:max-w-2xl, lg:max-w-3xl) --%>
            <div class="bg-white main-content-wrapper"> <%-- 메인 콘텐츠 영역을 감싸는 div --%>
                <header class="p-4 border-b sticky top-0 bg-white z-10">
                    <h1 class="text-xl font-bold text-gray-800 text-center">소모임 게시판</h1>
                </header>

                <main>
                    <c:if test="${empty posts}">
                        <div class="no-posts-message">
                            <i class="ph-file-text text-5xl"></i>
                            <p class="mt-2">아직 작성된 게시글이 없어요.</p>
                            <p>가장 먼저 글을 남겨보세요!</p>
                        </div>
                    </c:if>

                    <c:if test="${not empty posts}">
                        <ul class="divide-y divide-gray-100">
                            <c:forEach var="post" items="${posts}">
                                <li>
                                    <a href="<c:url value='/group/board/view?groupId=${groupId}&postId=${post.postId}'/>" class="block p-4 hover:bg-gray-50 transition">
                                        <div class="flex justify-between items-center">
                                            <h2 class="font-semibold text-lg text-gray-800 truncate">${post.title}</h2>
                                            <%-- 댓글 수가 0보다 클 때만 아이콘과 함께 표시 --%>
                                            <c:if test="${post.commentCount > 0}">
                                                <div class="flex items-center text-carrot-orange font-semibold text-sm flex-shrink-0 ml-2">
                                                    <i class="ph-chat-circle-dots text-lg mr-1"></i>
                                                    <span>${post.commentCount}</span>
                                                </div>
                                            </c:if>
                                        </div>
                                        <div class="flex items-center text-sm text-gray-500 mt-2">
                                            <span>${post.author}</span>
                                            <span class="mx-2">·</span>
                                            <span><fmt:formatDate value="${post.createdAt}" pattern="MM월 dd일"/></span>
                                        </div>
                                    </a>
                                </li>
                            </c:forEach>
                        </ul>
                    </c:if>
                </main>
            </div> <%-- .main-content-wrapper 끝 --%>
        </div>
    </div>

    <%-- 글쓰기 버튼 (화면 우측 하단에 고정) --%>
    <div class="fixed bottom-4 right-4 z-20">
         <a href="<c:url value='/group/board/write?groupId=${groupId}'/>" class="btn-karrot rounded-full w-14 h-14 flex items-center justify-center shadow-lg">
            <i class="ph-pencil text-3xl"></i>
        </a>
    </div>

</body>
</html>
