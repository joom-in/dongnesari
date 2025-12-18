<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>동네살이 소모임</title>
    <!-- Tailwind CSS CDN -->
    <script src="https://cdn.tailwindcss.com"></script>
    <style>
        /* 기본 폰트 설정 (Tailwind 기본 폰트 사용 또는 Inter 폰트 적용) */
        body {
            font-family: 'Inter', sans-serif; /* Inter 폰트 사용 가정, 필요시 CDN 추가 */
        }
        /* 당근마켓 색상 팔레트 */
        .bg-carrot-orange { background-color: #FF6F0F; }
        .hover\\:bg-carrot-dark-orange:hover { background-color: #E64E00; }
        .text-carrot-orange { color: #FF6F0F; }
        .border-carrot-orange { border-color: #FF6F0F; }
        .focus\\:border-carrot-orange:focus { border-color: #FF6F0F; }
        .shadow-carrot { box-shadow: 0 4px 15px rgba(255, 111, 15, 0.3); }

        /* 커스텀 스크롤바 (선택 사항) */
        ::-webkit-scrollbar {
            width: 8px;
        }
        ::-webkit-scrollbar-track {
            background: #f1f1f1;
            border-radius: 10px;
        }
        ::-webkit-scrollbar-thumb {
            background: #ccc;
            border-radius: 10px;
        }
        ::-webkit-scrollbar-thumb:hover {
            background: #999;
        }
    </style>
</head>
<body class="bg-gray-100 min-h-screen flex flex-col pt-16">
    <%-- 헤더 포함 (기존 헤더 JSP가 있다면 여기에 포함) --%>
    <%-- <jsp:include page="/WEB-INF/views/common/header.jsp" /> --%>
    
    <div class="container mx-auto px-4 py-8 flex-grow">
        <!-- 소모임 메인 헤더 섹션 -->
        <div class="bg-white rounded-xl shadow-lg p-8 mb-8 text-center">
            <h1 class="text-4xl font-extrabold text-gray-800 mb-4">동네살이 소모임</h1>
            <p class="text-lg text-gray-600 mb-6">우리 동네 이웃들과 함께하는 다양한 소모임을 찾아보세요!</p>
            
            <!-- 검색 바 및 소모임 생성 버튼 -->
            <div class="flex flex-col sm:flex-row items-center justify-center gap-4">
                <div class="relative w-full max-w-md">
                    <input type="text" placeholder="관심있는 소모임을 검색해보세요!"
                           class="w-full pl-10 pr-4 py-3 border border-gray-300 rounded-full focus:outline-none focus:ring-2 focus:ring-orange-400 focus:border-transparent text-gray-700 shadow-sm">
                    <svg class="absolute left-3 top-1/2 transform -translate-y-1/2 text-gray-400" fill="none" stroke="currentColor" viewBox="0 0 24 24" xmlns="http://www.w3.org/2000/svg" width="20" height="20">
                        <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M21 21l-6-6m2-5a7 7 0 11-14 0 7 7 0 0114 0z"></path>
                    </svg>
                </div>
                <a href="<c:url value='/group/create'/>"
                   class="bg-carrot-orange hover:bg-carrot-dark-orange text-white font-bold py-3 px-8 rounded-full transition duration-300 ease-in-out shadow-md hover:shadow-lg">
                    + 새 소모임 만들기
                </a>
            </div>
        </div>

        <!-- 소모임 목록 섹션 -->
        <div class="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
            <%-- 소모임 카드 (예시 데이터) --%>
            <c:forEach begin="1" end="6" var="i">
                <a href="<c:url value='/group/info?groupId=${i}'/>" class="block">
                    <div class="bg-white rounded-xl shadow-md overflow-hidden transform transition duration-300 ease-in-out hover:scale-105 hover:shadow-xl">
                        <img class="w-full h-48 object-cover" src="https://placehold.co/600x400/FFDAB9/FF6F0F?text=Group+${i}" alt="소모임 이미지">
                        <div class="p-6">
                            <h3 class="text-xl font-semibold text-gray-800 mb-2">우리 동네 독서 모임 ${i}</h3>
                            <p class="text-gray-600 text-sm mb-4 line-clamp-2">매주 주말, 동네 카페에서 함께 책을 읽고 토론하는 모임입니다. 다양한 장르의 책을 환영합니다!</p>
                            <div class="flex items-center text-gray-500 text-xs">
                                <svg class="w-4 h-4 mr-1" fill="none" stroke="currentColor" viewBox="0 0 24 24" xmlns="http://www.w3.org/2000/svg"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M17 20h5v-2a3 3 0 00-5.356-1.857M17 20H7m10 0v-2c0-.653-.134-1.272-.375-1.838M7 20H2v-2a3 3 0 015.356-1.857M7 20v-2c0-.653.134-1.272.375-1.838m0 0A9.953 9.953 0 0112 5c.801 0 1.58.128 2.325.375m-2.325.375c-.653 0-1.272.134-1.838.375m1.838-.375A9.953 9.953 0 0012 5c-.801 0-1.58.128-2.325.375m2.325.375c.653 0 1.272.134 1.838.375M12 14a4 4 0 100-8 4 4 0 000 8z"></path></svg>
                                <span>5명 참여 중</span>
                                <span class="mx-2">•</span>
                                <span>독서</span>
                            </div>
                        </div>
                    </div>
                </a>
            </c:forEach>
            
            <%-- 소모임이 없을 경우 메시지 --%>
            <c:if test="${empty groups}">
                <div class="col-span-full bg-white rounded-xl shadow-md p-8 text-center text-gray-600">
                    <p class="text-lg mb-4">아직 개설된 소모임이 없습니다. 첫 번째 소모임을 만들어 보세요!</p>
                    <a href="<c:url value='/group/create'/>"
                       class="bg-gray-200 hover:bg-gray-300 text-gray-700 font-bold py-2 px-6 rounded-full transition duration-300 ease-in-out">
                        소모임 만들기
                    </a>
                </div>
            </c:if>
        </div>
    </div>

    <%-- 풋터 포함 (선택 사항) --%>
    <%-- <jsp:include page="/WEB-INF/views/common/footer.jsp" /> --%>
</body>
</html>