<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>관리자 로그인</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
<link href="https://fonts.googleapis.com/css2?family=Roboto:wght@400;700&display=swap" rel="stylesheet">
<style>
body {
    background: linear-gradient(145deg, #ffeac3 0%, #fff7ea 100%);
    font-family: 'Roboto', 'Apple SD Gothic Neo', 'Noto Sans KR', sans-serif;
    min-height: 100vh;
}
.admin-list-wrap {
    background: #fff;
    border-radius: 34px;
    box-shadow: 0 8px 42px 0 rgba(255,168,0,0.14), 0 4px 18px 0 rgba(100,100,100,0.05);
    padding: 3.5rem 2.4rem 2.7rem 2.4rem;
    margin: 56px auto 46px auto;
    max-width: 420px;
    min-width: 340px;
}
.admin-list-header {
    background: linear-gradient(90deg,#fff5e2 0%,#fffbe6 80%);
    border-radius: 22px;
    box-shadow: 0 2px 18px 0 #ffecbf26;
    padding: 1.2rem 0 0.9rem 0;
    margin-bottom: 28px;
    text-align: center;
}
h2 {
    color: #ff8800;
    font-weight: 700;
    letter-spacing: -1px;
    margin-bottom: 0;
}
.login-card {
    border-radius: 16px;
    box-shadow: 0 4px 20px rgba(255,168,0,0.09);
    border: 2px solid #ffecd3;
    background: #fffefc;
    padding: 2.4rem 2rem 1.8rem 2rem;
}
.form-label {
    color: #ff8800;
    font-weight: 500;
}
.form-control:focus {
    border-color: #ffa724;
    box-shadow: 0 0 0 2px #ffe5b6;
}
.btn-admin {
    background: linear-gradient(90deg,#ffb94a 0%,#ffa724 100%);
    border: none;
    color: #fff !important;
    font-weight: 700;
    border-radius: 1.5em;
    padding: 0.62em 1.3em;
    font-size: 1.11em;
    box-shadow: 0 1.5px 7px 0 rgba(255,168,0,0.07);
    transition: background 0.15s, box-shadow 0.15s;
}
.btn-admin:hover, .btn-admin:active {
    background: linear-gradient(90deg,#ffa724 15%,#ff8800 100%);
    color: #fff !important;
    box-shadow: 0 2px 12px 0 rgba(255,168,0,0.16);
}
.alert {
    font-size: 0.98rem;
    padding: 10px 14px;
    border-radius: 9px;
}
.footer {
    text-align: center;
    margin-top: 18px;
    color: #999;
    font-size: 0.89rem;
}
#loadingScreen {
    position: fixed;
    top: 0; left: 0;
    width: 100vw; height: 100vh;
    background-color: rgba(255, 255, 255, 0.92);
    display: flex;
    justify-content: center;
    align-items: center;
    flex-direction: column;
    z-index: 9999;
    font-size: 1.2rem;
    color: #333;
}
</style>
</head>
<body>
<div class="admin-list-wrap mx-auto">
    <div class="admin-list-header mb-4 mt-5">
        <h2><i class="bi bi-person-fill-lock me-2 text-warning"></i>동네살이 관리자</h2>
    </div>
    <div class="login-card">
        <h4 class="text-center mb-4 fw-bold" style="color:#ff8800;">관리자 로그인</h4>
        <%-- 로그인 안내 메시지 --%>
        <%
            String msg = (String) session.getAttribute("loginMsg");
            if (msg != null) {
        %>
        <div class="alert alert-warning text-center"><%= msg %></div>
        <%
                session.removeAttribute("loginMsg");
            }
        %>
        <%-- 로그인 실패 메시지 --%>
        <%
            String error = request.getParameter("error");
            if ("fail".equals(error)) {
        %>
        <div class="alert alert-danger text-center">
            ❌ 아이디 또는 비밀번호가 잘못되었습니다.
        </div>
        <% } %>
        <form action="<%=request.getContextPath()%>/admin/login.do" method="post">
            <div class="mb-3">
                <label for="admLoginid" class="form-label">아이디</label>
                <input type="text" class="form-control" id="admLoginid" name="admLoginid" required>
            </div>
            <div class="mb-3">
                <label for="admPw" class="form-label">비밀번호</label>
                <input type="password" class="form-control" id="admPw" name="admPw" autocomplete="new-password" required>
            </div>
            <button type="submit" class="btn btn-admin w-100">로그인</button>
        </form>
    </div>
    <div class="footer">© 동네살이 관리자 전용 페이지</div>
</div>
<!-- 로딩 애니메이션 -->
<div id="loadingScreen" class="d-none">
  <div class="spinner-border text-warning" style="width: 3rem; height: 3rem;" role="status">
    <span class="visually-hidden">Loading...</span>
  </div>
  <p class="mt-3 fw-bold">관리자 로그인 중입니다....</p>
</div>
<script>
  const loginSuccess = '<%= request.getAttribute("loginSuccess") %>' === 'true';
  if (loginSuccess) {
    document.querySelector('.admin-list-wrap').style.display = 'none';
    document.getElementById('loadingScreen').classList.remove('d-none');
    setTimeout(() => {
      location.href = '<%= request.getContextPath() %>/admin/main';
    }, 2000);
  }
</script>
</body>
</html>
