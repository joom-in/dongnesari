$(function() {

    const contextPath = this.body.dataset.context;

    const sendmail = () => {
        $('#email-spin').removeClass('visually-hidden');

        $.ajax({ // jQuery로 ajax 요청하기
            url: contextPath + '/member/pwresettask1.do', // 요청할 url 설정
            method: 'POST',
			contentType: 'application/json',
			data: JSON.stringify($('#pw-reset-form').serializeJSON()),
			dataType: 'json',
			success: function(response) {
				if (response.status === 'ok') {
					$('#veri-code-container').removeClass('collapse');
					$('#veri-code-container').addClass('collapse.show');
					
					$('#verify-btn').prop('disabled', false);
					if (mailTimer) clearInterval(mailTimer);
					$('#code-btn').prop('disabled', false);
					startTimer(300, $('#timer-box'), $('#code-btn'));
				} else {
					alert('메일을 보내지 못했어요. 메일을 다시 확인해주세요.');
				}
			},
			error: function(error) {
				console.error('AJAX 에러', error);
				alert('서버 연결에 문제가 생겼어요. 잠시 후 다시 시도해 보세요.');
			},
			complete: function() {
				$('#email-spin').addClass('visually-hidden');
			}
		});
	}

    const sendVerifyCode = () => {
		$.ajax({
			url: contextPath + '/member/pwresettask2.do',
			method: 'POST',
			data: JSON.stringify($('#pw-reset-form').serializeJSON()),
			dataType: 'json',
			success: function(response) {
				if (response.status === 'ok') {
					window.location.href = contextPath + '/member/pwresetform';
				} else {
					if (response.status === 'not-found') {
						alert("인증번호가 일치하지 않아요. 다시 인증해 주세요.");
					} else if(response.status === 'no-auth-token') {
						alert("세션이 만료되었어요. 처음부터 다시 진행해 주세요.");
					} else {
						alert("인증번호를 전송하셨나요? 다시 메일을 보내야 해요.");
					}
				}
			},
			error: function(error) {
				console.error('AJAX 에러', error);
				alert('서버와의 연결이 원활하지 않습니다. 잠시 후 다시 시도해 보세요.');
			}
		});
	}


    let mailTimer;

	const startTimer = (duration, display, button) => {
		let remaining = duration;

		// 처음 표시
		const formatTime = (seconds) => {
			const min = String(Math.floor(seconds / 60)).padStart(2, '0');
			const sec = String(seconds % 60).padStart(2, '0');
			return `${min}:${sec}`;
		};

		display.text(formatTime(remaining));

		mailTimer = setInterval(() => {
			remaining--;
			display.text(formatTime(remaining));

			if (remaining <= 0) {
				clearInterval(mailTimer);
				button.prop('disabled', true);
				display.text("시간초과");
			}
		}, 1000);
	};

    $('#email-btn').on('click', sendmail);

    $('#code-btn').on('click', sendVerifyCode);
})