<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>회원 상세 정보</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
<link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css" rel="stylesheet">
<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<style>
  body {
    background: #fff7ea;
    font-family: 'Noto Sans KR', 'Apple SD Gothic Neo', sans-serif;
    margin: 0;
    padding: 0;
  }
  /* 메인 상단 헤더(회원리스트) */
  .main-title-wrap {
    width: 100%;
    max-width: 900px;
    margin: 42px auto 32px auto;
    text-align: center;
    background: #fff6e0;
    border-radius: 32px;
    box-shadow: 0 4px 28px 0 #ffd4821a;
    padding: 1.5rem 0 1.1rem 0;
    display: flex;
    align-items: center;
    justify-content: center;
    min-height: 65px;
  }
  .main-title-wrap h1 {
    color: #ff8800;
    font-size: 2.15rem;
    font-weight: 800;
    letter-spacing: -2px;
    margin: 0;
    text-shadow: 0 2px 7px #ffce6a1a;
    display: flex;
    align-items: center;
    justify-content: center;
    gap: 13px;
  }
  .main-title-wrap .bi {
    font-size: 1.5em;
    margin-right: 7px;
    vertical-align: -2px;
  }
  /* 전체 감싸는 카드 박스 */
  .admin-detail-wrap {
    background: #fff;
    border-radius: 34px;
    box-shadow: 0 8px 36px 0 rgba(255,168,0,0.12), 0 3px 14px 0 rgba(100,100,100,0.04);
    max-width: 700px;
    min-width: 340px;
    padding: 0 0 2.7rem 0;
    margin: 24px auto 48px auto;
    transition: padding-left 0.33s;
  }
  /* 타이틀 헤더 영역 */
  .admin-detail-header {
    background: linear-gradient(90deg,#fff5e2 0%,#fffbe6 80%);
    border-radius: 34px 34px 0 0;
    box-shadow: 0 2px 18px 0 #ffecbf26;
    padding: 2.2rem 0 1.0rem 0;
    text-align: center;
    margin-bottom: 0;
  }
  h2 {
    color: #ff8800;
    font-weight: bold;
    letter-spacing: -1px;
    text-align: center;
    margin-bottom: 0.6rem;
    font-size: 2rem;
  }
  .profile-img-box {
    display: flex;
    flex-direction: column;
    align-items: center;
    margin: 1.5rem 0 1.1rem 0;
  }
  .profile-img-box img {
    width: 144px;
    height: 144px;
    object-fit: cover;
    border-radius: 50%;
    border: 4px solid #ffd17d;
    box-shadow: 0 2px 10px #ffbe703a;
    background: #fff8ea;
  }
  .profile-img-box p {
    color: #b8a27c;
    font-size: 0.97em;
    margin-top: 0.5em;
  }
  .table-detail {
    background: #fffef9;
    border-radius: 18px;
    border: 2px solid #ffecd3;
    box-shadow: 0 2px 16px 0 rgba(255,168,0,0.08);
    overflow: hidden;
    margin-bottom: 0.8rem;
    width: 90%;
    margin-left: auto;
    margin-right: auto;
  }
  .table-detail th, .table-detail td {
    vertical-align: middle;
    white-space: nowrap;
    font-size: 1.11rem;
    color: #865d24;
    background: none;
    text-align: left;
    padding: 0.88em 1.1em;
    border-top: none;
    border-bottom: 1.2px solid #ffe7c7;
  }
  .table-detail th {
    width: 30%;
    background: #fff8e1;
    font-weight: 600;
    color: #ff8800;
  }
  .table-detail tr:last-child td, .table-detail tr:last-child th {
    border-bottom: none;
  }
  .btn-orange {
    background: linear-gradient(90deg,#ffeb90 0%,#ffb94a 60%,#ffa724 100%);
    color: #fff !important;
    border: none;
    font-weight: 500;
    border-radius: 1.7em;
    padding: 0.5em 1.6em;
    font-size: 1.09em;
    box-shadow: 0 2px 9px 0 rgba(255,168,0,.07);
    transition: background 0.15s, box-shadow 0.18s;
    margin-right: 8px;
    letter-spacing: 0;
  }
  .btn-orange:hover {
    background: linear-gradient(90deg,#ffd269 0%,#ffa724 60%,#ff8800 100%);
    color: #fff !important;
    box-shadow: 0 2px 15px 0 rgba(255,168,0,0.18);
  }
  .alert-danger {
    max-width: 480px;
    margin: 100px auto;
    border-radius: 20px;
    font-size: 1.12em;
    text-align: center;
    color: #d15817;
    background: #fff0e6;
    border: 1.5px solid #ffae82;
    box-shadow: 0 3px 15px 0 #ffd7bd7a;
  }
  @media (max-width: 800px) {
    .main-title-wrap { max-width: 99vw; border-radius: 18px; font-size: 1.05rem; padding: 1rem 0 0.6rem 0; }
    .admin-detail-wrap { padding: 0 0 1.2rem 0; margin: 14px 0 16px 0; max-width: 98vw; }
    .admin-detail-header { padding: 1.3rem 0 0.6rem 0; }
    .profile-img-box img { width: 90px; height: 90px; }
    h1 { font-size: 1.19rem; }
    h2 { font-size: 1.07rem; }
    .table-detail { font-size: 0.98rem; }
  }
</style>
</head>
<body>

<!-- 메인 중앙 타이틀(회원리스트) 박스 -->
<div class="main-title-wrap">
  <h1><i class="bi bi-people-fill"></i> 회원 리스트 조회</h1>
</div>

<c:if test="${empty member}">
  <div class="alert alert-danger">회원 정보가 없습니다.</div>
</c:if>

<c:if test="${not empty member}">
  <div class="admin-detail-wrap">
    <!-- 타이틀 헤더 -->
    <div class="admin-detail-header">
      <h2><i class="bi bi-person-circle"></i> 회원 상세 정보</h2>
    </div>
    <!-- 프로필 -->
    <div class="profile-img-box">
      <img 
        src="${pageContext.request.contextPath}/resources/images/ganadi2.jpg"
        alt="회원 사진">
      <p>※ 추후 사진이 등록되면 여기에 경로따와서 표시</p>
    </div>
    <!-- 정보 테이블 -->
    <table class="table table-detail">
      <tr>
        <th>회원 ID</th>
        <td>${member.memId}</td>
      </tr>
      <tr>
        <th>로그인 ID</th>
        <td>${member.loginId}</td>
      </tr>
      <tr>
        <th>이름</th>
        <td>${member.name}</td>
      </tr>
      <tr>
        <th>닉네임</th>
        <td>${member.nickname}</td>
      </tr>
      <tr>
        <th>이메일</th>
        <td>${member.email}</td>
      </tr>
      <tr>
        <th>주소</th>
        <td>
          <c:choose>
            <c:when test="${not empty member.address}">
              ${member.address.baseAddr} ${member.address.plusAddr}
            </c:when>
            <c:otherwise>
              -
            </c:otherwise>
          </c:choose>
        </td>
      </tr>
      <tr>
        <th>가입일</th>
        <td>${member.joinAt}</td>
      </tr>
    </table>
    <div class="text-center mt-4">
      <a href="${pageContext.request.contextPath}/admin/main?view=memberlist" class="btn btn-orange">목록</a>
    </div>
  </div>
</c:if>

<script>
$(document).ready(function () {
	// 목록으로 돌아가기 버튼 처리
	$(document).on("click", ".back-btn", function (e) {
        e.preventDefault();
        $("#content").load("/dongnesari/admin/memberlist");
    });
});
</script>
</body>
</html>
