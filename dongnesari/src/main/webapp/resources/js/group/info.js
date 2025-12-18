// resources/js/group/info.js

$(document).ready(function() {
    // 가입 요청 폼 제출 (AJAX 처리)
    // 'click' 이벤트 대신 form의 'submit' 이벤트를 잡는 것이 더 안정적입니다.
    $('.join-group-form').on('submit', function(e) {
        e.preventDefault(); // 기본 폼 제출(페이지 이동)을 막음
        const $form = $(this);
        
        $.ajax({
            url: $form.attr('action'),
            type: $form.attr('method'),
            data: $form.serialize(),
            success: function(response) {
                alert('가입 요청이 성공적으로 전송되었습니다.');
                // UI 업데이트: 버튼을 '요청 완료' 메시지로 변경
                $('.group-footer-bar').html('<div class="group-status-message">가입 요청이 전송되었습니다.</div>');
            },
            error: function(xhr, status, error) {
                alert('가입 요청 중 오류가 발생했습니다.');
                console.error('Join request error:', status, error);
            }
        });
    });

    // 가입 요청 승인/거절 폼 제출
    $('.pending-action-btn').on('click', function(e) {
        e.preventDefault();
        const $form = $(this).closest('form');
        const isApproved = $(this).hasClass('btn-approve');
        const actionText = isApproved ? '승인' : '거절';

        if (confirm(`정말 가입 요청을 ${actionText}하시겠습니까?`)) {
            $.ajax({
                url: $form.attr('action'),
                type: $form.attr('method'),
                data: $form.serialize(),
                success: function(response) {
                    alert(`요청이 성공적으로 ${actionText}되었습니다.`);
                    // 페이지 새로고침하여 변경사항 반영
                    location.reload(); 
                },
                error: function(xhr, status, error) {
                    alert(`요청 ${actionText} 중 오류가 발생했습니다.`);
                    console.error('Approval/Rejection error:', status, error);
                }
            });
        }
    });

    // 소모임 삭제 확인
    $('form[action$="/group/delete"]').on('submit', function(e) {
        if (!confirm('정말 소모임을 삭제하시겠습니까? 이 작업은 되돌릴 수 없습니다.')) {
            e.preventDefault(); // 삭제 취소 시 폼 제출 방지
        }
    });
});