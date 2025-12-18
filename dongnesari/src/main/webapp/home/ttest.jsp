<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="ko">
<head>

<style>

body {
  font-family: 'Noto Sans KR', sans-serif;
  margin: 0;
  padding: 0;
  background: #fff;
  color: #333;
}

header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 16px 32px;
  border-bottom: 1px solid #eee;
  background-color: #fff;
  position: sticky;
  top: 0;
}

header .logo {
  font-size: 1.5em;
  font-weight: bold;
}

nav a {
  margin: 0 10px;
  text-decoration: none;
  color: #444;
}

header .action {
  display: flex;
  gap: 10px;
}

header input {
  padding: 6px;
  border: 1px solid #ccc;
  border-radius: 4px;
}

header button {
  background-color: #ff6f0f;
  color: white;
  border: none;
  padding: 6px 12px;
  border-radius: 4px;
}

main {
  display: flex;
  padding: 32px;
  gap: 32px;
}

.left {
  flex: 1;
  background: #f9f9f9;
  padding: 20px;
  border-radius: 10px;
}

.right {
  flex: 2;
}

.photo-album .photos {
  display: flex;
  gap: 12px;
}

.photo-box {
  width: 100px;
  height: 100px;
  background-color: #ddd;
  border-radius: 6px;
}

.post-board .tabs {
  margin: 10px 0;
}

.post-board .tabs span {
  margin-right: 10px;
  padding-bottom: 2px;
  cursor: pointer;
}

.post-board .tabs .active {
  font-weight: bold;
  border-bottom: 2px solid #ff6f0f;
}

.post-list li {
  padding: 10px 0;
  border-bottom: 1px solid #eee;
  display: flex;
  justify-content: space-between;
}

footer {
  text-align: center;
  padding: 40px 20px;
  background: #fff3e0;
  margin-top: 50px;
}



</style>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<body>

<header>
  <div class="logo">🏘️ 동네살이</div>
  <nav>
    <a href="#">자유게시판</a>
    <a href="#">중고거래</a>
    <a href="#">우리동네</a>
  </nav>
  <div class="action">
    <input type="text" placeholder="검색어 입력">
    <button>글쓰기</button>
  </div>
</header>

<!-- ✅ 배너 영역 추가 -->
<div style="width:100%; background:#fff0f5; text-align:center; padding:20px 0;">
  <img src="${pageContext.request.contextPath}/resources/images/산악회배너.png" 
       alt="동네살이 산악회 배너" 
       style="max-width:90%; height:auto; border-radius:12px; box-shadow:0 0 15px rgba(0,0,0,0.1);">
</div>


<main>
  <aside class="left">
    <h2>바로보는 애슐리 모임</h2>
    <p>따뜻한 우리 동네 사람들과 함께하는 소통 공간입니다.</p>
    <button>모임 멤버 보기</button>
  </aside>

  <section class="right">
    <div class="photo-album">
      <h3>📸 모임 앨범</h3>
      <div class="photos">
        <div class="photo-box"></div>
        <div class="photo-box"></div>
        <div class="photo-box"></div>
      </div>
    </div>

    <div class="post-board">
      <h3>🗨️ 게시판</h3>
      <div class="tabs">
        <span class="active">자유</span>
        <span>정보</span>
        <span>소식</span>
      </div>
      <ul class="post-list">
        <li><strong>동네 빵집 추천 좀요!</strong> <span>댓글 4</span></li>
        <li><strong>오늘 플리마켓 어땠어요?</strong> <span>댓글 1</span></li>
      </ul>
    </div>
  </section>
</main>

<footer>
  <div class="app-banner">
    지금 동네살이 앱을 다운로드하세요 📱
    <button>App Store</button>
    <button>Google Play</button>
  </div>
  <p class="copyright">© 2025 동네살이</p>
</footer>

</body>

</body>
</html>