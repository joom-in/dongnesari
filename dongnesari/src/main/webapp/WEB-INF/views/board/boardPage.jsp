<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.Set" %>  <!-- ✅ 이 줄 추가! -->
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<c:set var="contextPath" value="${pageContext.request.contextPath}" />

<!-- 체크박스 부분 - URL 파라미터에 따라 상태 결정 -->
<%
String onlyNeighborParam = request.getParameter("only_neighbor");
String boardName = request.getParameter("board_name");

boolean isNeighborChecked = true; // 기본값은 true

//🔥 소식 게시판인 경우 기본값을 false로
if ("소식".equals(boardName)) {
 isNeighborChecked = false; // 소식 게시판은 기본값 false
}

if (onlyNeighborParam != null) {
    isNeighborChecked = Boolean.parseBoolean(onlyNeighborParam);
}

com.dongnesari.comm.member.dto.SessionDTO sessionUser =
(com.dongnesari.comm.member.dto.SessionDTO) session.getAttribute("login_data");

Set<String> neighborSet = sessionUser != null ? sessionUser.getNeighborSet() : null;

%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>${board_page.generalBoardDTO.boardName} 게시판</title>
<link rel="icon" href="${pageContext.request.contextPath}/resources/images/default/동네사리.png" type="image/png">
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">
<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/footer.css">
<link rel="stylesheet" href="<%=request.getContextPath()%>/resources/css/header.css">
<link rel="stylesheet" href="<%=request.getContextPath()%>/resources/css/genBoard.css">

<!-- 소식 게시판 전용 스타일 추가 -->
<style>
.event-grid {
    display: grid;
    grid-template-columns: repeat(auto-fill, minmax(300px, 1fr));
    gap: 20px;
    margin-top: 20px;
}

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

/* 카테고리 span태그 스타일 */
.event-status {
    position: absolute;
    top: 12px;
    right: 12px;
    padding: 4px 8px;
    border-radius: 12px;
    font-size: 11px;
    font-weight: 600;
    color: white;
}

/* 게시판 카테고리별 색상 */
.event-status.category-행사 {
    background: #e11d48; /* 초록 #059669 아니면 빨강  #e11d48 */
}

.event-status.category-소식 {
    background: #0ea5e9; /* 파랑 */
}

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

.event-author {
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

.event-stats-left {
    display: flex;
    gap: 12px;
    font-size: 12px;
    color: #999;
}

.event-stats-right {
    display: flex;
    gap: 8px;
    font-size: 12px;
    color: #999;
}


/* 동네 태그 스타일 */
.district-tag {
    display: inline-block;
    padding: 2px 8px;
    background: #f1f8e9;
    color: #558b2f;
    border: 1px solid #c8e6c9;
    border-radius: 12px;
    font-size: 11px;
    font-weight: 500;
    margin-left: 4px;
}

/* 이벤트 카드의 동네 정보 */
.event-location {
    display: flex;
    align-items: center;
    gap: 8px;
    color: #666;
    font-size: 14px;
    margin-bottom: 8px;
}

.event-location i {
    color: #558b2f;
}

/* 카테고리 태그와 구별 */
.category-tag {
    background: #e3f2fd;
    color: #1976d2;
    border: 1px solid #bbdefb;
}

.private-tag {
    background: #ffebee;
    color: #d32f2f;
    border: 1px solid #ffcdd2;
}

/* 태그들 간격 조정 */
.post-category > span {
    margin-right: 3px;
}

/* 🔥 필터 컨테이너 스타일 */
.filter-container {
  padding-top: 16px;
  display: flex;
  justify-content: center;
  align-items: center;
  width: 100%;
}


.filter-item {
    display: flex;
    align-items: center;
    gap: 10px;
}

/* 커스텀 체크박스 스타일 */
.styled-checkbox {
    position: relative;
    width: 18px;
    height: 18px;
    appearance: none;
    border: 2px solid #d1d5db;
    border-radius: 4px;
    background: white;
    cursor: pointer;
    transition: all 0.2s ease;
}

.styled-checkbox:checked {
    background: linear-gradient(135deg, #ff6f0f 0%, #ff8533 100%);
    border-color: #ff6f0f;
}

.styled-checkbox:checked::after {
    content: '✓';
    position: absolute;
    top: 50%;
    left: 50%;
    transform: translate(-50%, -50%);
    color: white;
    font-size: 12px;
    font-weight: bold;
}

.styled-checkbox:focus {
    outline: none;
    box-shadow: 0 0 0 3px rgba(255, 111, 15, 0.1);
}

.styled-checkbox:hover {
    border-color: #ff6f0f;
}

.filter-label {
    display: flex;
    align-items: center;
    gap: 8px;
    font-size: 14px;
    color: #495057;
    cursor: pointer;
    user-select: none;
    font-weight: 500;
    transition: color 0.2s ease;
}

.filter-label:hover {
    color: #343a40;
}

.filter-label i {
    color: #ff6f0f;
    font-size: 13px;
}

/* 체크박스 애니메이션 */
@keyframes checkAnimation {
    0% {
        transform: translate(-50%, -50%) scale(0);
    }
    50% {
        transform: translate(-50%, -50%) scale(1.2);
    }
    100% {
        transform: translate(-50%, -50%) scale(1);
    }
}

.styled-checkbox:checked::after {
    animation: checkAnimation 0.2s ease;
}

.neighbor-minimal {
    margin-top: 5px;
    padding: 3px 20px;
    /* border-top: 1px solid #e9ecef; */
}

.neighbor-line {
    display: flex;
    align-items: center;
    justify-content: center;
    gap: 12px;
    flex-wrap: wrap;
}

/* .neighbor-dot {
    width: 8px;
    height: 8px;
    background: #ff6f0f;
    border-radius: 50%;
    flex-shrink: 0;
}

.neighbor-text {
    font-size: 13px;
    color: #6c757d;
    font-weight: 500;
    flex-shrink: 0;
} */

.neighbor-badges {
    display: grid; /* flex → grid로 변경 */
    grid-template-columns: repeat(4, 1fr); /* 4개씩 배치 */
    gap: 5px;
    justify-items: center; /* 중앙 정렬 */
}

.neighbor-badge {
    padding: 1px 8px;
    background: #fff;
    border: 1px solid #ff6f0f;
    color: #ff6f0f;
    border-radius: 12px;
    font-size: 14px;
    font-weight: 500;
    transition: all 0.2s ease;
    text-align: center; /* 텍스트 중앙 정렬 */
    min-width: 0; /* 그리드 오버플로우 방지 */
}

.neighbor-badge:hover {
    background: #ff6f0f;
    color: white;
}

/* 비활성화된 체크박스 스타일 */
.styled-checkbox:disabled {
    background: #f5f5f5;
    border-color: #ddd;
    cursor: not-allowed;
}

.filter-label.disabled {
    color: #999;
    cursor: not-allowed;
}

.filter-label.disabled:hover {
    color: #999;
}

/* 제목과 공지사항을 같은 줄에 배치 */
.title-notice-container {
    display: flex;
    align-items: center;
    gap: 20px;
    margin-bottom: 20px;
}

.page-title {
	margin-top: 10px;
    margin-right: 42px;
    flex-shrink: 0;
}

/* 공지사항 배너 스타일 */

.notice-banner-wrapper {
    display: flex;
    flex-direction: column;
    align-items: left; /* 배너 너비 제한 시 중앙 정렬 효과 */
    gap: 12px; /* 배너 사이 간격 */
    width: 100%;
}

.notice-banner {
    background: linear-gradient(135deg, #ff6f0f 0%, #ff8533 100%);
    border-radius: 8px;
    box-shadow: 0 2px 8px rgba(255, 111, 15, 0.2);
    animation: slideInDown 0.5s ease-out;
    cursor: pointer;
    transition: all 0.3s ease;
    width: 100%;      /* 👈 한 줄 전체 차지 */
    max-width: 800px; /* 👈 최대 폭은 제한 */
}

.notice-banner:hover {
    transform: translateY(-2px);
    box-shadow: 0 4px 15px rgba(255, 111, 15, 0.3);
}

.notice-content {
    display: flex;
    align-items: center;
    padding: 10px 16px;
    color: white;
    position: relative;
}

.notice-icon {
    font-size: 18px;
    margin-right: 12px;
    animation: pulse 2s infinite;
}

.notice-text {
    flex: 1;
    display: flex;
    align-items: center;
    gap: 8px;
}

.notice-label {
    background: rgba(255, 255, 255, 0.2);
    padding: 2px 8px;
    border-radius: 12px;
    font-size: 11px;
    font-weight: 600;
    text-transform: uppercase;
}

.notice-message {
    font-size: 13px;
    font-weight: 500;
    line-height: 1.4;
}

.notice-close {
    background: none;
    border: none;
    color: white;
    font-size: 14px;
    cursor: pointer;
    padding: 4px;
    border-radius: 50%;
    transition: background 0.2s ease;
    opacity: 0.8;
}

.notice-close:hover {
    background: rgba(255, 255, 255, 0.2);
    opacity: 1;
}

/* 애니메이션 */
@keyframes slideInDown {
    from {
        opacity: 0;
        transform: translateY(-20px);
    }
    to {
        opacity: 1;
        transform: translateY(0);
    }
}

@keyframes pulse {
    0%, 100% {
        transform: scale(1);
    }
    50% {
        transform: scale(1.1);
    }
}

/* 반응형 */
@media (max-width: 768px) {
    .title-notice-container {
        flex-direction: column;
        align-items: flex-start;
        gap: 15px;
    }
    
    .notice-banner {
        max-width: 100%;
        width: 100%;
    }
    
    .notice-content {
        padding: 8px 12px;
    }
    
    .notice-message {
        font-size: 12px;
    }
    
    .notice-icon {
        font-size: 14px;
        margin-right: 8px;
    }
}

/* 다중 공지사항을 위한 스타일 */
.notice-banner.urgent {
    background: linear-gradient(135deg, #e11d48 0%, #f43f5e 100%);
}

.notice-banner.info {
    background: linear-gradient(135deg, #0ea5e9 0%, #3b82f6 100%);
}

.notice-banner.success {
    background: linear-gradient(135deg, #059669 0%, #10b981 100%);
}

@media (max-width: 768px) {
    .neighbor-line {
        flex-direction: column;
        gap: 8px;
    }
    
    .neighbor-badges {
        justify-content: center;
    }
}
</style>

<script>
//🔥 체크박스 변경 시 자동으로 페이지 새로고침
document.addEventListener('DOMContentLoaded', function() {
    const checkbox = document.getElementById('neighbor-only');
    
    // 체크박스 상태 변경 이벤트 리스너
    checkbox.addEventListener('change', function() {
        console.log('체크박스 상태 변경:', this.checked);
        
        // 현재 URL에서 파라미터들 가져오기
        const urlParams = new URLSearchParams(window.location.search);
        const boardName = urlParams.get('board_name') || document.getElementById('hidden-board-name').value;
        const categoryName = urlParams.get('category_name') || document.getElementById('hidden-category-name').value;
        const keyword = urlParams.get('keyword');
        const type = urlParams.get('type');
        
        // 새로운 파라미터 구성
        const params = new URLSearchParams();
        params.append('board_name', boardName);
        
        if (categoryName && categoryName !== '') {
            params.append('category_name', categoryName);
        }
        
        if (keyword && keyword !== '') {
            params.append('type', type || 'all');
            params.append('keyword', keyword);
        }
        
        // 체크박스 상태 추가
        params.append('only_neighbor', this.checked);
        
        // 페이지는 1로 리셋
        params.append('page', '1');
        
        console.log('이동할 URL:', '${contextPath}/board/list?' + params.toString());
        
        // 페이지 이동
        window.location.href = '${contextPath}/board/list?' + params.toString();
    });
});

function performSearch() {
    const boardName = document.getElementById('hidden-board-name').value;
    const categoryName = document.getElementById('hidden-category-name').value;
    const searchType = document.getElementById('search-type-select').value;
    const keyword = document.getElementById('searchInput').value.trim();
    const neighbor = document.getElementById('neighbor-only').checked;  

    console.log('검색 실행 - 체크박스 상태:', neighbor);

    // 쿼리 파라미터 조합
    const params = new URLSearchParams();
    params.append('board_name', boardName);
    if (categoryName && categoryName !== '') {
        params.append('category_name', categoryName);
    }
    if (keyword) {
        params.append('type', searchType);
        params.append('keyword', keyword);
    }
    params.append('only_neighbor', neighbor);

    // 이동
    window.location.href = '${contextPath}/board/list?' + params.toString();
}

// 🔥 페이지네이션 함수 추가
function goToPage(pageNumber) {
    const urlParams = new URLSearchParams(window.location.search);
    const boardName = urlParams.get('board_name');
    const categoryName = urlParams.get('category_name');
    const keyword = urlParams.get('keyword');
    const type = urlParams.get('type');
    const onlyNeighbor = urlParams.get('only_neighbor') || 'true'; // 현재 URL의 상태 유지
    
    console.log('페이지 이동 - only_neighbor 상태:', onlyNeighbor, '페이지:', pageNumber);

    // 새로운 파라미터 구성
    const params = new URLSearchParams();
    params.append('board_name', boardName);
    
    if (categoryName && categoryName !== '') {
        params.append('category_name', categoryName);
    }
    
    if (keyword && keyword !== '') {
        params.append('type', type || 'all');
        params.append('keyword', keyword);
    }
    
    params.append('page', pageNumber);
    params.append('only_neighbor', onlyNeighbor);

    console.log('페이지 이동 URL:', '${contextPath}/board/list?' + params.toString());

    // 페이지 이동
    window.location.href = '${contextPath}/board/list?' + params.toString();
}

// 엔터키 검색
document.addEventListener('DOMContentLoaded', function() {
    const searchInput = document.getElementById('searchInput');
    if (searchInput) {
        searchInput.addEventListener('keypress', function(e) {
            if (e.key === 'Enter') {
                performSearch();
            }
        });
    }
});

//공지사항 클릭 이벤트
document.addEventListener('DOMContentLoaded', function () {
    const banners = document.querySelectorAll('.notice-banner');

    banners.forEach(function (banner) {
        banner.addEventListener('click', function (e) {
            // 닫기 버튼 클릭한 경우는 무시
            if (e.target.closest('.notice-close')) {
                return;
            }

            const noticeId = banner.dataset.id;
            if (noticeId) {
                window.location.href = `/dongnesari/board/notice?notice_id=\${noticeId}`;
            }
        });
    });
});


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
                    <input type="text" id="searchInput" class="search-input" placeholder="게시글을 검색해주세요.">
                    <button class="search-button" onclick="performSearch()">
                        <svg viewBox="0 0 24 24">
                            <path d="M21 21L16.514 16.506M19 10.5C19 15.194 15.194 19 10.5 19S2 15.194 2 10.5 5.806 2 10.5 2 19 5.806 19 10.5Z" stroke="currentColor" stroke-width="2" stroke-linecap="round" fill="none"/>
                        </svg>
                    </button>
                </div>
                
                
	            <!-- <input type="checkbox" id="neighbor-only" checked> <label for="neighbor-only">주변 동네 게시글만 보기</label> -->
	           <div class="filter-container">
    <div class="filter-item">
        <input type="checkbox" id="neighbor-only" class="styled-checkbox" 
               <%= isNeighborChecked ? "checked" : "" %>
               <%= sessionUser == null ? "disabled" : "" %>>
        <label for="neighbor-only" class="filter-label <%= sessionUser == null ? "disabled" : "" %>">
            <i class="fas fa-map-marker-alt"></i>
            주변 동네 게시글만 보기
            <% if (sessionUser == null) { %>
                <span style="color: #999; font-size: 12px; margin-left: 4px;">(로그인 시 이용이 가능합니다.)</span>
            <% } %>
        </label>
    </div>
</div>

			<!-- 🔥 체크박스가 체크되어 있을 때만 주변 동네 목록 표시 -->
			<% if (isNeighborChecked && neighborSet != null && !neighborSet.isEmpty()) { %>
		    <div class="neighbor-minimal">
		        <div class="neighbor-line">
		            <div class="neighbor-badges">
		                <% for (String neighbor : neighborSet) { %>
		                    <span class="neighbor-badge"><%= neighbor %></span>
		                <% } %>
		            </div>
		        </div>
		    </div>
		<% } %>
		
    </div>


<div class="main-container">
    <!-- 브레드크럼 -->
    <div class="breadcrumb">
        <a href="${contextPath}/main/home">홈</a> > 
        <a href="${contextPath}/board/list?board_name=${board_page.generalBoardDTO.boardName}">${board_page.generalBoardDTO.boardName}</a>
    </div>
    
    <!-- 🔥 제목과 공지사항을 같은 줄에 배치 -->
    <div class="title-notice-container">
        <!-- 페이지 타이틀 -->
        <h1 class="page-title">${board_page.generalBoardDTO.boardName} 게시판</h1>
		
		<c:if test="${not empty board_page.notice}">
		    <div class="notice-banner-wrapper">
		        <c:forEach var="notice" items="${board_page.notice}">
		            <div class="notice-banner" data-id="${notice.noticeId}">
		                <div class="notice-content">
		                    <i class="fas fa-bullhorn notice-icon"></i>
		                    <div class="notice-text">
		                        <span class="notice-label">공지</span>
		                        <span class="notice-message">
		                            <strong>${notice.noticeTitle}</strong>
		                        </span>
		                    </div>
		                    <button class="notice-close" onclick="this.parentElement.parentElement.style.display='none'">
		                        <i class="fas fa-times"></i>
		                    </button>
		                </div>
		            </div>
		        </c:forEach>
		    </div>
		</c:if>
		
    </div>
    
    <div class="content-layout">
        <!-- 사이드바 -->
        <div class="sidebar">
            <div class="sidebar-section">
                <h3 class="sidebar-title">카테고리</h3>
                <ul class="category-list">
                    <li class="category-item">
                        <a href="${contextPath}/board/list?board_name=${board_page.generalBoardDTO.boardName}" 
                           class="category-link ${empty board_page.currentCategoryName ? 'active' : ''}">
                            전체
                        </a>
                    </li>
                    <c:forEach var="category" items="${board_page.generalBoardDTO.categories}">
                        <li class="category-item">
                            <a href="${contextPath}/board/list?board_name=${board_page.generalBoardDTO.boardName}&category_name=${category.categoryName}"
                               class="category-link ${board_page.currentCategoryName == category.categoryName ? 'active' : ''}">
                                ${category.categoryName}
                            </a>
                        </li>
                    </c:forEach>
                </ul>
            </div>
        </div>

        <!-- 메인 컨텐츠 -->
        <div class="main-content">

            <!-- 본문 컨텐츠 영역 -->
            <div class="container">
                <div class="container-header">
                    <h2> ${board_page.generalBoardDTO.boardName} 게시판</h2>
                    <!-- 🔥 소식 게시판이 아닐 때만 글쓰기 버튼 표시 -->
				    <c:if test="${board_page.generalBoardDTO.boardName != '소식'}">
				        <form action="/dongnesari/board/write" method="GET">
				            <input type="hidden" id="hidden-board-name" name="board_name" value="${board_page.generalBoardDTO.boardName}">
				            <input type="hidden" id="hidden-category-name" value="${board_page.currentCategoryName}"> 
				            <button type="submit" class="write-button">
				                글쓰기
				            </button>
				        </form>
				    </c:if>
				</div>
                
           <div class="table-container">
    <c:choose>
        <c:when test="${not empty board_page.postList}">
            <!-- 소식 게시판인 경우 카드뷰 -->
            <c:if test="${board_page.generalBoardDTO.boardName == '소식'}">
                <div class="event-grid">
                    <c:forEach var="post" items="${board_page.postList}">
				    <div class="event-card" onclick="location.href='/dongnesari/board/detail?post_id=${post.postId}'">
				        <div class="event-thumbnail">
				            <c:choose>
				                <c:when test="${not empty post.imageUrl}">
				                    <!-- 실제 첨부된 이미지 -->
				                    <img src="${contextPath}${post.imageUrl}" 
				                         alt="썸네일" 
				                         style="width: 100%; height: 100%; object-fit: cover;"
				                         onerror="this.style.display='none'; this.nextElementSibling.style.display='flex';">
				                    <!-- 이미지 로딩 실패시 기본 배경 -->
				                    <div style="display: none; width: 100%; height: 100%; align-items: center; justify-content: center; font-size: 48px; color: white; background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);">
				                        📋
				                    </div>
				                </c:when>
				                <c:otherwise>
				                    <!-- 이미지 없을 때 기본 배경 -->
				                    <div style="display: flex; width: 100%; height: 100%; align-items: center; justify-content: center; font-size: 48px; color: white; background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);">
				                        📋
				                    </div>
				                </c:otherwise>
				            </c:choose>
				            <span class="event-status category-${post.categoryName}">${post.categoryName}</span>
				        </div>
                            <div class="event-content">
                                <h3 class="event-title">
                                    <c:if test="${post.postStat == 'HIDE'}">(비공개) </c:if>
                                    <c:out value="${post.postTitle}" />
                                </h3>
                                <div class="event-date">
                                    <i class="fas fa-calendar-alt"></i>
                                    <span>${post.formatedCreateAt}</span>
                                </div>
                                <div class="event-author">
                                    <i class="fas fa-user"></i>
                                    <span>
                                        <c:choose>
                                            <c:when test="${not empty post.nickname}">${post.nickname}</c:when>
                                            <c:otherwise>${post.memId}</c:otherwise>
                                        </c:choose>
                                    </span>
                                </div>
                                <!-- 게시글 통계 정보 -->
                                <div class="event-stats">
                                    <div class="event-stats-left">
                                        <span><i class="fas fa-eye"></i> ${post.viewCnt}</span>
                                        <span><i class="fas fa-comment"></i> ${post.replyCnt}</span>
                                    </div>
                                    <div class="event-stats-right">
                                        <span><i class="fas fa-heart"></i> ${post.likeCnt}</span>
                                        <span><i class="fas fa-tag"></i> ${post.categoryName}</span>
                                    </div>
                                </div>
                            </div>
                        </div>
                    </c:forEach>
                </div>
            </c:if>
            
<c:if test="${board_page.generalBoardDTO.boardName != '소식'}">
    <div class="post-list-container">
        <c:forEach var="post" items="${board_page.postList}">
            <div class="post-item" onclick="location.href='/dongnesari/board/detail?post_id=${post.postId}'">
                
                <!-- 썸네일 영역 - imageUrl이 있을 때만 표시 -->
                <c:if test="${not empty post.imageUrl}">
                    <div class="post-thumbnail">
                        <img src="${contextPath}${post.imageUrl}" 
                             alt="썸네일" 
                             style="width: 100%; height: 100%; object-fit: cover;"
                             onerror="this.parentElement.style.display='none';">
                    </div>
                </c:if>
                
                <!-- 게시글 정보 -->
                <div class="post-content">
                    <div class="post-category">
                        <span class="category-tag">${post.categoryName}</span>
                        
                        <!-- 🔥 작성자 동네 표시 추가 -->
					    <c:if test="${not empty post.district}">
					        <span class="district-tag">${post.district}</span>
					    </c:if>
                        
                        <c:if test="${post.postStat == 'HIDE'}">
                            <span class="private-tag">비공개</span>
                        </c:if>
                    </div>
                    
                    <h3 class="post-title">
                        <c:if test="${post.postStat == 'HIDE'}">(비공개) </c:if>
                        <c:out value="${post.postTitle}" />
                    </h3>
                    
                    <c:if test="${not empty post.content}">
                        <p class="post-preview">
                            <c:out value="${post.content}" />
                        </p>
                    </c:if>
                    
                    <div class="post-meta">
                        <div class="post-meta-left">
                            <span class="post-author">
                                👤 <c:choose>
                                    <c:when test="${not empty post.nickname}">${post.nickname}</c:when>
                                    <c:otherwise>${post.memId}</c:otherwise>
                                </c:choose>
                            </span>
                            <span class="post-date">📅 ${post.formatedCreateAt}</span>
                        </div>
                        <div class="post-meta-right">
                            <span class="post-views">👁 ${post.viewCnt}</span>
                            <span class="post-comments">💬 ${post.replyCnt}</span>
                            <span class="post-likes">❤️ ${post.likeCnt}</span>
                        </div>
                    </div>
                </div>
            </div>
        </c:forEach>
    </div>
</c:if>
        </c:when>
        <c:otherwise>
            <div class="empty-state">
                <i class="fas fa-inbox"></i>
                <h3>게시글이 없습니다</h3>
                <p>첫 번째 게시글을 작성해보세요!</p>
            </div>
        </c:otherwise>
    </c:choose>
</div>

<!-- 🔥 페이지네이션 영역 수정 - JavaScript 함수 사용 -->
<c:if test="${board_page.paginationDTO.totalPages > 1}">
    <div class="pagination-container">
        <ul class="pagination">
            <!-- 이전 페이지 -->
            <c:if test="${board_page.paginationDTO.hasPrev}">
                <li>
                    <a href="javascript:void(0)" onclick="goToPage(${board_page.paginationDTO.currentPage - 1})">
                        &laquo; 이전
                    </a>
                </li>
            </c:if>

            <!-- 페이지 번호 목록 -->
            <c:forEach var="i" begin="1" end="${board_page.paginationDTO.totalPages}">
                <li class="${i == board_page.paginationDTO.currentPage ? 'active' : ''}">
                    <a href="javascript:void(0)" onclick="goToPage(${i})">
                        ${i}
                    </a>
                </li>
            </c:forEach>

            <!-- 다음 페이지 -->
            <c:if test="${board_page.paginationDTO.hasNext}">
                <li>
                    <a href="javascript:void(0)" onclick="goToPage(${board_page.paginationDTO.currentPage + 1})">
                        다음 &raquo;
                    </a>
                </li>
            </c:if>
        </ul>
    </div>
</c:if>
        </div>
    </div>
</div>

</div>
<jsp:include page="/WEB-INF/views/common/footer.jsp" />

</body>


</html>