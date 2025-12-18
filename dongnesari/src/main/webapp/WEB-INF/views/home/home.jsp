<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="UTF-8">
  <title>동네살이</title>
  <link rel="icon" href="${pageContext.request.contextPath}/resources/images/default/동네사리.png" type="image/png">
  <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/footer.css">
  <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/header.css">
  <style>
    html, body {
      margin: 0;
      padding: 0;
      height: 100%;
      background: white;
      font-family: 'Segoe UI', sans-serif;
      overflow-x: hidden;
    }
    
    #dongnesari {
      font-size: 40px;
    }
    
    /* 전체 스크롤바 숨기기 */
    body::-webkit-scrollbar {
      display: none;
    }

    .content {
      position: relative;
      z-index: 10; 
      color: #212121;
      text-align: center;
      margin-top: 5%;
      font-size: 24px;
      animation: fadeIn 2s ease-in-out;
    }

    .content h1 {
      font-size: 36px;
      font-weight: 700;
      margin-bottom: 12px;
      color: #212121;
      text-shadow: none;
    }

    @keyframes fadeIn {
      from { opacity: 0; transform: translateY(30px); }
      to { opacity: 1; transform: translateY(0); }
    }

    /* 🔤 타이핑 효과 + 커서 */
    #typing-rotate {
      font-size: 18px;
      font-weight: 500;
      color: #555;
      white-space: nowrap;
      overflow: hidden;
      border-right: 2px solid #ff6f00;
      width: fit-content;
      margin: 0 auto;
      animation: blinkCursor 0.7s infinite;
      min-height: 28px;
    }

    @keyframes blinkCursor {
      0% { border-right-color: #ff6f00; }
      50% { border-right-color: transparent; }
      100% { border-right-color: #ff6f00; }
    }

    /* 검색창 css */
    .search-container {
      margin-top: 30px;
      margin-bottom: 70px;
      display: flex;
      justify-content: center;
    }

    .search-input-wrapper {
      display: flex;
      align-items: center;
      background: #fff;
      border: 1px solid #ddd;
      border-radius: 30px;
      padding: 10px 20px;
      box-shadow: 0 1px 5px rgba(0, 0, 0, 0.05);
    }

    .search-input {
      background: transparent;
      border: none;
      outline: none;
      color: #333;
      font-size: 16px;
      width: 500px;
      height: 25px;
    }

    .search-button {
      background: none;
      border: none;
      cursor: pointer;
      margin-left: 10px;
    }

    .search-button svg {
      stroke: #ff6f00;
      transition: stroke 0.3s;
    }

    .search-button:hover svg {
      stroke: #ff9100;
    }
    
    /* 검색창 카테고리 select 스타일 */
	.search-type-select {
	  font-weight: 600;
	  background: transparent;
	  border: none;
	  outline: none;
	  color: #333;
	  font-size: 14px;
	  padding: 0 10px 0 0;
	  margin-right: 10px;
	  cursor: pointer;
	  border-right: 1px solid #ddd;
	  padding-right: 15px;
	}
	
	.search-type-select:focus {
	  outline: none;
	}
	
	.search-type-select option {
	  background: white;
	  color: #333;
	  padding: 8px;
	}

    /* 게시판 카테고리 */
    .category-container {
      margin-top: 70px;
      display: flex;
      flex-wrap: wrap;
      justify-content: center;
      gap: 40px;
      max-width: 800px;
      margin-left: auto;
      margin-right: auto;
      margin-bottom: 80px;
    }

    .category-box {
      background-color: #f8f8f8;
      color: #333;
      font-weight: 600;
      border-radius: 16px;
      padding: 16px;
      font-size: 14px;
      cursor: pointer;
      transition: background 0.2s, transform 0.2s;
      display: flex !important;
      flex-direction: column !important;
      align-items: center !important;
      justify-content: space-between;
      width: 100px !important;
      height: 100px !important;
      text-align: center;
      text-decoration: none;
      box-sizing: border-box;
      position: relative;
    }

    .category-box:hover {
      background-color: #ffe0b2;
      transform: translateY(-3px);
    }

    .category-icon {
      font-size: 24px;
      margin-bottom: 0;
    }

    .category-text {
      line-height: 1.2;
      white-space: nowrap;
    }

    #dongnesari {
      color: #212121;
      text-shadow: none;
    }

    /* 새로 추가된 섹션들 */
    .hero-subtitle {
      font-size: 20px;
      color: #6c757d;
      margin-bottom: 40px;
      font-weight: 400;
    }

    /* 특징 섹션 */
    .features-section {
      padding: 80px 24px;
      background: #fafbfc;
      margin-top: 100px;
    }

    .container {
      max-width: 1200px;
      margin: 0 auto;
    }

    .section-title {
      text-align: center;
      margin-bottom: 64px;
    }

    .section-title h2 {
      font-size: 32px;
      font-weight: 700;
      margin-bottom: 16px;
      color: #212529;
    }

    .section-title p {
      font-size: 18px;
      color: #6c757d;
    }

    .features-grid {
      display: grid;
      grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
      gap: 40px;
    }

    .feature-card {
      text-align: center;
      padding: 40px 24px;
      border-radius: 16px;
      background: white;
      transition: all 0.3s;
      box-shadow: 0 2px 8px rgba(0, 0, 0, 0.08);
    }

    .feature-card:hover {
      transform: translateY(-8px);
      box-shadow: 0 20px 40px rgba(0, 0, 0, 0.12);
    }

    .feature-icon {
      font-size: 48px;
      margin-bottom: 24px;
    }

    .feature-card h3 {
      font-size: 24px;
      font-weight: 600;
      margin-bottom: 16px;
      color: #212529;
    }

    .feature-card p {
      font-size: 16px;
      color: #6c757d;
      line-height: 1.6;
    }

    /* CTA 섹션 */
    .cta-section {
      margin-top: 0px;
      padding: 80px 24px;
      background: #fafbfc;
      text-align: center;
    }

    .cta-content {
      max-width: 600px;
      margin: 0 auto;
    }

    .cta-section h2 {
      font-size: 36px;
      font-weight: 700;
      margin-bottom: 16px;
      color: #212529;
    }

    .cta-section p {
      font-size: 18px;
      color: #6c757d;
      margin-bottom: 32px;
    }

    .btn-primary {
      background: #ff6f00;
      color: white;
      padding: 16px 32px;
      border: none;
      border-radius: 12px;
      font-size: 18px;
      font-weight: 600;
      text-decoration: none;
      transition: all 0.3s;
      display: inline-flex;
      align-items: center;
      gap: 8px;
      cursor: pointer;
    }

    .btn-primary:hover {
      background: #ff9100;
      transform: translateY(-2px);
    }

    /* 반응형 */
    @media (max-width: 768px) {
      .search-input {
        width: 300px;
      }
      
      .category-container {
        gap: 20px;
      }
      
      .section-title h2 {
        font-size: 24px;
      }
      
      .features-grid {
        grid-template-columns: 1fr;
        gap: 24px;
      }
      
      .cta-section h2 {
        font-size: 28px;
      }
    }
  </style>
</head>
<body>
  <%@ include file="/WEB-INF/views/board/header.jsp" %>
  <%@ include file="/WEB-INF/views/home/swiper.jsp" %>

  <div class="content">
    <h1 id="dongnesari">동네살이</h1>
    <p class="hero-subtitle">우리 동네의 모든 생활 정보</p>
    <p id="typing-rotate"></p>

	<!-- 검색창 영역 -->
    <div class="search-container">
	  <div class="search-input-wrapper">
	    <select id="board-select" class="search-type-select">
	      <option value="동네생활">동네생활</option>
	      <option value="시설신고">시설신고</option>
	      <option value="소식">소식</option>
	      <option value="중고거래">중고거래</option>
	      <option value="소모임">소모임</option>
	    </select>
	    <input type="text" class="search-input" placeholder="게시글을 검색해주세요." id="searchInput">
	    <button class="search-button" onclick="performSearch()">
	      <svg width="18" height="18" viewBox="0 0 24 24" fill="none">
	        <path d="M21 21L16.514 16.506M19 10.5C19 15.194 15.194 19 10.5 19S2 15.194 2 10.5 5.806 2 10.5 2 19 5.806 19 10.5Z"
	              stroke="#353535" stroke-width="2" stroke-linecap="round" />
	      </svg>
	    </button>
	  </div>
	</div>

    <div class="category-container">
      <a class="category-box" onclick="goToBoard('report')" href="/dongnesari/board/list?board_name=시설신고">
        <div class="category-icon">🏗️</div>
        <div class="category-text">시설물 신고</div>
      </a>
      <!-- <a class="category-box" onclick="goToBoard('praise')" href="/dongnesari/board/list?board_name=칭찬">
        <div class="category-icon">👏</div>
        <div class="category-text">칭찬</div>
      </a> -->
      <a class="category-box" onclick="goToBoard('group')" href="/dongnesari/board/list?board_name=소모임">
        <div class="category-icon">👥</div>
        <div class="category-text">소모임</div>
      </a>
      <a class="category-box" onclick="goToBoard('news')" href="/dongnesari/board/list?board_name=소식">
        <div class="category-icon">📢</div>
        <div class="category-text">소식</div>
      </a>
      <a class="category-box" onclick="goToBoard('life')" href="/dongnesari/board/list?board_name=동네생활">
        <div class="category-icon">🏠</div>
        <div class="category-text">동네생활</div>
      </a>
    </div>
  </div>

  <!-- 특징 섹션 -->
  <section class="features-section">
    <div class="container">
      <div class="section-title">
        <h2>왜 동네살이일까요?</h2>
        <p>우리 동네 생활을 더 편리하고 즐겁게 만드는 특별한 기능들</p>
      </div>
      <div class="features-grid">
        <div class="feature-card">
          <div class="feature-icon">🏘️</div>
          <h3>동네 커뮤니티</h3>
          <p>우리 동네 이웃들과 소통하고 다양한 정보를 공유할 수 있어요.</p>
        </div>
        <div class="feature-card">
          <div class="feature-icon">📢</div>
          <h3>실시간 소식</h3>
          <p>동네에서 일어나는 중요한 소식들을 놓치지 말고 실시간으로 받아보세요.</p>
        </div>
        <div class="feature-card">
          <div class="feature-icon">🤝</div>
          <h3>따뜻한 나눔</h3>
          <p>신뢰할 수 있는 이웃들과 안전하게 정보를 교환하고 나눔을 실천하세요.</p>
        </div>
      </div>
    </div>
  </section>

  <!-- CTA 섹션 -->
  <section class="cta-section">
    <div class="cta-content">
      <h2>지금 바로 시작해보세요</h2>
      <p>동네살이와 함께 더 나은 동네 생활을 경험해보세요.</p>
      <a href="#" class="btn-primary" onclick="startNow(); return false;">
        시작하기
      </a> 
    </div>
  </section>

  <!-- footer -->
  <%@ include file="/WEB-INF/views/common/footer.jsp" %>

  <script>
  /* 검색창 */
  function performSearch() {
    const selectedBoard = document.getElementById('board-select').value;
    const keyword = document.getElementById('searchInput').value.trim();

    if (!keyword) {
        alert('검색어를 입력해주세요.');
        return;
    }

    // 선택된 게시판에서 전체 검색
    const params = new URLSearchParams();
    params.append('board_name', selectedBoard);
    params.append('type', 'all');  // 전체 검색 (제목+내용+작성자)
    params.append('keyword', keyword);

    // 이동
    window.location.href = '${pageContext.request.contextPath}/board/list?' + params.toString();
}

// 엔터키 검색 (기존 코드 유지)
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
    
    /* CTA - 로그인 상태 확인 개선 */
    function startNow() {
        // JSP에서 세션 정보를 JavaScript 변수로 전달
        const isLoggedIn = ${not empty sessionScope['login_data']};
        
        console.log('로그인 상태:', isLoggedIn); // 디버깅용
        
        if (isLoggedIn) {
            // 로그인된 상태: 소식 게시판으로 이동
            location.href = "${pageContext.request.contextPath}/board/list?board_name=소식";
        } else {
            // 비로그인 상태: 로그인 페이지로 이동
            location.href = "${pageContext.request.contextPath}/member/login";
        }
    }

    // 🔤 타이핑 + 문장 반복 애니메이션
    const messages = [
      "사라진 인사도, 끊긴 관계도 다시 시작됩니다.",
      "우리 동네 이웃과 함께해요",
      "우리 동네 소식이 한눈에",
      "나눔이 즐거운 동네살이",
      "별처럼 반짝이는 우리 동네, 이어지는 마음"
    ];

    const typingEl = document.getElementById("typing-rotate");
    let msgIndex = 0;
    let charIndex = 0;

    function type() {
      const currentMsg = messages[msgIndex];

      if (charIndex <= currentMsg.length) {
        typingEl.textContent = currentMsg.substring(0, charIndex);
        charIndex++;
        setTimeout(type, 100);
      } else {
        setTimeout(() => {
          erase();
        }, 1500);
      }
    }

    function erase() {
      const currentMsg = messages[msgIndex];

      if (charIndex >= 0) {
        typingEl.textContent = currentMsg.substring(0, charIndex);
        charIndex--;
        setTimeout(erase, 50);
      } else {
        msgIndex = (msgIndex + 1) % messages.length;
        setTimeout(type, 300);
      }
    }

    window.addEventListener("DOMContentLoaded", () => {
      type();
    });
  </script>

</body>
</html>