<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="UTF-8">
  <title>관리자 대시보드</title>
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
  <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.5/font/bootstrap-icons.css" rel="stylesheet">
  <script src="https://cdn.jsdelivr.net/npm/chart.js"></script>
  <script src="https://cdn.jsdelivr.net/npm/chartjs-plugin-datalabels"></script>
  <style>
    body {
      background: linear-gradient(145deg, #ffeac3 0%, #fff7ea 100%);
      font-family: 'Roboto', 'Apple SD Gothic Neo', 'Noto Sans KR', sans-serif;
      min-height: 100vh;
    }
    .dashboard-container {
      max-width: 1320px;
      margin: 0 auto;
      padding: 45px 0 32px 0;
    }
    .dashboard-quick-links {
      display: flex; gap: 12px; justify-content: flex-end; flex-wrap: wrap;
      margin-bottom: 20px;
    }
    .quick-link-btn {
      min-width: 124px; border-radius: 1.4rem; font-weight: 500;
      box-shadow:0 1px 6px #e1ecff22;
      transition: background 0.15s, color 0.15s;
      font-size: 1.09em;
    }
    .quick-link-btn:hover { background: #e8f2ff !important; color: #0858d6 !important; }
    .notice-emph {
      background: linear-gradient(90deg, #fff1eb 0%, #ffecd2 100%);
      border-radius: 1.15rem;
      box-shadow: 0 3px 20px #ffe5a029;
      border-left: 7px solid #ffb300;
      margin-bottom: 24px;
    }
    .notice-list-top {
      padding: 1.13rem 1.3rem 0.73rem 1.38rem;
    }
    .notice-title {
      font-size: 1.15rem; font-weight: 700; color: #e07000;
      overflow: hidden; white-space: nowrap; text-overflow: ellipsis; display: block;
      transition: color 0.17s;
    }
    .notice-title:hover { color: #ffa724; }
    .notice-date { font-size: 0.97em; color: #7e7e8f; }
    .dashboard-card {
      border: none;
      border-radius: 1.28rem;
      background: #fff;
      transition: box-shadow 0.18s, transform 0.13s;
      box-shadow: 0 2px 18px #ffe3d4bb, 0 1.5px 8px 0 #0000000d;
      min-height: 146px;
    }
    .dashboard-card:hover { box-shadow: 0 5px 28px #f9e3c7, 0 5px 22px #ffeadb; transform: translateY(-2px) scale(1.015);}
    .dashboard-title { font-weight: 700; color: #41507e; font-size: 1.12rem; letter-spacing: -1px;}
    .dashboard-stat { font-size: 2.13rem; font-weight: 900; letter-spacing: -1.4px;}
    .dashboard-icon { font-size: 2.22rem; vertical-align: middle;}
    .card-header { background: #fff9ec; font-size: 1.08rem; font-weight: 700; color: #ff9800; border-radius: 13px 13px 0 0; border-bottom: 2px solid #ffe1a9;}
    .card-shadow { box-shadow: 0 0 8px #fbe5c0, 0 1.5px 9px #f8eedf80;}
    .section-title {
      margin: 2.1rem 0 1.08rem 0;
      font-weight: 800; color: #e19100; font-size: 1.19rem; letter-spacing: -1px;
      display: flex; align-items: center; gap: 7px;
    }
    .recent-list li { display:flex;justify-content:space-between;align-items:center;}
    .pop-post-title { font-weight: 700; color: #333; text-decoration: none; font-size: 1.02rem;}
    .pop-post-title:hover { color: #ff9800; }
    /* 차트 카드 안쪽 여백 및 반응형 */
    .chart-card { padding: 2.2rem 2rem 1.2rem 2rem !important; }
    @media (max-width: 1200px) { .dashboard-container { max-width: 98vw; } }
    @media (max-width: 991px) {
      .dashboard-card, .card-shadow { margin-bottom: 1rem; }
      .notice-emph { margin-bottom: 1rem; }
      .chart-card { padding: 1.2rem 1rem 1rem 1rem !important; }
    }
    @media (max-width: 768px) {
      .dashboard-title { font-size: 1rem;}
      .dashboard-stat { font-size: 1.38rem;}
      .dashboard-card, .card-shadow {margin-bottom: 1.07rem;}
      .notice-list-top { padding: 0.81rem 0.65rem; }
      .section-title { font-size: 1rem;}
    }
    

/* Top 5 테이블 별도 강조 스타일 */
.poppost-section {
  border-radius: 20px;
  box-shadow: 0 3px 22px #ffe8b573, 0 1px 7px #ffe0b044;
  border: 1.7px solid #fff1c5;
}
.poppost-table th, .poppost-table td {
  vertical-align: middle;
  border-top: none;
  border-bottom: 1.4px solid #fff4e2;
  color: #443017;
  background: none;
  font-size: 1.08em;
  white-space: nowrap;
  letter-spacing: 0.3px;
  padding: 0.74em 0.8em;
}
.poppost-table thead th {
  background: #fff7e2 !important;
  color: #e19100;
  font-weight: 800;
  border-bottom: 2px solid #ffe1a9;
  font-size: 1.07em;
}
.pop-rank .rank-badge {
  display: inline-block;
  min-width: 33px;
  padding: 6px 0 4px 0;
  border-radius: 13px;
  font-weight: 800;
  font-size: 1.13em;
  color: #fff;
  background: #ffc93c;
  box-shadow: 0 2px 10px #ffe7a151;
  /* 순위별 색상 */
}
.rank-1 { background: linear-gradient(90deg,#ffba08 60%,#ff9800 100%);}
.rank-2 { background: linear-gradient(90deg,#e0e0e0 60%,#bdbdbd 100%);}
.rank-3 { background: linear-gradient(90deg,#e19c7e 60%,#ff9d76 100%);}
.rank-4, .rank-5 { background: #b2bec3; color: #fff; }
.pop-cat-badge {
  background: #ffe8b1;
  color: #d68810;
  border-radius: 10px;
  font-size: 1em;
  font-weight: 600;
  padding: 5px 15px;
  border: 1.1px solid #ffd082;
  box-shadow: 0 2px 7px #ffe7a1b2;
}
.pop-title-cell {
  max-width: 290px;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}
.pop-post-title {
  color: #383430; font-weight: 700;
  text-decoration: none;
  border-bottom: 1.7px dotted #ffd99840;
  transition: color 0.17s, border-bottom 0.17s;
  background: none;
  font-size: 1.08em;
}
.pop-post-title:hover, .pop-post-title:focus {
  color: #ff9800 !important;
  border-bottom: 2px solid #ff9800;
  background: #fff3e0;
}
.pop-nick {
  color: #a58d4b;
  font-weight: 600;
}
@media (max-width: 991px) {
  .poppost-section { margin-bottom: 1.1rem;}
  .poppost-table th, .poppost-table td { font-size: 1em;}
}
@media (max-width: 768px) {
  .poppost-table th, .poppost-table td { font-size: 0.93em; padding: 0.5em 0.4em;}
  .poppost-table .pop-title-cell { max-width: 110px;}
}
    
    
    
  </style>
</head>
<body>
<div class="dashboard-container container">

  <!-- 빠른 관리 메뉴 -->
  <div class="dashboard-quick-links">
    <button class="btn btn-outline-primary quick-link-btn content-load-btn" data-url="${pageContext.request.contextPath}/admin/memberlist"><i class="bi bi-people"></i> 회원관리</button>
    <button class="btn btn-outline-warning quick-link-btn content-load-btn" data-url="${pageContext.request.contextPath}/admin/postlist"><i class="bi bi-file-earmark-text"></i> 게시글관리</button>
    <button class="btn btn-outline-danger quick-link-btn content-load-btn" data-url="${pageContext.request.contextPath}/admin/reportlist"><i class="bi bi-flag"></i> 신고관리</button>
    <button class="btn btn-outline-success quick-link-btn content-load-btn" data-url="${pageContext.request.contextPath}/admin/noticelist"><i class="bi bi-megaphone"></i> 공지관리</button>
  </div>

  <!-- ⭐️ 공지사항 최상단 강조 영역 (3줄만, 최신순) -->
  <div class="notice-emph">
    <div class="notice-list-top">
      <div class="d-flex align-items-center mb-1">
        <i class="bi bi-megaphone-fill text-warning fs-3 me-2"></i>
        <span class="fs-5 fw-bold text-dark">공지사항 (최신 3건)</span>
      </div>
      <ul class="list-unstyled mb-1">
        <c:forEach var="notice" items="${adminNotices}" varStatus="loop">
          <c:if test="${loop.index < 3}">
            <li class="mb-1">
              <a class="notice-title" href="${pageContext.request.contextPath}/admin/noticedetail?noticeId=${notice.noticeId}" title="${notice.noticeTitle}">
                ${notice.noticeTitle}
              </a>
              <span class="notice-date">${notice.createAt}</span>
            </li>
          </c:if>
        </c:forEach>
        <c:if test="${empty adminNotices}">
          <li class="text-muted text-center">공지사항이 없습니다.</li>
        </c:if>
      </ul>
    </div>
  </div>

  <!-- 통계/요약 카드 (회원/게시글/신고/차트) -->
  <div class="row g-3 mb-3">
    <div class="col-lg-3 col-6">
      <div class="card dashboard-card text-center">
        <div class="card-body">
          <div class="mb-1"><i class="bi bi-person-plus dashboard-icon text-success"></i></div>
          <div class="dashboard-title">신규 회원</div>
          <div class="dashboard-stat text-success">${todayNewMembers}</div>
        </div>
      </div>
    </div>
    <div class="col-lg-3 col-6">
      <div class="card dashboard-card text-center">
        <div class="card-body">
          <div class="mb-1"><i class="bi bi-people dashboard-icon text-primary"></i></div>
          <div class="dashboard-title">총 회원</div>
          <div class="dashboard-stat text-primary">
            ${totalMembers}
            <c:if test="${todayNewMembers > 0}">
              <span class="align-middle ms-2 text-success fs-6"><i class="bi bi-arrow-up-short"></i>+${todayNewMembers}</span>
            </c:if>
          </div>
        </div>
      </div>
    </div>
    <div class="col-lg-3 col-6">
      <div class="card dashboard-card text-center">
        <div class="card-body">
          <div class="mb-1"><i class="bi bi-file-earmark-text dashboard-icon text-info"></i></div>
          <div class="dashboard-title">총 게시글</div>
          <div class="dashboard-stat text-info">
            ${totalPosts}
            <c:if test="${todayNewPosts > 0}">
              <span class="align-middle ms-2 text-success fs-6"><i class="bi bi-arrow-up-short"></i>+${todayNewPosts}</span>
            </c:if>
          </div>
        </div>
      </div>
    </div>
    <div class="col-lg-3 col-6">
      <div class="card dashboard-card text-center">
        <div class="card-body">
          <div class="mb-1"><i class="bi bi-flag dashboard-icon text-danger"></i></div>
          <div class="dashboard-title">미처리 시설신고</div>
          <div class="dashboard-stat text-danger">
            <c:choose>
              <c:when test="${not empty unreadList}">${fn:length(unreadList)}</c:when>
              <c:otherwise>0</c:otherwise>
            </c:choose>
          </div>
        </div>
      </div>
    </div>
  </div>

  <!-- 차트/그래프 영역 -->
  <div class="row g-3 mb-3">
    <!-- 카테고리별 게시글수 -->
    <div class="col-12 col-lg-6 mb-3 mb-lg-0">
      <div class="card card-shadow chart-card h-100">
        <div class="card-header"><i class="bi bi-bar-chart text-primary"></i> 카테고리별 게시글 수</div>
        <canvas id="categoryBarChart" height="220"></canvas>
      </div>
    </div>
    <!-- 월별 가입자수 -->
    <div class="col-12 col-lg-6">
      <div class="card card-shadow chart-card h-100">
        <div class="card-header"><i class="bi bi-graph-up-arrow text-success"></i> 월별 가입자 추이</div>
        <canvas id="memberLineChart" height="220"></canvas>
      </div>
    </div>
    <!-- 동네별 회원 수 -->
    <div class="col-12 mt-2">
      <div class="card card-shadow chart-card h-100">
        <div class="card-header"><i class="bi bi-house-door-fill text-danger"></i> 회원이 많은 동네</div>
        <canvas id="dongMemberBarChart" height="300"></canvas>
      </div>
    </div>
  </div>

  <!-- 인기게시글(Top5) -->
  <div class="section-title"><i class="bi bi-star-fill text-warning"></i> 오늘의 인기 게시글 Top 5</div>
<div class="card card-shadow mb-4 poppost-section">
  <div class="table-responsive">
    <table class="table table-sm align-middle mb-0 text-center poppost-table">
      <thead class="table-light">
        <tr>
          <th style="width:60px;">순위</th>
          <th style="width:110px;">카테고리</th>
          <th style="min-width:220px;">제목</th>
          <th style="width:100px;">작성자</th>
          <th style="width:70px;"><i class="bi bi-eye"></i></th>
          <th style="width:70px;"><i class="bi bi-hand-thumbs-up"></i></th>
          <th style="width:70px;"><i class="bi bi-chat-dots"></i></th>
        </tr>
      </thead>
      <tbody>
        <c:forEach var="post" items="${topPosts}" varStatus="loop">
          <c:if test="${loop.index < 5}">
            <tr>
              <td class="fw-bold pop-rank"><span class="rank-badge rank-${loop.index + 1}">${loop.index + 1}</span></td>
              <td>
                <span class="badge bg-gradient pop-cat-badge">${post.categoryName}</span>
              </td>
              <td class="text-start pop-title-cell">
                <a href="${pageContext.request.contextPath}/admin/postdetail?postId=${post.postId}"
                   class="pop-post-title content-load-btn"
                   data-url="${pageContext.request.contextPath}/admin/postdetail?postId=${post.postId}"
                   title="${post.postTitle}">${post.postTitle}</a>
              </td>
              <td class="pop-nick">${post.nickname}</td>
              <td><span class="text-secondary">${post.viewCount}</span></td>
              <td><span class="text-danger fw-bold"><i class="bi bi-heart-fill"></i> ${post.likeCount}</span></td>
              <td><span class="text-info fw-bold">${post.replyCount}</span></td>
            </tr>
          </c:if>
        </c:forEach>
        <c:if test="${empty topPosts}">
          <tr><td colspan="7" class="text-muted">데이터 없음</td></tr>
        </c:if>
      </tbody>
    </table>
  </div>
</div>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script>
  // AJAX 페이지 교체
  $(function () {
    $(".content-load-btn").on("click", function () {
      const url = $(this).data("url");
      if (url) $("#content").load(url);
    });
  });

  // 📊 차트 (카테고리별/월별/동별)
  document.addEventListener("DOMContentLoaded", function () {
    // 카테고리별
    const catLabels = [
      <c:forEach var="item" items="${categoryStats}" varStatus="loop">
        '${item.CATEGORYNAME}'<c:if test="${!loop.last}">,</c:if>
      </c:forEach>
    ];
    const catCounts = [
      <c:forEach var="item" items="${categoryStats}" varStatus="loop">
        ${item.POSTCOUNT}<c:if test="${!loop.last}">,</c:if>
      </c:forEach>
    ];
    new Chart(document.getElementById('categoryBarChart'), {
      type: 'bar',
      data: {
        labels: catLabels,
        datasets: [{
          label: '게시글 수',
          data: catCounts,
          backgroundColor: 'rgba(54, 162, 235, 0.65)',
          borderRadius: 10,
          barThickness: 32
        }]
      },
      options: {
        responsive: true,
        plugins: { legend: { display: false }},
        scales: { y: { beginAtZero: true }}
      }
    });

    // 월별 가입자 추이
    const monthLabels = [
      <c:forEach var="item" items="${monthStats}" varStatus="loop">
        '${item.month}'<c:if test="${!loop.last}">,</c:if>
      </c:forEach>
    ];
    const memberCounts = [
      <c:forEach var="item" items="${monthStats}" varStatus="loop">
        ${item.count}<c:if test="${!loop.last}">,</c:if>
      </c:forEach>
    ];
    new Chart(document.getElementById('memberLineChart'), {
      type: 'line',
      data: {
        labels: monthLabels,
        datasets: [{
          label: '월별 가입자',
          data: memberCounts,
          fill: true,
          tension: 0.37,
          borderColor: 'rgba(0,150,100,0.6)',
          backgroundColor: 'rgba(80, 210, 150, 0.13)',
          pointBackgroundColor: 'rgba(0,150,100,1)'
        }]
      },
      options: {
        responsive: true,
        plugins: { legend: { display: false }},
        scales: { y: { beginAtZero: true }}
      }
    });
    

    // 동네별 회원 수
    const dongLabels = [
      <c:forEach var="item" items="${dongStats}" varStatus="loop">
        '${item.DONG_NAME}'<c:if test="${!loop.last}">,</c:if>
      </c:forEach>
    ];
    const dongCounts = [
      <c:forEach var="item" items="${dongStats}" varStatus="loop">
        ${item.COUNT}<c:if test="${!loop.last}">,</c:if>
      </c:forEach>
    ];
    const palette = [
      '#3b82f6', '#10b981', '#f59e42', '#f43f5e', '#6366f1',
      '#fbbf24', '#22d3ee', '#c026d3', '#facc15', '#ffa07a'
    ];
    function shuffle(array) {
      for (let i = array.length - 1; i > 0; i--) {
        const j = Math.floor(Math.random() * (i + 1));
        [array[i], array[j]] = [array[j], array[i]];
      }
      return array;
    }
    const randomColors = shuffle(palette).slice(0, dongCounts.length);

    new Chart(document.getElementById('dongMemberBarChart'), {
      type: 'bar',
      data: {
        labels: dongLabels,
        datasets: [{
          label: '동별 회원 수',
          data: dongCounts,
          backgroundColor: randomColors,
          borderWidth: 2,
          borderColor: 'rgba(30, 30, 30, 0.13)',
          borderRadius: 14,
          barThickness: 28
        }]
      },
      plugins: [ChartDataLabels],
      options: {
        responsive: true,
        plugins: {
          legend: { display: false },
          title: {
            display: true,
            text: '동별 회원 수 Top10',
            font: { size: 20, weight: 'bold' }
          },
          tooltip: {
            callbacks: {
              label: function(context) {
                return `회원수: ${context.parsed.y}명`;
              }
            }
          },
          datalabels: {
            anchor: 'end',
            align: 'top',
            font: { weight: 'bold', size: 14 },
            color: '#283747',
            formatter: function(value) { return value + '명'; }
          }
        },
        scales: {
          y: {
            beginAtZero: true,
            grid: { color: '#eee' },
            ticks: { font: { size: 14, weight: 'bold' } }
          },
          x: {
            ticks: { font: { size: 14 } }
          }
        },
        animation: {
          duration: 1200,
          easing: 'easeOutBounce'
        }
      }
    });
    
    
  });
</script>
</body>
</html>
