<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %> <%-- 날짜 포맷팅을 위한 fmt 태그 라이브러리 추가 --%>
<c:set var="ctx" value="${pageContext.request.contextPath}" />

<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>모임 앨범</title>
    <link rel="stylesheet" href="${ctx}/resources/css/header.css" />
    <link rel="stylesheet" href="${ctx}/resources/css/footer.css" />
    <link rel="stylesheet" href="${ctx}/resources/css/group-album.css" />
</head>
<body>
    <jsp:include page="/WEB-INF/views/common/header.jsp" />

    <div class="album-container">
        <div class="album-header">
            <h2>모임 앨범</h2>
            <div class="actions">
                <%-- 컨트롤러에서 받은 ${groupId}를 사용 --%>
                <a href="${ctx}/group/album/upload?groupId=${groupId}" class="btn">사진 업로드</a>
                <a href="${ctx}/group/info?groupId=${groupId}" class="btn">모임 홈</a>
            </div>
        </div>

        <c:choose>
            <c:when test="${not empty albumList}">
                <div class="album-grid">
                    <c:forEach var="photo" items="${albumList}">
                        <div class="album-photo-item">
                            <%-- ★★★ 이미지 표시 방식을 다른 페이지와 통일 ★★★ --%>
                            <img src="${ctx}/image/view?picOrder=${photo.picOrder}" alt="앨범사진" class="album-photo-thumb" />
                            
                            <div class="album-photo-info">
                                <span class="uploader">@${photo.uploaderId}</span>
                                <span class="date"><fmt:formatDate value="${photo.uploadedAt}" pattern="yyyy.MM.dd"/></span>
                            </div>
                        </div>
                    </c:forEach>
                </div>
            </c:when>
            <c:otherwise>
                <div class="empty-msg">등록된 사진이 없습니다. 첫 사진을 올려보세요!</div>
            </c:otherwise>
        </c:choose>
    </div>
    
    <jsp:include page="/WEB-INF/views/common/footer.jsp" />


    <script src="${ctx}/resources/js/group/group-album.js" defer></script>
</body>
</html>