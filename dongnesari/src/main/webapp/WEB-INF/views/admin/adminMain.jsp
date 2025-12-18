<%@ page import="com.dongnesari.comm.admin.vo.AdminVO"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>


<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>동네살이 관리자 페이지</title>
  
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
  <!-- 부트스트랩 아이콘 -->
  <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css" rel="stylesheet">
  <!-- 구글폰트 인가? -->
  <link href="https://cdn.jsdelivr.net/gh/webfontworld/gmarket/GmarketSans.css" rel="stylesheet">
  
  <style>
    body {
      margin: 0;
      font-family: 'Segoe UI', 'Noto Sans KR', 'GmarketSans', sans-serif;
      background: linear-gradient(145deg, #ffeac3 0%, #fff7ea 100%);
      min-height: 100vh;
      display: flex;
      flex-direction: column;
    }
    #mainLayout {
      display: flex;
      flex: 1;
      overflow: hidden;
      min-height: 92vh;
      position: relative;
    }
    /* --- 상단 네비 --- */
    .admin-navbar {
      position: fixed;
	  top: 0;
	  left: 0;
	  width: 100%;
	  z-index: 150;
	  height: 80px;
	  background: #fff !important;
	  box-shadow: 0 2px 18px #f8e7d822;
	  padding: 0.85rem 2.5vw;
    }
    .admin-navbar .navbar-brand {
      font-size: 1.33rem;
      font-weight: 800;
      color: #ff9800 !important;
      display: flex; align-items: center;
      letter-spacing: -1px;
      gap: 11px;
    }
    .admin-navbar .navbar-brand img {
      width: 60px; height: 60px;
      border-radius: 16px; object-fit: cover;
    }
    .admin-navbar .navbar-brand span {
      color: #ff9800;
    }
    .admin-navbar .admin-welcome {
      font-size: 1.07rem;
      color: #2d3a54;
      display: flex; align-items: center; gap: 11px;
    }
    .admin-navbar .admin-welcome i {
      color: #ff9800;
    }
    .admin-navbar .btn-outline-warning {
      border-width: 2px;
      color: #ff9800;
      border-color: #ffd180;
      background: none;
    }
    .admin-navbar .btn-outline-warning:hover {
      background: #ffebc1;
      color: #a86a00 !important;
      border-color: #ffca68;
    }

    /* --- 사이드바(화이트 계열) --- */
    #sidebar {
      position: fixed;
	  top: 80px;      /* 상단에 딱 붙게! 만약 상단바가 있으면 top: 상단바 높이(px); */
	  left: 0;
	  width: 70px;
	  min-width: 70px;
	  max-width: 70px;
	  height: calc(100vh - 80px);  /* 전체 화면 높이 */
	  background: #fff;
	  border-right: 1.5px solid #f1eadf;
	  transition: max-width 0.22s cubic-bezier(.7,.2,.45,1.12);
	  z-index: 120;
	  box-shadow: 2px 0 24px #f6f1e522;
	  padding-top: 20px;
	  overflow-x: visible;
    }
    #sidebar .nav {
      width: 70px;
    }
    #sidebar .nav-link {
      padding: 12px 16px;
      color: #393e46;
      font-weight: 900;
      display: flex; align-items: center; gap: 13px;
      border-radius: 13px 0 0 13px;
      transition: background 0.19s, color 0.18s;
      font-size: 1.07em;
      margin-bottom: 1px;
      border-bottom: none;
    }
    #sidebar .nav-link:hover, #sidebar .nav-link.active {
      background: #fff9ec;
      color: #ff9800 !important;
    }
    #sidebar .nav-link .bi {
      font-size: 1.21rem;
      /* 각 아이콘 컬러별 클래스가 아래 있음 */
    }
    /* 사이드바 아이콘별 색상 */
    .ico-main { color: #ff9800; }
    .ico-admin { color: #ffb23e; }
    .ico-member { color: #22b573; }
    .ico-post { color: #4092ff; }
    .ico-facility { color: #af7dff; }
    .ico-report { color: #fc5959; }
    .ico-notice { color: #ff9800; }
    /* 사이드바 메뉴텍스트 */
    .menu-text {
      white-space: nowrap;
      opacity: 0;
      transition: opacity 0.24s;
      color: #393e46;
      font-weight: 700;
    }
    #sidebar:hover .menu-text { opacity: 1; }
    /* float 오픈 메뉴 */
    .sidebar-float {
      position: absolute; top: 0; left: 0;
      width: 240px; height: 100vh;
      background: #fff;
      box-shadow: 2px 0 18px #f7f0e0;
      border-right: 1.5px solid #f2e6c0;
      z-index: 120;
      opacity: 0; pointer-events: none;
      transition: opacity 0.19s;
      padding-top: 20px;
    }
    #sidebar:hover .sidebar-float { opacity: 1; pointer-events: all; }
    .sidebar-float .nav { width: 240px; }
    .sidebar-float .menu-text { opacity: 1; }
    /* --- 콘텐츠 --- */
    #content {
      flex: 1;
      padding: 40px 36px 24px 36px;
      background: #f8f9fa;
      min-height: 91vh;
      position: relative;
      z-index: 10;
    }
    @media (max-width: 950px) {
      #content { padding: 14px 7px; }
      .admin-navbar { padding: 0.7rem 1vw; }
    }
  </style>
  
</head>

<body>
<%
  AdminVO admin = (AdminVO) session.getAttribute("loginAdmin");
  if (admin == null) {
    response.sendRedirect(request.getContextPath() + "/admin/login.jsp");
    return;
  }
%>
<!-- 상단 네비게이션 -->
<nav class="navbar admin-navbar">
  <div class="container-fluid d-flex justify-content-between align-items-center">
    <a class="navbar-brand" href="<%=request.getContextPath()%>/admin/main?view=home">
      <img src="<%= request.getContextPath() %>/resources/images/default/동네사리.png" alt="동네살이 로고">
      <span>동네살이 관리자 페이지</span>
    </a>
    <div class="admin-welcome">
      <i class="bi bi-person-circle fs-4"></i>
      <span class="fw-semibold"><%= admin.getAdmName() %> 님 환영합니다!</span>
      <form action="<%=request.getContextPath()%>/admin/logout.do" method="post" class="ms-3">
        <button type="submit" class="btn btn-outline-warning btn-sm px-3">
          <i class="bi bi-box-arrow-right me-1"></i> 로그아웃
        </button>
      </form>
    </div>
  </div>
</nav>

<div id="mainLayout">
  <!-- 사이드바 -->
  <aside id="sidebar">
    <ul class="nav flex-column">
      <li class="nav-item">
        <a class="nav-link d-flex align-items-center" href="main?view=home">
          <i class="bi bi-house ico-main"></i>
          <span class="menu-text">관리자 메인</span>
        </a>
      </li>
      <li class="nav-item">
        <a class="nav-link d-flex align-items-center" href="main?view=adminlist">
          <i class="bi bi-person-fill ico-admin"></i>
          <span class="menu-text">관리자 관리</span>
        </a>
      </li>
      <li class="nav-item">
        <a class="nav-link d-flex align-items-center" href="main?view=memberlist">
          <i class="bi bi-people-fill ico-member"></i>
          <span class="menu-text">회원 목록</span>
        </a>
      </li>
      <li class="nav-item">
        <a class="nav-link d-flex align-items-center" href="main?view=postlist">
          <i class="bi bi-journal-text ico-post"></i>
          <span class="menu-text">게시글 관리</span>
        </a>
      </li>
      <li class="nav-item">
        <a class="nav-link d-flex align-items-center" href="main?view=facilityreportlist">
          <i class="bi bi-wrench-adjustable ico-facility"></i>
          <span class="menu-text">시설물 신고 관리</span>
        </a>
      </li>
      <li class="nav-item">
        <a class="nav-link d-flex align-items-center" href="main?view=reportlist">
          <i class="bi bi-taxi-front-fill ico-report"></i>
          <span class="menu-text">신고 목록</span>
        </a>
      </li>
      <li class="nav-item">
        <a class="nav-link d-flex align-items-center" href="main?view=noticelist">
          <i class="bi bi-megaphone-fill ico-notice"></i>
          <span class="menu-text">공지사항</span>
        </a>
      </li>
    </ul>
    <!-- float 메뉴(겹쳐서 오픈, hover 시만 등장) -->
    <div class="sidebar-float">
      <ul class="nav flex-column">
        <li class="nav-item">
          <a class="nav-link d-flex align-items-center" href="main?view=home">
            <i class="bi bi-house ico-main"></i><span class="menu-text ms-2">관리자 메인</span>
          </a>
        </li>
        <li class="nav-item">
          <a class="nav-link d-flex align-items-center" href="main?view=adminlist">
            <i class="bi bi-person-fill ico-admin"></i><span class="menu-text ms-2">관리자 관리</span>
          </a>
        </li>
        <li class="nav-item">
          <a class="nav-link d-flex align-items-center" href="main?view=memberlist">
            <i class="bi bi-people-fill ico-member"></i><span class="menu-text ms-2">회원 목록</span>
          </a>
        </li>
        <li class="nav-item">
          <a class="nav-link d-flex align-items-center" href="main?view=postlist">
            <i class="bi bi-journal-text ico-post"></i><span class="menu-text ms-2">게시글 관리</span>
          </a>
        </li>
        <li class="nav-item">
          <a class="nav-link d-flex align-items-center" href="main?view=facilityreportlist">
            <i class="bi bi-wrench-adjustable ico-facility"></i><span class="menu-text ms-2">시설물 신고 관리</span>
          </a>
        </li>
        <li class="nav-item">
          <a class="nav-link d-flex align-items-center" href="main?view=reportlist">
            <i class="bi bi-taxi-front-fill ico-report"></i><span class="menu-text ms-2">신고 목록</span>
          </a>
        </li>
        <li class="nav-item">
          <a class="nav-link d-flex align-items-center" href="main?view=noticelist">
            <i class="bi bi-megaphone-fill ico-notice"></i><span class="menu-text ms-2">공지사항</span>
          </a>
        </li>
      </ul>
    </div>
  </aside>
  <!-- 콘텐츠 -->
  <main id="content">
    <c:if test="${not empty pageToInclude}">
      <jsp:include page="${pageToInclude}" />
    </c:if>
  </main>
</div>
<script>
  // 사이드바 float hover(겹침) 제어
  const sidebar = document.getElementById('sidebar');
  const floatMenu = sidebar.querySelector('.sidebar-float');
  sidebar.addEventListener('mouseenter', () => {
    floatMenu.style.opacity = '1';
    floatMenu.style.pointerEvents = 'all';
  });
  sidebar.addEventListener('mouseleave', () => {
    floatMenu.style.opacity = '0';
    floatMenu.style.pointerEvents = 'none';
  });
</script>
</body>

</html>