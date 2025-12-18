<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>

<style>

input {
	border: 3px solid pink !important;
}

</style>

<body>
<form id="change-password-form" action="${contextPath}/member/changePassword.do" method="post">
  <div class="mb-3">
    <label for="oldPassword">기존 비밀번호</label>
    <input type="password" 
           class="form-control" 
           id="oldPassword" 
           name="oldPassword" 
           required
           style="margin-bottom: 1rem;" />
  </div>
  <div class="mb-3">
    <label for="newPassword">새 비밀번호</label>
    <input type="password" 
           class="form-control" 
           id="newPassword" 
           name="newPassword"
           required
   
           title="8~20자, 영문·숫자·특수문자 포함"
           style="margin-bottom: 1rem;" />
  </div>
  <div class="mb-3">
    <label for="confirmPassword">비밀번호 확인</label>
    <input type="password" 
           class="form-control" 
           id="confirmPassword" 
           name="confirmPassword" 
           required
           style="margin-bottom: 0.25rem;" />
    <div id="confirmMessage" class="form-text"></div>
  </div>
  <button type="submit" class="btn btn-primary">비밀번호 변경</button>
</form>

</body>

<script>
  // 1) 실시간 일치 체크
  const newPw = $('#newPassword'), confPw = $('#confirmPassword'), msg = $('#confirmMessage');
  function checkMatch() {
    if (confPw.val() === '') { msg.text(''); return; }
    if (newPw.val() === confPw.val()) {
      msg.text('비밀번호가 서로 일치합니다.').css('color','green');
      confPw[0].setCustomValidity('');
    } else {
      msg.text('비밀번호가 서로 불일치합니다.').css('color','red');
      confPw[0].setCustomValidity('비밀번호가 일치하지 않습니다.');
    }
  }
  newPw.on('input', checkMatch);
  confPw.on('input', checkMatch);

  // 2) AJAX로 폼 전송
  $('#change-password-form').on('submit', function(e) {
    e.preventDefault();
    if (!this.checkValidity()) return this.reportValidity();

    const data = {
      memId: $('#memId').val(),
      oldPassword: $('#oldPassword').val(),
      newPassword: $('#newPassword').val()
    };
    $.ajax({
      url: contextPath + '/member/changePassword.do',
      method: 'POST',
      contentType: 'application/json',
      data: JSON.stringify(data),
      success(res) {
        if (res.status === 'ok') {
          alert('비밀번호가 변경되었습니다.');
          // 바꾼 뒤에는 마이페이지 기본 화면으로 전환
          location.href = contextPath + '/member/mypage';
        } else {
          alert('변경 실패: ' + res.msg);
        }
      },
      error() {
        alert('요청 중 오류가 발생했습니다.');
      }
    });
  });
  
  <!--     pattern="(?=.*[A-Za-z])(?=.*\d)(?=.*[^A-Za-z\d]).{8,20}" -->
</script>
</html>