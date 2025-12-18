<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

    <!-- 푸터 추가 -->
  <footer>
    <div class="footer-container">
      <div class="footer-content">
        <!-- 회사 정보 -->
        <div class="footer-section company-info">
          <div class="logo-footer">
            <img src="${pageContext.request.contextPath}/resources/images/default/동네사리.png">
          </div>
          <p>우리 동네를 더 따뜻하게 만드는<br>이웃 소통 플랫폼</p>
          <p>📍 대전광역시 중구 계룡로 846 406호<br>
             📞 042-222-8201<br>
             ✉️ contact@dongnesari.com</p>
          <div class="social-links">
            <a href="#" title="페이스북">📘</a>
            <a href="#" title="인스타그램">📷</a>
            <a href="#" title="유튜브">📺</a>
            <a href="#" title="트위터">🐦</a>
          </div>
        </div>

        <!-- 서비스 -->
        <div class="footer-section">
          <h3>서비스</h3>
          <ul>
            <li><a href="/dongnesari/board/list?board_name=시설신고">시설물 신고</a></li>
            <li><a href="/dongnesari/board/list?board_name=소모임">소모임</a></li>
            <li><a href="/dongnesari/board/list?board_name=동네생활">동네생활</a></li>
            <li><a href="/dongnesari/board/list?board_name=소식">소식</a></li>
          </ul>
        </div>

        <!-- 고객지원 -->
        <div class="footer-section">
          <h3>고객지원</h3>
          <ul>
            <li><a href="#">공지사항</a></li>
            <li><a href="#">자주 묻는 질문</a></li>
            <li><a href="#">문의하기</a></li>
            <li><a href="#">신고하기</a></li>
            <li><a href="#">이용가이드</a></li>
          </ul>
        </div>

        <!-- 회사 -->
        <div class="footer-section">
          <h3>회사</h3>
          <ul>
            <li><a href="#">회사소개</a></li>
            <li><a href="#">채용정보</a></li>
            <li><a href="#">보도자료</a></li>
            <li><a href="#">제휴문의</a></li>
            <li><a href="#">광고문의</a></li>
          </ul>
        </div>
      </div>

      <!-- 푸터 하단 -->
      <div class="footer-bottom">
        <p>&copy; 2025 동네살이. All rights reserved.</p>
        <div class="footer-links">
          <a href="#">이용약관</a>
          <a href="#">개인정보처리방침</a>
          <a href="#">위치기반서비스 이용약관</a>
          <a href="#">사업자정보확인</a>
        </div>
      </div>
    </div>
  </footer>


</body>
</html>