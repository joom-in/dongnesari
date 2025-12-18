$(document).ready(function() {
    $('#likeBtn').on('click', function() {
        const isLogin = $(this).data('login'); 
        const postId = $('#postId').val();
        const contextPath = $('body').data('context');

        if (!isLogin || isLogin === "false") {
            alert("로그인이 필요합니다.");
            window.location.href = contextPath + "/login.do?returnUrl=" + encodeURIComponent(window.location.href);
            return;
        }

        $.ajax({
            type: "POST",
            url: contextPath + "/board/like",
            data: { postId: postId },
            dataType: "json",
            success: function(response) {
                if (response.error) {
                    alert(response.error);
                    if (response.redirect) {
                        window.location.href = contextPath + response.redirect + "?returnUrl=" + encodeURIComponent(window.location.href);
                    }
                    return;
                }

                const liked = response.liked;
                const likeCount = response.likeCount || response.count;

                $('#likeBtn').html(liked ? '❤️ 좋아요 취소' : '🤍 좋아요');
                $('#likeCount').text(likeCount);
            },
            error: function() {
                alert("좋아요 처리 중 오류가 발생했습니다.");
            }
        });
    });
});