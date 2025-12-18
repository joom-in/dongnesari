$(function() {
  // 자유가입 (즉시 가입)
  $('#btnJoin').click(function() {
    const gid = $(this).data('groupid');
    $.post(`${contextPath}/group/join`, { groupId: gid, memberId: currentUserId })
      .done(res => {
        alert('가입 완료!');
        location.reload();
      })
      .fail(() => alert('오류 발생'));
  });

  // 승인제 가입 요청
  $('#btnRequestJoin').click(function() {
    const gid = $(this).data('groupid');
    $.post(`${contextPath}/group/join`, { groupId: gid, memberId: currentUserId })
      .done(res => {
        alert('가입 요청이 전송되었습니다.');
      })
      .fail(() => alert('오류 발생'));
  });

  // (관리자용) 승인/거절 버튼이 있을 경우
  $(document).on('click', '.btnApprove, .btnReject', function() {
    const gid = $(this).data('groupid');
    const mid = $(this).data('memberid');
    const approve = $(this).hasClass('btnApprove');
    $.post(`${contextPath}/group/approve`, { groupId: gid, memberId: mid, approve: approve })
      .done(res => {
        alert(approve ? '승인되었습니다.' : '거절되었습니다.');
        location.reload();
      })
      .fail(() => alert('오류 발생'));
  });
});