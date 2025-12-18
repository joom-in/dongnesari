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
<c:set var="detail" value="${requestScope['report_detail']}" />

	<h2>신고 상세보기</h2>
	
	<p>신고 대상 : 
	<c:choose>
		<c:when test="${detail.targetType == 'member'}">
			<a href="${pageContext.request.contextPath}/member/profile?login_id=${detail.memberData.loginId}">(회원)${detail.memberData.nickname}</a>
		</c:when>
		<c:when test="${detail.targetType == 'post'}">
			<a href="${pageContext.request.contextPath}/board/detail?post_id=${detail.postData.postId}">(글)${detail.postData.postTitle}</a>
		</c:when>
		<c:when test="${detail.targetType == 'reply'}">
			<a href="${pageContext.request.contextPath}/board/detail?post_id=${detail.replyData.postId}">(댓글)${detail.replyData.replyContent}</a>
		</c:when>		
		<c:otherwise>(대상을 불러오는 데 실패했습니다.)</c:otherwise>
	</c:choose>
	</p>
	
	<p>첨부 사진 :</p>
	<!-- 첨부 이미지 -->
	<c:if test="${not empty detail.imgDirs}">
	<div class="post_imgs">
		<c:forEach var="pic" items="${detail.imgDirs}">
		    <img src="${pic}" alt="업로드된 이미지" />
		</c:forEach>
	</div>
	</c:if>
	
	<p>신고 사유 : ${detail.reason}</p>
	
	<p>처리 상태 : ${detail.progress}</p>
	
	<button type="button" data-id="${detail.queryId}" value="${detail.queryId}" id="report-delete-btn">신고 삭제</button>

</body>

<script>

const contextPath = document.body.dataset.context;
console.log('contextPath:', contextPath);

$('#report-delete-btn').click(function () {
	const targetQueryId = $(this).data('id');
	console.log('삭제할 queryId:', targetQueryId);

	if (!confirm('신고를 철회할까요? 이후 되돌릴 수 없습니다.')) return;

	$.ajax({
		url: contextPath + '/query/report/delete',
		method: 'POST',
		contentType: 'application/json', // ✅ JSON 타입으로 설정
		data: String(targetQueryId),
		success: function (res) {
			if (res.status === 'ok') {
				alert(res.message || '성공적으로 삭제했습니다.');
				location.href = contextPath + '/query/myreport';
			} else if (res.status === 'no') {
				alert(res.message || '삭제에 실패했습니다.');
			}
		},
		error: function () {
			alert('서버와의 통신 중 오류가 발생했습니다.');
		}
	});
});

</script>


</html>