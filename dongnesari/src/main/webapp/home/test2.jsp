<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="UTF-8">
  <title>페이드 텍스트 애니메이션</title>
  <style>
    body {
      margin: 0;
      background: #fff8f2;
      font-family: 'Arial', sans-serif;
      display: flex;
      justify-content: center;
      align-items: center;
      height: 100vh;
    }

    .text-rotator {
      font-size: 2rem;
      font-weight: bold;
      color: #ff6f0f;
      opacity: 0;
      transition: opacity 0.5s ease-in-out;
    }

    .text-rotator.show {
      opacity: 1;
    }
  </style>
</head>
<body>

  <div id="rotator" class="text-rotator">처음 문구</div>

  <script>
    const phrases = ['우리 동네 이웃들과 함께해요', '동네 소식이 한눈에', '나눔이 즐거운 동네살이'];
    let index = 0;
    const rotator = document.getElementById('rotator');

    function showNextPhrase() {
      rotator.classList.remove('show');

      setTimeout(() => {
        rotator.textContent = phrases[index];
        rotator.classList.add('show');
        index = (index + 1) % phrases.length;
      }, 500); // transition과 동일한 시간
    }

    showNextPhrase(); // 초기 실행
    setInterval(showNextPhrase, 3000); // 3초마다 변경
  </script>

</body>
</html>
