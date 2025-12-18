/**
 * 
 */

// 스크랩 버튼 토글 기능
$('#scrap-btn').click(function () {
    const postId = $('#postId').val();
    const contextPath = document.body.dataset.contextPath;

    $.ajax({
        url: contextPath + '/scrap/toggle.do',
        method: 'POST',
        contentType: 'application/json',
        data: JSON.stringify({ postId: postId }),
        success: function (res) {
            if (res.status === 'scrapped') {
                $('#scrap-btn').html('📌 스크랩됨');
                alert('스크랩 완료!');
            } else if (res.status === 'unscrapped') {
                $('#scrap-btn').html('📎 스크랩');
                alert('스크랩 취소됨!');
            } else {
                alert(res.message || '처리 실패');
            }
        },
        error: function (err) {
            console.error('스크랩 요청 실패', err);
            alert('스크랩 처리 중 오류가 발생했어요.');
        }
    });
});
