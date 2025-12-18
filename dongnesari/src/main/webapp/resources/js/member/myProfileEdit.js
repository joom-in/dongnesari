$(function () {
  // 1. 복잡했던 contextPath 계산 라인을 삭제했습니다.
  //    이제 JSP에서 직접 전달해준 전역 변수 contextPath를 사용합니다.

  // --- 기존 변수 선언 ---
  const $editForm = $('#edit-profile-form');
  const $nicknameInput = $('#nickname');
  const $emailInput = $('#email');
  
  const originalNickname = $nicknameInput.val();
  const originalEmail = $emailInput.val();
  const oldAddress = {
    zipcode: $('#zipcode').val(),
    baseAddr: $('#baseAddr').val(),
    plusAddr: $('#plusAddr').val()
  };

  let isNicknameVerified = true;
  let isEmailVerified = true;

  // --- 공통 AJAX 요청 함수 ---
  function sendAjaxRequest(url, payload, $button, successCallback, errorCallback) {
    if ($button) $button.prop('disabled', true);

    $.ajax({
      url: `${contextPath}${url}`,
      type: 'POST',
      contentType: 'application/json; charset=UTF-8',
      data: JSON.stringify(payload),
      dataType: 'json',
      success: successCallback,
      error: errorCallback || function (xhr) {
        alert(`오류가 발생했습니다: ${xhr.statusText}`);
      },
      complete: function () {
        if ($button) $button.prop('disabled', false);
      }
    });
  }
  
  // --- 피드백 메시지 표시 함수 ---
  function showFeedback(selector, message, color) {
    $(selector).text(message).css('color', color);
  }

  // --- 1. 프로필 사진 관련 로직 ---
  $('#profile-pic-container').click(() => $('#profile-image-input').click());

  $('#profile-image-input').change(function(e) {
    const file = e.target.files[0];
    if (file) {
      const reader = new FileReader();
      reader.onload = event => $('#profile-pic-preview').attr('src', event.target.result);
      reader.readAsDataURL(file);
      $('#pic-action').val('upload');
    }
  });

  $('#btn-use-default-pic').click(() => {
    const defaultPicUrl = `${contextPath}/image/view?picOrder=1`;
    $('#profile-pic-preview').attr('src', defaultPicUrl);
    $('#profile-image-input').val(''); 
    $('#pic-action').val('delete'); 
  });


  // --- 2. 닉네임 중복 확인 로직 ---
  $('#btn-check-nickname').click(function() {
    const nickname = $nicknameInput.val().trim();
    if (nickname === originalNickname) {
      showFeedback('#nickname-feedback', '기존 닉네임과 동일합니다.', 'blue');
      return;
    }
    if (nickname.length < 2) {
      showFeedback('#nickname-feedback', '닉네임은 2자 이상 입력해주세요.', 'red');
      return;
    }

    sendAjaxRequest('/member/checkduplnick.do', { nickname }, $(this), res => {
      if (res.status === 'ok') {
        showFeedback('#nickname-feedback', '사용 가능한 닉네임입니다.', 'green');
        isNicknameVerified = true;
      } else {
        showFeedback('#nickname-feedback', '이미 사용 중인 닉네임입니다.', 'red');
        isNicknameVerified = false;
      }
    });
  });

  $nicknameInput.on('input', () => {
    isNicknameVerified = ($nicknameInput.val().trim() === originalNickname);
    showFeedback('#nickname-feedback', isNicknameVerified ? '' : '중복 확인이 필요합니다.', 'orange');
  });


  // --- 3. 이메일 인증 로직 ---
  $('#btn-send-code').click(function() {
    const email = $emailInput.val().trim();
    if (email === originalEmail) {
      showFeedback('#email-feedback', '기존 이메일과 동일합니다.', 'blue');
      return;
    }
    const pattern = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
    if (!pattern.test(email)) {
      showFeedback('#email-feedback', '올바른 이메일 형식이 아닙니다.', 'red');
      return;
    }
    
    showFeedback('#email-feedback', '인증번호를 발송 중입니다...', 'gray');
    sendAjaxRequest('/member/sendcode.do', { email }, $(this), res => {
      if (res.status === 'ok') {
        $('#email-verification-area').show();
        showFeedback('#email-feedback', '인증번호가 발송되었습니다.', 'green');
        isEmailVerified = false;
      } else {
        showFeedback('#email-feedback', `발송 실패: ${res.msg || '알 수 없는 오류'}`, 'red');
      }
    });
  });

  $('#btn-verify-code').click(function() {
    const email = $emailInput.val().trim();
    const code = $('#email-code').val().trim();
    if (!code) {
      showFeedback('#email-feedback', '인증번호를 입력해주세요.', 'red');
      return;
    }
    
    sendAjaxRequest('/member/checkemailcode.do', { email, code }, $(this), res => {
      if (res.status === 'ok') {
        showFeedback('#email-feedback', '이메일 인증이 완료되었습니다.', 'green');
        isEmailVerified = true;
      } else {
        showFeedback('#email-feedback', '인증번호가 일치하지 않습니다.', 'red');
        isEmailVerified = false;
      }
    });
  });


  // --- 4. 주소 검색 로직 ---
  $('#btn-search-address').click(() => {
    new daum.Postcode({
      oncomplete(data) {
        $('#zipcode').val(data.zonecode);
        $('#baseAddr').val(data.roadAddress);
        $('#plusAddr').val('').focus();
        checkAddressChanged();
      }
    }).open();
  });

  $('#plusAddr').on('input', checkAddressChanged);
  function checkAddressChanged() {
    const isChanged = (
      $('#zipcode').val() !== oldAddress.zipcode ||
      $('#baseAddr').val() !== oldAddress.baseAddr ||
      $('#plusAddr').val() !== oldAddress.plusAddr
    );
    $('#isAddressChanged').val(isChanged);
  }


  // --- 5. 최종 폼 제출 로직 ---
  $editForm.submit(function(e) {
    e.preventDefault();

    if ($nicknameInput.val().trim() !== originalNickname && !isNicknameVerified) {
      alert('닉네임 중복 확인을 완료해야 합니다.');
      return;
    }
    if ($emailInput.val().trim() !== originalEmail && !isEmailVerified) {
      alert('이메일 인증을 완료해야 합니다.');
      return;
    }
    if ($('#isAddressChanged').val() === 'true' && (!$('#zipcode').val() || !$('#baseAddr').val())) {
      alert('주소 검색을 통해 주소를 입력해주세요.');
      return;
    }
    if (!confirm('프로필을 수정하시겠습니까?')) return;

    const formData = new FormData(this);

    if (!isNicknameVerified) formData.delete('nickname');
    if (!isEmailVerified) formData.delete('email');
    if ($('#isAddressChanged').val() === 'false') {
      ['zipcode', 'baseAddr', 'plusAddr', 'isAddressChanged'].forEach(key => formData.delete(key));
    }

    $.ajax({
      url: `${contextPath}/member/myProfileEdit.do`,
      type: 'POST',
      data: formData,
      processData: false,
      contentType: false,
      success: res => {
        if (res.status === 'ok') {
          alert('성공적으로 수정되었습니다.');
          location.href = `${contextPath}/member/mypage`;
        } else {
          alert(`수정 실패: ${res.msg || '알 수 없는 오류'}`);
        }
      },
      error: xhr => {
        alert(`요청 오류가 발생했습니다: ${xhr.statusText}`);
      }
    });
  });

  // 취소 버튼
  $('#btn-cancel-edit').click(() => {
    if (confirm('수정을 취소하고 마이페이지로 돌아가시겠습니까?')) {
      location.href = `${contextPath}/member/mypage`;
    }
  });
});