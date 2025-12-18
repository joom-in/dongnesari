<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@ page import="com.dongnesari.comm.admin.vo.AdminVO" %>

<%
  AdminVO admin = (AdminVO) request.getAttribute("admin");
  if (admin == null) {
%>
  <div class="alert alert-danger">관리자 정보가 없습니다.</div>
<%
    return;
  }
%>

<!-- ✅ 카드 스타일의 모달 JSP 조각 -->
<div class="modal fade" id="pwEditModal" tabindex="-1" aria-labelledby="pwEditModalLabel" aria-hidden="true">
  <div class="modal-dialog">
    <div class="modal-content modal-card-custom">

      <div class="modal-header modal-header-orange">
        <h5 class="modal-title" id="pwEditModalLabel"><i class="bi bi-key-fill"></i> 관리자 비밀번호 수정</h5>
        <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="닫기"></button>
      </div>

      <form id="adminPwForm" method="post">
        <div class="modal-body">
          <input type="hidden" name="admId" value="<%= admin.getAdmId() %>">
          <input type="hidden" name="admLoginId" value="<%= admin.getAdmLoginid() %>">

          <div class="mb-3">
            <label class="form-label">로그인 ID</label>
            <input type="text" class="form-control form-control-custom" name="admLoginId" value="<%= admin.getAdmLoginid() %>" readonly>
          </div>
          <div class="mb-3">
            <label class="form-label">이름</label>
            <input type="text" class="form-control form-control-custom" name="admName" value="<%= admin.getAdmName() %>" readonly>
          </div>
          <div class="mb-3">
            <label class="form-label">새 비밀번호</label>
            <input type="password" class="form-control form-control-custom" name="admPw" id="admPw" required autocomplete="off">
          </div>
          <div class="mb-3">
            <label class="form-label">비밀번호 확인</label>
            <input type="password" class="form-control form-control-custom" id="admPwCheck" required autocomplete="off">
            <div id="pwMsg" class="form-text mt-1"></div>
          </div>
          <div class="mb-3">
            <label class="form-label">주민등록 번호</label>
            <input type="text" class="form-control form-control-custom" name="rsdntNum" value="<%= admin.getRsdntNum() %>" readonly>
          </div>
        </div>
        <div class="modal-footer modal-footer-bg">
          <button type="submit" class="btn btn-admin-orange">수정</button>
          <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">취소</button>
        </div>
      </form>
    </div>
  </div>
</div>

<!-- jQuery & Bootstrap -->
<link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.5/font/bootstrap-icons.css" rel="stylesheet">
<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

<style>
/* 카드형 모달 */
.modal-card-custom {
  border-radius: 20px !important;
  box-shadow: 0 8px 38px 0 rgba(255,168,0,0.18), 0 2px 9px 0 rgba(150,120,60,0.03);
  border: 2.5px solid #ffe5b8;
  padding-top: 0.5rem;
  padding-bottom: 0.5rem;
  background: #fffefc;
}
.modal-header-orange {
  background: #fff6e0;
  border-bottom: 1.8px solid #ffecd3;
  border-radius: 20px 20px 0 0 !important;
}
.modal-title {
  color: #ff8800;
  font-weight: bold;
  font-size: 1.24rem;
  letter-spacing: -0.5px;
}
.form-control-custom {
  border-radius: 10px;
  border: 1.5px solid #ffb94a;
  background: #fffdfa;
  box-shadow: none;
  transition: border 0.14s;
}
.form-control-custom:focus {
  border-color: #ffa724;
  box-shadow: 0 0 0 1.5px #ffe8ba66;
  background: #fffcf4;
}
.modal-footer-bg {
  background: #fffbe5;
  border-top: 1.5px solid #ffe7c7;
  border-radius: 0 0 20px 20px !important;
}
.btn-admin-orange {
  background: linear-gradient(90deg,#ffb94a 0%,#ffa724 100%);
  color: #fff;
  border: none;
  font-weight: 500;
  border-radius: 1.5em;
  padding: 0.45em 1.25em;
  font-size: 1.08rem;
  box-shadow: 0 1.5px 9px 0 rgba(255,168,0,0.07);
  transition: background 0.13s, color 0.13s;
}
.btn-admin-orange:hover {
  background: linear-gradient(90deg,#ffa724 30%,#ff8800 100%);
  color: #fff;
  filter: brightness(1.06);
}
#pwMsg.text-success { color: #20ad50 !important; }
#pwMsg.text-danger  { color: #e34234 !important; }
@media (max-width: 576px) {
  .modal-card-custom { padding: 0.5rem 0.3rem; }
  .modal-content { border-radius: 10px !important; }
}
</style>

<script>
$(document).ready(function () {
  const pwInput = document.getElementById('admPw');
  const pwCheckInput = document.getElementById('admPwCheck');
  const pwMsg = document.getElementById('pwMsg');

  // ✅ 비밀번호 일치 실시간 확인
  pwCheckInput?.addEventListener('input', function () {
    if (!pwCheckInput.value) {
      pwMsg.textContent = '';
      return;
    }
    if (pwInput.value === pwCheckInput.value) {
      pwMsg.textContent = '비밀번호가 일치합니다.';
      pwMsg.classList.remove('text-danger');
      pwMsg.classList.add('text-success');
    } else {
      pwMsg.textContent = '비밀번호가 일치하지 않습니다.';
      pwMsg.classList.remove('text-success');
      pwMsg.classList.add('text-danger');
    }
  });

  // ✅ 비밀번호 수정 제출 처리
  $('#adminPwForm').on('submit', function (e) {
    e.preventDefault();

    // 🔒 비밀번호 불일치 방지
    if ($('#admPw').val() !== $('#admPwCheck').val()) {
      alert("비밀번호가 일치하지 않습니다.");
      $('#admPwCheck').focus();
      return;
    }

    const formData = $(this).serialize();

    $.ajax({
      url: '<%= request.getContextPath() %>/admin/adminupdate.do',
      method: 'POST',
      data: formData,
      success: function (result) {
        alert("비밀번호가 성공적으로 수정되었습니다!");

        const modalEl = document.getElementById('pwEditModal');
        const modal = bootstrap.Modal.getInstance(modalEl);

        if (modal) {
          modal.hide();
          window.location.reload();
        } else {
          window.location.reload();
        }
      },
      error: function () {
        alert("수정 실패. 관리자에게 문의하세요.");
      }
    });
  });
});
</script>
