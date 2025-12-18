<%@ page contentType="text/html; charset=UTF-8" language="java"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>내 신고 내역</title>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script src="https://cdn.jsdelivr.net/npm/jquery-serializejson@3.2.1/jquery.serializejson.min.js"></script>

</head>

<body data-context="<%=request.getContextPath()%>">

	<h2>내 신고 내역</h2>
		
	<table>
		<tr>
			<th>신고대상</th>
			<th>신고사유</th>
			<th>상세보기</th>
			<th>신고한날</th>
			<th>처리상태</th>
		</tr>
	
		<c:set var="list" value="${requestScope['my_report_list']}" />
		<c:forEach var="dto" items="${list}">
			<tr>
				<td>
				
				<c:choose>
					<c:when test="${dto.targetType == 'member'}">
						<a href="${pageContext.request.contextPath}/member/profile?login_id=${dto.memberData.loginId}">(회원)${dto.memberData.nickname}</a>
					</c:when>
					<c:when test="${dto.targetType == 'post'}">
						<a href="${pageContext.request.contextPath}/board/detail?post_id=${dto.postData.postId}">(글)${dto.postData.postTitle}</a>
					</c:when>
					<c:when test="${dto.targetType == 'reply'}">
						<a href="${pageContext.request.contextPath}/board/detail?post_id=${dto.replyData.postId}">(댓글)${dto.replyData.replyContent}</a>
					</c:when>		
					<c:otherwise>(알 수 없음)</c:otherwise>
				</c:choose>
					
				
				</td>
				<td>${dto.reason}</td>
				<td>
					<a href="${pageContext.request.contextPath}/query/report/detail?query_id=${dto.queryId}">상세보기</a>
				</td>
				<td>${dto.formatedCreateAt}</td>
				<td>${dto.progress}</td>
			</tr>
		</c:forEach>
	</table>


</body>

<script>

</script>

</html>