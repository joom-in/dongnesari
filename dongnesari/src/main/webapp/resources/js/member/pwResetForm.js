
$(function() {
	// 스크립트 익스터널 방식으로 분리할 경우 jsp에서 제공하는 request.contextPath()를 못 쓰므로
	// jsp는 바디의 data-context에 미리 저장해두고, 스크립트는 그 속성을 뽑아서 씀.
	// **** 이 부분을 수정합니다! ****
	// const contextPath = $('body').data('context'); // <-- 이 줄을 삭제하거나 주석 처리
	// contextPath는 이미 JSP에서 전역 상수로 선언되어 있으므로, 직접 사용합니다.
	// (pwResetForm.jsp의 <head> 태그에 <script> 태그로 const contextPath = '<%= request.getContextPath() %>'; 가 선언되어 있어야 합니다.)
	
	let isPwOK = false;
	let isPwChecked = false;
	
	const validatePW = (password) => { // 추출한 비밀번호를 이 함수에 넣으면
		if(!password) {
			$('#user-pw').removeClass('is-invalid');
			$('#user-pw').removeClass('is-valid');
			$('#pw-msg').html('');
			return;
		}
		
		const msgs = [];

		if (password.length < 8) msgs.push("8자 이상이어야 합니다.");
		if (password.length > 20) msgs.push("20자 이하여야 합니다.");
		if (!/[A-Za-z]/.test(password)) msgs.push("영문자를 최소 1자 포함해야 합니다.");
		if (!/\d/.test(password)) msgs.push("숫자를 최소 1자 포함해야 합니다.");
		if (/[^A-Za-z\d]/.test(password)) msgs.push("영문자와 숫자 이외의 문자는 사용할 수 없습니다.");
		
		if(msgs.length == 0) { // 아무 오류메시지도 안 담겼으면 쓸 수 있는 비밀번호임
			$('#pw-msg').css("color", "green");
			$('#pw-msg').html("사용 가능한 비밀번호입니다.");
			$('#user-pw').removeClass('is-invalid');
			$('#user-pw').addClass('is-valid');
			isPwOK = true;	
		} else { // 하나라도 담겼으면 오류메시지 표시해주기
			const msg = msgs.map(msg => msg + '<br>').join('');
			$('#pw-msg').css("color", "red");
			$('#pw-msg').html(msg);
			$('#user-pw').removeClass('is-valid');
			$('#user-pw').addClass('is-invalid');	
		}
	}
	
	const validatePW2 = (password2) => {
		isPwChecked = false;
		if(!password2) {
			$('#user-pw2').removeClass('is-invalid');
			$('#user-pw2').removeClass('is-valid');
			$('#pw2-msg').html('');
			return;
		}
		
		if(password2 !== $('#user-pw').val()) {
			$('#pw2-msg').css("color", "red");
			$('#pw2-msg').html('비밀번호가 일치하지 않습니다.');
			$('#user-pw2').removeClass('is-valid');
			$('#user-pw2').addClass('is-invalid');
			
		} else {
			$('#pw2-msg').css('color', 'green');
			$('#pw2-msg').html('입력하신 비밀번호와 일치합니다.');
			$('#user-pw2').removeClass('is-invalid');
			$('#user-pw2').addClass('is-valid');
			isPwChecked = true;
		}
	}
	
	// 비밀번호 재설정 요청 함수
	const pwReset = () => {
		if(isPwOK === false || isPwChecked == false) {
			alert('사용 가능한 비밀번호가 아니에요. 다시 설정해 주세요.');
			return;
		}
		$.ajax({
			url: contextPath + '/member/updatepw.do', // contextPath는 이제 전역 변수
			method: 'POST',
			contentType: 'application/json',
			data: JSON.stringify($('#pw-reset-form').serializeJSON()), 
			dataType: 'json',
			success: function(response) {
				if (response.status === 'ok') {
					alert('바뀐 비밀번호로 로그인해 주세요.');
					window.location.href = contextPath + '/member/login';
				} else {
					alert(response.errormsg);
				}
			},
			error: function(error) {
				console.error('AJAX 에러(아마도 응답없음)', error);
			}
		});
	};

	let timer; // 타이머 ID를 저장할 변수 선언 (디바운싱용). 
	$("#user-pw").on("input", function() {
		isPwOK = false; isPwChecked = false; // 비번검증여부, 2중확인여부 초기화
		clearTimeout(timer);
		timer = setTimeout(() => {
			validatePW($('#user-pw').val()); // 비번검증후 출력하고
			validatePW2($('#user-pw2').val());
		}, 750);
	});
	
	$("#user-pw2").on("input", function() {
		isPwChecked = false;
		clearTimeout(timer);
		timer = setTimeout(() => {
			if(isPwOK) validatePW2($('#user-pw2').val());
			// 비번검증됐을때만 비번2중체크 하기
		}, 750);
	});
	
	$('#pw-reset-btn').on('click', function() {
		pwReset();
	})
});