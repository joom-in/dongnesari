<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>전체 멤버</title>
    <script src="https://unpkg.com/@phosphor-icons/web"></script>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/group/members.css">
</head>
<body class="bg-gray-50">

    <div class="max-w-xl mx-auto bg-white min-h-screen">
        <header class="p-4 border-b sticky top-0 bg-white z-10 flex items-center">
             <a href="<c:url value='/group/info?groupId=${groupId}'/>" class="text-gray-600">
                <i class="ph-arrow-left text-2xl"></i>
            </a>
            <h1 class="text-xl font-bold text-gray-800 text-center flex-grow">전체 멤버 (${pagedResult.totalRecords}명)</h1>
            <div class="w-8"></div> </header>

        <main class="p-4">
            <c:if test="${empty pagedResult.memberList}">
                <div class="text-center py-20 text-gray-500">
                    <i class="ph-users text-5xl"></i>
                    <p class="mt-4">등록된 멤버가 없습니다.</p>
                </div>
            </c:if>
            <c:if test="${not empty pagedResult.memberList}">
                <ul class="space-y-3">
                    <c:forEach var="m" items="${pagedResult.memberList}">
                        <li>
                            <div class="member-card">
                                <img src="${pageContext.request.contextPath}/resources/images/profile/default.png" alt="프로필 사진" class="profile-image">
                                <div class="member-info">
                                    <span class="member-nickname">${m.nickname}</span>
                                    <c:if test="${m.role eq 'LEADER'}">
                                        <span class="member-role">리더</span>
                                    </c:if>
                                </div>
                                <%-- 멤버 관리 버튼 (리더에게만 보이게 등) --%>
                                <%-- 
                                <c:if test="${sessionScope.login_data.memId eq pagedResult.leaderId and m.role ne 'LEADER'}">
                                    <button class="kick-btn">내보내기</button>
                                </c:if>
                                --%>
                            </div>
                        </li>
                    </c:forEach>
                </ul>
            </c:if>
        </main>

        <nav class="pagination">
            <%-- 이전 페이지 버튼 --%>
            <a href="<c:url value='/group/members?groupId=${groupId}&page=${pagedResult.currentPage - 1}'/>" 
               class="pagination-link ${pagedResult.currentPage <= 1 ? 'disabled' : ''}">
                <i class="ph-caret-left"></i>
            </a>

            <%-- 페이지 번호 목록 --%>
            <c:forEach begin="1" end="${pagedResult.totalPages}" var="pageNum">
                <a href="<c:url value='/group/members?groupId=${groupId}&page=${pageNum}'/>" 
                   class="pagination-link ${pagedResult.currentPage eq pageNum ? 'active' : ''}">
                    ${pageNum}
                </a>
            </c:forEach>
            
            <%-- 다음 페이지 버튼 --%>
            <a href="<c:url value='/group/members?groupId=${groupId}&page=${pagedResult.currentPage + 1}'/>" 
               class="pagination-link ${pagedResult.currentPage >= pagedResult.totalPages ? 'disabled' : ''}">
                <i class="ph-caret-right"></i>
            </a>
        </nav>
    </div>
    
    <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.1/jquery.min.js"></script>
    <script src="${pageContext.request.contextPath}/resources/js/group/members.js"></script>
</body>
</html>