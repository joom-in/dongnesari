$(function() {
	// 스크립트 익스터널 방식으로 분리할 경우 jsp에서 제공하는 request.contextPath()를 못 쓰므로
	// jsp는 바디의 data-context에 미리 저장해두고, 스크립트는 그 속성을 뽑아서 씀.
	const contextPath = $('body').data('context');
	
	$('#login-btn').on('click', function(e) { // 로그인 버튼에 이벤트리스너 등록
		e.preventDefault(); // 기본 form 전송 막기
		
		console.log('나 실행됨');
		
	    const $errorMsg = $('#error-msg');
	    $errorMsg.css('display', 'none'); // 에러 메시지 숨기기

	    const userId = $('#user-id').val();
	    const userPw = $('#user-pw').val();

	    // 입력값 검사
	    if (!userId && !userPw) {
	        $errorMsg.text('아이디와 비밀번호를 입력해 주세요.').css('display', 'block');
	        return;
	    }
	    if (!userId) {
	        $errorMsg.text('아이디를 입력해 주세요.').css('display', 'block');
	        return;
	    }
	    if (!userPw) {
	        $errorMsg.text('비밀번호를 입력해 주세요.').css('display', 'block');
	        return;
	    }
		
		// 로그인 폼을 찾아서, serializejson 라이브러리를 사용해
		// 각 폼의 name 속성을 가진 모든 input/select/textarea 요소를 읽고
		// name을 key, 값을 value로 json 객체 생성해 줌.
		// 참고1 : checkbox, radio도 적절하게 처리해 주고,
		// 참고2 : name="user[info][email]" 와 같은 중첩 구조도 지원한다고 함.
		const jsonData = $('#login-form').serializeJSON();
		
		$.ajax({ // jQuery로 ajax 요청하기
            url: contextPath + '/member/login', // 요청할 url 설정
            method: 'POST', // 요청 방식 설정
            contentType: 'application/json', // 보내는 데이터 타입 설정
            data: JSON.stringify(jsonData), // 아까 만든 json 객체를 문자열로 변경.
            dataType: 'json', // 내가 받을 데이터는 json 형식이라고 선언.
            // 컨트롤러 쪽에서 response.setContentType("application/json"); 해두면 없어도 됨.
            // 하지만 FM대로 하려면 양쪽에서 선언하는게 맞는듯.
            
            success: function(response) { // 응답을 받으면 success: 뒤쪽을 실행.
                if (response.status === 'ok') { // 여기서부턴 서버측에서 보낸 내용에 따라 원하는 동작 수행
                    window.location.href = response.redirect_url;
                } else if (response.status === 'no') {
                    $errorMsg.text(response.message).css('display', 'block');
                }
            },
            error: function(xhr, status, error) {
                $errorMsg.text('서버와 연결 중 오류가 발생했습니다.').css('display', 'block');
                console.log('xhr : ', xhr);
                console.log('status : ', status);
                console.error(error);
            }
        });
	});
	
	$('#register-btn').on('click', function(e) {
		e.preventDefault();
		window.location.href = contextPath + '/member/register';
	});
	
	$('#idpw-find-btn').on('click', function() {
		window.location.href = contextPath + '/member/lostidpw';
	});
	
	$('#debug-login-btn').on('click', function () {
	    // 디버깅용 계정 정보 입력
	    $('#user-id').val('debugtaeho1');
	    $('#user-pw').val('asdf1234asdf');

	    // 로그인 버튼 클릭 이벤트 강제 실행
	    $('#login-btn').trigger('click');
	});
	
	$('#debug-login-btn2').on('click', function () {
	    // 디버깅용 계정 정보 입력
	    $('#user-id').val('debugjumin1');
	    $('#user-pw').val('asdf1234asdf');

	    // 로그인 버튼 클릭 이벤트 강제 실행
	    $('#login-btn').trigger('click');
	});
	
	$('#debug-login-btn3').on('click', function () {
	    // 디버깅용 계정 정보 입력
	    $('#user-id').val('debugsunghan1');
	    $('#user-pw').val('asdf1234asdf');

	    // 로그인 버튼 클릭 이벤트 강제 실행
	    $('#login-btn').trigger('click');
	});
	
	$('#debug-login-btn4').on('click', function () {
	    // 디버깅용 계정 정보 입력
	    $('#user-id').val('debughj1');
	    $('#user-pw').val('asdf1234asdf');

	    // 로그인 버튼 클릭 이벤트 강제 실행
	    $('#login-btn').trigger('click');
	});
});

/**
 * 카카오 로그인 버튼 클릭 시 호출됩니다.
 * Kakao.Auth.authorize() 를 통해 OAuth 동의 창으로 이동합니다.
 */
function kakaoLogin() {
  // window.location.origin  → http(s)://호스트:포트
  // document.body.dataset.context → JSP <body data-context> 에 담긴 contextPath
  const redirectUri =
    window.location.origin
    + document.body.dataset.context
    + '/member/kakaoCallback.do';

  console.log('카카오 로그인, redirectUri=', redirectUri);
  Kakao.Auth.authorize({ redirectUri });
}