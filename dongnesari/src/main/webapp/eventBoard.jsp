<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<c:set var="contextPath" value="${pageContext.request.contextPath}" />

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>이벤트 게시판 - 테스트</title>
<link rel="icon" href="${pageContext.request.contextPath}/resources/images/default/동네사리.png" type="image/png">
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">
<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/footer.css">
<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/header.css">
<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/genBoard.css">

<!-- 이벤트 게시판 전용 CSS -->
<style>
/* 뷰 전환 버튼 */
.view-controls {
    display: flex;
    align-items: center;
    gap: 12px;
    margin-bottom: 20px;
    flex-wrap: wrap;
}

.view-toggle {
    display: flex;
    background: #f8f9fa;
    border-radius: 8px;
    overflow: hidden;
    border: 1px solid #dee2e6;
}

.view-toggle button {
    padding: 8px 16px;
    border: none;
    background: transparent;
    color: #6c757d;
    cursor: pointer;
    font-size: 14px;
    transition: all 0.2s ease;
}

.view-toggle button.active {
    background: #ff6f0f;
    color: white;
}

.view-toggle button:hover:not(.active) {
    background: #e9ecef;
}

/* 필터 버튼들 */
.filter-buttons {
    display: flex;
    gap: 8px;
    flex-wrap: wrap;
}

.filter-btn {
    padding: 6px 12px;
    border: 1px solid #dee2e6;
    background: white;
    color: #6c757d;
    border-radius: 16px;
    font-size: 13px;
    cursor: pointer;
    transition: all 0.2s ease;
}

.filter-btn.active {
    background: #ff6f0f;
    color: white;
    border-color: #ff6f0f;
}

.filter-btn:hover:not(.active) {
    background: #f8f9fa;
}

/* 이벤트 카드 그리드 */
.event-grid {
    display: grid;
    grid-template-columns: repeat(auto-fill, minmax(300px, 1fr));
    gap: 20px;
    margin-top: 20px;
}

/* 이벤트 카드 */
.event-card {
    background: white;
    border-radius: 12px;
    overflow: hidden;
    box-shadow: 0 2px 8px rgba(0,0,0,0.1);
    transition: all 0.3s ease;
    cursor: pointer;
    border: 1px solid #f0f0f0;
}

.event-card:hover {
    transform: translateY(-4px);
    box-shadow: 0 8px 25px rgba(0,0,0,0.15);
    border-color: #ff6f0f;
}

/* 카드 썸네일 */
.event-thumbnail {
    width: 100%;
    height: 180px;
    background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
    position: relative;
    display: flex;
    align-items: center;
    justify-content: center;
    color: white;
    font-size: 48px;
}

.event-thumbnail.festival {
    background: linear-gradient(135deg, #ff9a9e 0%, #fecfef 100%);
}

.event-thumbnail.concert {
    background: linear-gradient(135deg, #a8edea 0%, #fed6e3 100%);
}

.event-thumbnail.market {
    background: linear-gradient(135deg, #ffecd2 0%, #fcb69f 100%);
}

.event-thumbnail.sports {
    background: linear-gradient(135deg, #a8edea 0%, #fed6e3 100%);
}

.event-thumbnail img {
    width: 100%;
    height: 100%;
    object-fit: cover;
}

/* 상태 배지 */
.event-status {
    position: absolute;
    top: 12px;
    right: 12px;
    padding: 4px 8px;
    border-radius: 12px;
    font-size: 11px;
    font-weight: 600;
    text-transform: uppercase;
}

.status-ongoing {
    background: #28a745;
    color: white;
}

.status-upcoming {
    background: #007bff;
    color: white;
}

.status-ended {
    background: #6c757d;
    color: white;
}

/* 카드 내용 */
.event-content {
    padding: 20px;
}

.event-title {
    font-size: 18px;
    font-weight: 600;
    color: #333;
    margin-bottom: 8px;
    line-height: 1.3;
    overflow: hidden;
    display: -webkit-box;
    -webkit-line-clamp: 2;
    -webkit-box-orient: vertical;
}

.event-date {
    display: flex;
    align-items: center;
    gap: 8px;
    color: #666;
    font-size: 14px;
    margin-bottom: 8px;
}

.event-location {
    display: flex;
    align-items: center;
    gap: 8px;
    color: #666;
    font-size: 14px;
    margin-bottom: 12px;
}

.event-stats {
    display: flex;
    justify-content: space-between;
    align-items: center;
    padding-top: 12px;
    border-top: 1px solid #f1f3f4;
}

.event-participants {
    display: flex;
    align-items: center;
    gap: 4px;
    color: #666;
    font-size: 13px;
}

.event-meta {
    display: flex;
    gap: 12px;
    font-size: 12px;
    color: #999;
}

/* 캘린더 뷰 (숨김 상태) */
.calendar-view {
    display: none;
    grid-template-columns: 1fr 300px;
    gap: 20px;
    margin-top: 20px;
}

.calendar-container {
    background: white;
    border-radius: 12px;
    padding: 20px;
    box-shadow: 0 2px 8px rgba(0,0,0,0.1);
}

.event-list-sidebar {
    background: white;
    border-radius: 12px;
    padding: 20px;
    box-shadow: 0 2px 8px rgba(0,0,0,0.1);
}

/* 반응형 */
@media (max-width: 768px) {
    .event-grid {
        grid-template-columns: 1fr;
        gap: 16px;
    }
    
    .view-controls {
        flex-direction: column;
        align-items: stretch;
    }
    
    .view-toggle {
        justify-content: center;
    }
    
    .calendar-view {
        grid-template-columns: 1fr;
    }
    
    .event-thumbnail {
        height: 160px;
    }
}
</style>

<script>
// 뷰 전환
function toggleView(viewType) {
    const cardView = document.querySelector('.event-grid');
    const calendarView = document.querySelector('.calendar-view');
    const cardBtn = document.querySelector('[data-view="card"]');
    const calendarBtn = document.querySelector('[data-view="calendar"]');
    
    if (viewType === 'card') {
        cardView.style.display = 'grid';
        calendarView.style.display = 'none';
        cardBtn.classList.add('active');
        calendarBtn.classList.remove('active');
    } else {
        cardView.style.display = 'none';
        calendarView.style.display = 'grid';
        cardBtn.classList.remove('active');
        calendarBtn.classList.add('active');
    }
}

// 필터링
function filterEvents(status) {
    const buttons = document.querySelectorAll('.filter-btn');
    buttons.forEach(btn => btn.classList.remove('active'));
    event.target.classList.add('active');
    
    console.log('Filter by:', status);
}

// 이벤트 카드 클릭
function goToEventDetail(postId) {
    alert('이벤트 상세보기: ' + postId);
}
</script>

</head>
<body>

<jsp:include page="/WEB-INF/views/board/header.jsp" />

<!-- 검색 영역 -->
<div class="search-container">
    <div class="search-input-wrapper">
        <select id="search-type-select" class="search-type-select">
            <option value="all">전체</option>
            <option value="title">제목</option>
            <option value="writer">작성자</option>
            <option value="content">내용</option>
        </select>
        <input type="text" 
               id="searchInput" 
               class="search-input" 
               placeholder="이벤트를 검색해주세요.">
        <button class="search-button">
            <svg viewBox="0 0 24 24">
                <path d="M21 21L16.514 16.506M19 10.5C19 15.194 15.194 19 10.5 19S2 15.194 2 10.5 5.806 2 10.5 2 19 5.806 19 10.5Z" stroke="currentColor" stroke-width="2" stroke-linecap="round" fill="none"/>
            </svg>
        </button>
    </div>
</div>

<div class="main-container">
    <!-- 브레드크럼 -->
    <div class="breadcrumb">
        <a href="${contextPath}/main/home">홈</a> > 
        <a href="#">이벤트 게시판</a>
    </div>
    
    <!-- 페이지 타이틀 -->
    <h1 class="page-title">🎉 이벤트 게시판</h1>
    
    <div class="content-layout">
        <!-- 사이드바 -->
        <div class="sidebar">
            <div class="sidebar-section">
                <h3 class="sidebar-title">카테고리</h3>
                <ul class="category-list">
                    <li class="category-item">
                        <a href="#" class="category-link active">전체</a>
                    </li>
                    <li class="category-item">
                        <a href="#" class="category-link">축제</a>
                    </li>
                    <li class="category-item">
                        <a href="#" class="category-link">공연</a>
                    </li>
                    <li class="category-item">
                        <a href="#" class="category-link">전시</a>
                    </li>
                    <li class="category-item">
                        <a href="#" class="category-link">체험</a>
                    </li>
                </ul>
            </div>
        </div>

        <!-- 메인 컨텐츠 -->
        <div class="main-content">
            <!-- 컨테이너 헤더 -->
            <div class="container">
                <div class="container-header">
                    <h2>🎪 이벤트 게시판</h2>
                    <button class="write-button">
                        ✨ 이벤트 등록
                    </button>
                </div>
                
                <!-- 뷰 컨트롤 -->
                <div style="padding: 0 30px;">
                    <div class="view-controls">
                        <div class="view-toggle">
                            <button data-view="card" class="active" onclick="toggleView('card')">
                                <i class="fas fa-th-large"></i> 카드뷰
                            </button>
                            <button data-view="calendar" onclick="toggleView('calendar')">
                                <i class="fas fa-calendar"></i> 캘린더
                            </button>
                        </div>
                        
                        <div class="filter-buttons">
                            <button class="filter-btn active" onclick="filterEvents('all')">전체</button>
                            <button class="filter-btn" onclick="filterEvents('ongoing')">진행중</button>
                            <button class="filter-btn" onclick="filterEvents('upcoming')">예정</button>
                            <button class="filter-btn" onclick="filterEvents('ended')">종료</button>
                        </div>
                    </div>
                </div>

                <!-- 이벤트 카드 그리드 - 더미 데이터 -->
                <div style="padding: 20px 30px 30px;">
                    <div class="event-grid">
                        <!-- 이벤트 카드 1 -->
                        <div class="event-card" onclick="goToEventDetail('1')">
                            <div class="event-thumbnail festival">
                                <span class="event-status status-ongoing">진행중</span>
                                🎪
                            </div>
                            <div class="event-content">
                                <h3 class="event-title">동네 여름축제 2025</h3>
                                <div class="event-date">
                                    <i class="fas fa-calendar-alt"></i>
                                    <span>2025.07.05 - 07.07</span>
                                </div>
                                <div class="event-location">
                                    <i class="fas fa-map-marker-alt"></i>
                                    <span>중앙공원 야외무대</span>
                                </div>
                                <div class="event-stats">
                                    <div class="event-participants">
                                        <i class="fas fa-users"></i>
                                        <span>128명 관심</span>
                                    </div>
                                    <div class="event-meta">
                                        <span><i class="fas fa-eye"></i> 1,245</span>
                                        <span><i class="fas fa-comment"></i> 32</span>
                                    </div>
                                </div>
                            </div>
                        </div>

                        <!-- 이벤트 카드 2 -->
                        <div class="event-card" onclick="goToEventDetail('2')">
                            <div class="event-thumbnail concert">
                                <span class="event-status status-upcoming">예정</span>
                                🎵
                            </div>
                            <div class="event-content">
                                <h3 class="event-title">클래식 콘서트 - 여름밤의 세레나데</h3>
                                <div class="event-date">
                                    <i class="fas fa-calendar-alt"></i>
                                    <span>2025.07.15 19:30</span>
                                </div>
                                <div class="event-location">
                                    <i class="fas fa-map-marker-alt"></i>
                                    <span>문화센터 대공연장</span>
                                </div>
                                <div class="event-stats">
                                    <div class="event-participants">
                                        <i class="fas fa-users"></i>
                                        <span>89명 관심</span>
                                    </div>
                                    <div class="event-meta">
                                        <span><i class="fas fa-eye"></i> 567</span>
                                        <span><i class="fas fa-comment"></i> 18</span>
                                    </div>
                                </div>
                            </div>
                        </div>

                        <!-- 이벤트 카드 3 -->
                        <div class="event-card" onclick="goToEventDetail('3')">
                            <div class="event-thumbnail market">
                                <span class="event-status status-ongoing">진행중</span>
                                🛍️
                            </div>
                            <div class="event-content">
                                <h3 class="event-title">동네 벼룩시장 - 알뜰 장터</h3>
                                <div class="event-date">
                                    <i class="fas fa-calendar-alt"></i>
                                    <span>2025.07.02 - 07.04</span>
                                </div>
                                <div class="event-location">
                                    <i class="fas fa-map-marker-alt"></i>
                                    <span>주민센터 앞 광장</span>
                                </div>
                                <div class="event-stats">
                                    <div class="event-participants">
                                        <i class="fas fa-users"></i>
                                        <span>203명 관심</span>
                                    </div>
                                    <div class="event-meta">
                                        <span><i class="fas fa-eye"></i> 892</span>
                                        <span><i class="fas fa-comment"></i> 45</span>
                                    </div>
                                </div>
                            </div>
                        </div>

                        <!-- 이벤트 카드 4 -->
                        <div class="event-card" onclick="goToEventDetail('4')">
                            <div class="event-thumbnail sports">
                                <span class="event-status status-ended">종료</span>
                                ⚽
                            </div>
                            <div class="event-content">
                                <h3 class="event-title">동네 축구대회 2025</h3>
                                <div class="event-date">
                                    <i class="fas fa-calendar-alt"></i>
                                    <span>2025.06.28 - 06.30</span>
                                </div>
                                <div class="event-location">
                                    <i class="fas fa-map-marker-alt"></i>
                                    <span>동네 체육관</span>
                                </div>
                                <div class="event-stats">
                                    <div class="event-participants">
                                        <i class="fas fa-users"></i>
                                        <span>156명 참여</span>
                                    </div>
                                    <div class="event-meta">
                                        <span><i class="fas fa-eye"></i> 1,034</span>
                                        <span><i class="fas fa-comment"></i> 67</span>
                                    </div>
                                </div>
                            </div>
                        </div>

                        <!-- 이벤트 카드 5 -->
                        <div class="event-card" onclick="goToEventDetail('5')">
                            <div class="event-thumbnail">
                                <span class="event-status status-upcoming">예정</span>
                                🎨
                            </div>
                            <div class="event-content">
                                <h3 class="event-title">주민 미술 전시회 - 우리 동네 작가들</h3>
                                <div class="event-date">
                                    <i class="fas fa-calendar-alt"></i>
                                    <span>2025.07.20 - 08.20</span>
                                </div>
                                <div class="event-location">
                                    <i class="fas fa-map-marker-alt"></i>
                                    <span>동네 갤러리</span>
                                </div>
                                <div class="event-stats">
                                    <div class="event-participants">
                                        <i class="fas fa-users"></i>
                                        <span>45명 관심</span>
                                    </div>
                                    <div class="event-meta">
                                        <span><i class="fas fa-eye"></i> 234</span>
                                        <span><i class="fas fa-comment"></i> 8</span>
                                    </div>
                                </div>
                            </div>
                        </div>

                        <!-- 이벤트 카드 6 -->
                        <div class="event-card" onclick="goToEventDetail('6')">
                            <div class="event-thumbnail festival">
                                <span class="event-status status-upcoming">예정</span>
                                🍕
                            </div>
                            <div class="event-content">
                                <h3 class="event-title">동네 맛집 페스티벌</h3>
                                <div class="event-date">
                                    <i class="fas fa-calendar-alt"></i>
                                    <span>2025.08.10 - 08.12</span>
                                </div>
                                <div class="event-location">
                                    <i class="fas fa-map-marker-alt"></i>
                                    <span>상점가 일대</span>
                                </div>
                                <div class="event-stats">
                                    <div class="event-participants">
                                        <i class="fas fa-users"></i>
                                        <span>312명 관심</span>
                                    </div>
                                    <div class="event-meta">
                                        <span><i class="fas fa-eye"></i> 1,567</span>
                                        <span><i class="fas fa-comment"></i> 89</span>
                                    </div>
                                </div>
                            </div>
                        </div>
                    </div>
                    
                    <!-- 캘린더 뷰 (숨김) -->
                    <div class="calendar-view">
                        <div class="calendar-container">
                            <h4>📅 2025년 7월</h4>
                            <p style="text-align: center; color: #666; margin-top: 40px;">캘린더 뷰는 준비중입니다...</p>
                        </div>
                        <div class="event-list-sidebar">
                            <h4>📋 이번 달 이벤트</h4>
                            <div style="margin-top: 20px;">
                                <div style="padding: 10px; border-left: 3px solid #ff6f0f; margin-bottom: 10px;">
                                    <strong>7/5-7/7</strong><br>
                                    여름축제 2025
                                </div>
                                <div style="padding: 10px; border-left: 3px solid #007bff; margin-bottom: 10px;">
                                    <strong>7/15</strong><br>
                                    클래식 콘서트
                                </div>
                                <div style="padding: 10px; border-left: 3px solid #28a745; margin-bottom: 10px;">
                                    <strong>7/20-8/20</strong><br>
                                    미술 전시회
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>
</div>

<jsp:include page="/WEB-INF/views/common/footer.jsp" />

</body>
</html>