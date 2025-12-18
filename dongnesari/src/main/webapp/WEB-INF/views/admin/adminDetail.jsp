<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@ page import="com.dongnesari.comm.admin.vo.AdminVO" %>

<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>관리자 상세 정보</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
  <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.5/font/bootstrap-icons.css" rel="stylesheet">
  <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
  <style>
    body {
      background: #fffbe9;
      font-family: 'Noto Sans KR', 'Apple SD Gothic Neo', sans-serif;
    }
    .card-admin-detail {
      max-width: 600px;
      min-width: 350px;
      margin: 70px auto 0 auto;
      background: #fff;
      border-radius: 34px;
      box-shadow: 0 12px 44px 0 rgba(255,168,0,0.17), 0 4px 16px 0 rgba(100,100,100,0.04);
      padding: 3.2rem 2.8rem 2.3rem 2.8rem;
      border: 2.5px solid #ffe5b8;
      position: relative;
      z-index: 1;
      /* 반응형 여유 */
      min-height: 480px;
    }
    .card-admin-detail .profile-img {
      width: 120px;
      height: 120px;
      object-fit: cover;
      border-radius: 50%;
      border: 4px solid #ffbb42;
      margin: 0 auto 18px auto;
      display: block;
      box-shadow: 0 2px 15px 0 rgba(255,168,0,0.09);
      background: #fffbf4;
    }
    .card-admin-detail .admin-name {
      text-align: center;
      font-size: 1.60rem;
      font-weight: bold;
      color: #ff8800;
      margin-bottom: 8px;
      letter-spacing: -1px;
    }
    .card-admin-detail .admin-id {
      text-align: center;
      font-size: 1.10rem;
      color: #88805a;
      margin-bottom: 28px;
      letter-spacing: 0px;
    }
    .admin-info-table {
      width: 100%;
      margin-bottom: 34px;
      background: none;
    }
    .admin-info-table th {
      width: 38%;
      background: #fff7e2;
      color: #b46c09;
      font-size: 1.12rem;
      border-top: none;
      border-bottom: 1.4px solid #ffe8bb;
      text-align: left;
      padding: 11px 16px 11px 18px;
    }
    .admin-info-table td {
      background: #fffbf4;
      color: #694c29;
      font-size: 1.12rem;
      border-top: none;
      border-bottom: 1.4px solid #ffe8bb;
      padding: 11px 18px 11px 17px;
    }
    .admin-info-table tr:last-child th, .admin-info-table tr:last-child td {
      border-bottom: none;
    }
    .admin-action-btns {
      display: flex;
      justify-content: space-between;
      gap: 16px;
      margin-top: 8px;
    }
    .admin-action-btns .btn {
      border-radius: 1.7em;
      font-weight: 500;
      font-size: 1.08rem;
      min-width: 128px;
      padding: 0.48em 1.25em;
      height: 48px;
      box-shadow: 0 1.5px 9px 0 rgba(255,168,0,0.08);
      transition: background 0.18s, font-size 0.17s;
      display: flex;
      align-items: center;
      justify-content: center;
      white-space: nowrap;
      line-height: 1.1;
    }
    .btn-admin-pw {
      background: linear-gradient(90deg,#ffb94a 0%,#ffa724 100%);
      color: #fff;
      border: none;
    }
    .btn-admin-pw:hover {
      background: linear-gradient(90deg,#ffa724 30%,#ff8800 100%);
      color: #fff;
      filter: brightness(1.04);
    }
    .btn-admin-del {
      background: #f9534d;
      color: #fff;
      border: none;
    }
    .btn-admin-del:hover {
      background: #dd2e26;
      color: #fff;
      filter: brightness(1.09);
    }
    .btn-list-link {
      background: #ffecd3;
      color: #ff8800;
      font-weight: 500;
      border: none;
    }
    .btn-list-link:hover {
      background: #ffe0ba;
      color: #dd7800;
    }
    .card-admin-detail .info-tip {
      color: #b09d70;
      font-size: 0.99em;
      text-align: center;
      margin-top: 4px;
      margin-bottom: 26px;
      letter-spacing: -0.2px;
    }
    @media (max-width: 660px) {
      .card-admin-detail {
        max-width: 98vw;
        padding: 2rem 0.4rem;
      }
      .admin-info-table th, .admin-info-table td { font-size: 1.00rem; }
      .admin-action-btns .btn { min-width: 92px; font-size: 0.98rem; height: 43px; }
    }
  </style>
</head>
<body>
<%
    AdminVO admin = (AdminVO) request.getAttribute("admin");
    if (admin == null) {
%>
    <div class="alert alert-danger mt-5 text-center">관리자 정보가 없습니다.</div>
<%
    return;
    }
%>

<div class="card-admin-detail">

  <img src="<%= request.getContextPath() %>/resources/images/ganadi.jpg"
       alt="관리자 사진"
       class="profile-img">

  <div class="admin-name"><i class="bi bi-person-fill"></i> <%= admin.getAdmName() %></div>
  <div class="admin-id">ID: <%= admin.getAdmLoginid() %></div>
  <div class="info-tip">※ 추후 관리자 프로필이 등록되면 자동 표시됩니다.</div>

  <table class="admin-info-table">
    <tr>
      <th>관리자 고유ID</th>
      <td><%= admin.getAdmId() %></td>
    </tr>
    <tr>
      <th>비밀번호</th>
      <td><%= admin.getAdmPw() %></td>
    </tr>
    <tr>
      <th>이름</th>
      <td><%= admin.getAdmName() %></td>
    </tr>
    <tr>
      <th>주민번호</th>
      <td><%= admin.getRsdntNum() %></td>
    </tr>
  </table>

  <div class="admin-action-btns">
    <a href="<%= request.getContextPath() %>/admin/main?view=adminlist" class="btn btn-list-link">
      목록으로
    </a>
    <button type="button" class="btn btn-admin-pw" id="pwEditBtn" data-id="<%= admin.getAdmLoginid() %>">
      비밀번호 수정
    </button>
    <button type="button" class="btn btn-admin-del" id="adminDeleteBtn" data-id="<%= admin.getAdmId() %>">
      삭제
    </button>
  </div>
</div>

<div id="modalArea"></div>

<script>
$(document).ready(function () {
  const contextPath = "<%= request.getContextPath() %>";

  // ✅ 비밀번호 수정 모달 호출
  $(document).on("click", "#pwEditBtn", function () {
    const loginId = $(this).data("id");

    $.ajax({
      url: contextPath + "/admin/adminupdate",
      method: "GET",
      data: { loginId: loginId },
      success: function (res) {
        $("#modalArea").html(res);
        const modal = new bootstrap.Modal(document.getElementById("pwEditModal"));
        modal.show();
      },
      error: function () {
        alert("모달 불러오기 실패!");
      }
    });
  });

  // ✅ 삭제 처리 후 전체 페이지 이동
  $(document).on("click", "#adminDeleteBtn", function () {
    if (!confirm("삭제된 아이디는 복구할 수 없습니다.\n정말 삭제하시겠습니까?")) return;

    const admId = $(this).data("id");

    $.ajax({
      url: contextPath + "/admin/admindelete.do",
      method: "POST",
      data: { admId: admId },
      success: function (res) {
        if (res.trim() === "success") {
          alert("삭제 완료되었습니다.");
          window.location.href = contextPath + "/admin/main?view=adminlist";
        } else {
          alert("삭제 실패했습니다.");
        }
      },
      error: function () {
        alert("요청 중 오류 발생");
      }
    });
  });

  // ✅ 수정 결과 알림 처리 (URL 파라미터 기반)
  const urlParams = new URLSearchParams(window.location.search);
  const result = urlParams.get("result");
  if (result === "success") {
    alert("비밀번호가 성공적으로 수정되었습니다.");
  } else if (result === "fail") {
    alert("비밀번호 수정에 실패했습니다.");
  }
});
</script>

</body>
</html>
