<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%
    String groupId = request.getParameter("groupId");
%>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>모임 일정</title>
     <link rel="stylesheet" href="${ctx}/resources/css/header.css">
    <link rel="stylesheet" href="${ctx}/resources/css/footer.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/group-schedule.css">
</head>
<body>
    <div class="schedule-list-container">
        <h2>모임 일정</h2>
        <div class="actions">
            <a href="${pageContext.request.contextPath}/group/schedules/create?groupId=${groupId}" class="btn">일정 등록</a>
            <a href="${pageContext.request.contextPath}/group/info?groupId=${groupId}" class="btn">모임 홈</a>
        </div>

        <c:choose>
            <c:when test="${not empty scheduleList}">
                <table class="schedule-table">
                    <thead>
                        <tr>
                            <th>제목</th>
                            <th>기간</th>
                            <th>장소</th>
                            <th>정원</th>
                            <th>등록일</th>
                        </tr>
                    </thead>
                    <tbody>
                    <c:forEach var="sch" items="${scheduleList}">
                        <tr>
                            <td>${sch.title}</td>
                            <td>
                                <fmt:formatDate value="${sch.startTime}" pattern="yyyy-MM-dd HH:mm"/>
                                ~
                                <fmt:formatDate value="${sch.endTime}" pattern="yyyy-MM-dd HH:mm"/>
                            </td>
                            <td>${sch.location}</td>
                            <td>${sch.capacity}</td>
                            <td>
                                <fmt:formatDate value="${sch.createdAt}" pattern="yyyy-MM-dd"/>
                            </td>
                        </tr>
                    </c:forEach>
                    </tbody>
                </table>
            </c:when>
            <c:otherwise>
                <div class="empty-msg">등록된 일정이 없습니다.</div>
            </c:otherwise>
        </c:choose>
    </div>
    <jsp:include page="/WEB-INF/views/common/footer.jsp" />
<script src="${ctx}/resources/js/group/group-schedule-list.js" defer></script>
</body>
</html>