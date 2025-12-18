$(document).ready(function() {	
	const contextPath = document.body.dataset.contextPath;
	const boardName = document.body.dataset.boardName;
	
	// 토스트 알림 함수 (맨 위에 정의)
	    function showToast(message, type = 'info') {
	        // 기존 토스트가 있으면 제거
	        $('.toast').remove();
	        
	        // 새 토스트 생성
	        const toast = $(`
	            <div class="toast ${type}">
	                ${message}
	            </div>
	        `);
	        
	        // body에 추가
	        $('body').append(toast);
	        
	        // 애니메이션으로 표시
	        setTimeout(() => {
	            toast.addClass('show');
	        }, 100);
	        
	        // 3초 후 자동 제거
	        setTimeout(() => {
	            toast.removeClass('show');
	            setTimeout(() => {
	                toast.remove();
	            }, 300);
	        }, 3000);
	    }
	
	
	// 작성자에게만 보이는 삭제 버튼을 눌렀을 때
    $('#post-delete-btn').on('click', function () {
        if (!confirm('정말 삭제할까요?')) return;

        $.ajax({
            url: contextPath + '/board/delete',
            method: 'POST',
            contentType: 'text/plain',
            data: $('#postId').val(),
            success: function (res) {
                if (res.status === 'ok') {
                	location.href = contextPath + '/board/list?board_name=' + boardName ; 
                } else if (res.status === 'no') {
                    alert(res.message || '삭제에 실패했습니다.');
                }
            },
            error: function () {
                alert('서버와의 통신 중 오류가 발생했습니다.');
            }
        });
    });
	
	// 좋아요 버튼을 눌렀을 때
    $('#like-btn').click(function() {
        $.ajax({
            url: contextPath + '/board/like.do',
            method: 'POST',
            contentType: 'text/plain',
            data: $('#postId').val(),
            success: function(response) {
                if (response.status === 'ok') {
                    $('#like-btn').html(response.code === 'on-like' ? '❤️ 좋아요' : '🤍 좋아요');
                    const $likeCount = $('#likeCount');
                    let count = parseInt($likeCount.text().trim()) || 0;
                    count += (response.code === 'on-like') ? 1 : -1;
                    $likeCount.text(Math.max(0, count));
                } else {
                    alert(response.message);
                }
            },
            error: function(error) {
				console.error('AJAX 에러', error);
				alert('서버 연결에 문제가 생겼어요. 잠시 후 다시 시도해 보세요.');
			}
        });
    });
	
	// 댓글작성 버튼을 눌렀을 때
	$('#reply-btn').click(function() {
		$.ajax({
			url: contextPath + '/reply/insert',
			method: 'POST',
			contentType: 'application/java',
			data: JSON.stringify({
				postId: $('#postId').val(),
				replyContent: $('#replyContent').val()
			}),
			success: function(response) {
				if (response.status === 'ok') {
					alert(response.message);
					location.reload();
					// 리팩토링 : 댓글섹션 재구성. 아마 내가 단 댓글만 하나 추가해주면 될듯.
				} else {
					alert(response.message);
				}
			},
			error: function(error) {
				console.error('AJAX 에러', error);
				alert('서버 연결에 문제가 생겼어요. 잠시 후 다시 시도해 보세요.');
			}
		});
	});

    // 댓글삭제 버튼을 눌렀을 때
	$('.reply-del-btn').click(function() {
		const targetReplyId = this.dataset.replyId;
        if (!confirm('댓글을 삭제할까요?')) return;

		$.ajax({
			url: contextPath + '/reply/delete',
			method: 'POST',
			contentType: 'text/plain',
			data: targetReplyId,
			success: function(response) {
				if (response.status === 'ok') {
					alert(response.message);
					location.reload();
					// 리팩토링 : 댓글섹션 재구성. 아마 내가 삭제한 댓글만 지워버리면 될듯.
				} else {
					alert(response.message);
				}
			},
			error: function(error) {
				console.error('AJAX 에러', error);
				alert('서버 연결에 문제가 생겼어요. 잠시 후 다시 시도해 보세요.');
			}
		});
	});
	
	// 스크랩 버튼 토글 기능
	$('#scrap-btn').click(function () {
	    console.log('스크랩 버튼 클릭됨!'); // 이것부터 확인
	    
	    const postId = $('#postId').val();
	    const $scrapIcon = $('#scrap-icon');
	    const currentScrapped = $(this).attr('data-scrapped') === 'true';
	    
	    console.log('postId:', postId);
	    console.log('currentScrapped:', currentScrapped);

	    $.ajax({
	        url: contextPath + '/scrap/toggle',
	        method: 'POST',
	        contentType: 'application/json',
	        data: JSON.stringify({ postId: postId }),
	        success: function (res) {
	            console.log('AJAX 성공:', res);			
	            if (res.status === 'ok') {
	                if (!currentScrapped) {
	                    $scrapIcon.attr('src', contextPath + '/resources/images/default/bookmark-yellow.png');
	                    $('#scrap-btn').attr('data-scrapped', 'true');
	                    showToast('스크랩되었습니다', 'success');
	                } else {
	                    $scrapIcon.attr('src', contextPath + '/resources/images/default/bookmark-empty.png');
	                    $('#scrap-btn').attr('data-scrapped', 'false');
	                    showToast('스크랩이 취소되었습니다', 'info');
	                }
	            } else {
	                showToast(res.message || '처리에 실패했습니다', 'warning');
	            }
	        },
	        error: function (xhr, status, error) {
	            console.error('AJAX 에러:', xhr, status, error);
	            showToast('❌ 서버 연결에 문제가 발생했습니다', 'warning');
	        }
	    });
	});

	
});