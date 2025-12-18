/*
<!-- 글 신고 -->
<div class="post-report">
  <button type="button" class="report-btn" data-type="post" data-info="${post_detail.postId}">글 신고</button>
</div>

<!-- 댓글 신고 -->
<div class="reply-report">
  <button type="button" class="report-btn" data-type="reply" data-info="${reply.replyId}">댓글 신고</button>
</div>

<!-- (선택) 회원 신고 -->
<div class="member-report">
  <button type="button" class="report-btn" data-type="member" data-info="${member.nickname}">회원 신고</button>
</div>
*/

// 바디에 컨텍스트패스 data 등록해놔야함
const contextPath = document.body.dataset.contextPath;

$('.report-btn').on('click', function() {
	const type = $(this).data('type');
	const info = $(this).data('info');

	// 동적으로 폼 생성
	const form = $('<form>', {
		method: 'GET',
		action: contextPath + '/query/report/form'
	});

	// 히든 인풋 추가
	form.append($('<input>', { type: 'hidden', name: 'type', value: type }));
	form.append($('<input>', { type: 'hidden', name: 'info', value: info }));

	// 폼을 body에 붙이고 submit
	$(document.body).append(form);
	form.submit();
});