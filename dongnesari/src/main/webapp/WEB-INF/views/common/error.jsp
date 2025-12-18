<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="ko">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>페이지를 찾을 수 없습니다</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.6/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-4Q6Gf2aSP4eDXB8Miphtr37CMZZQ5oXLH2yaXMJ2w8e2ZtHTl7GptT4jmndRuHDT" crossorigin="anonymous">
<script src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.1/jquery.min.js"></script>
<script src="https://cdn.jsdelivr.net/npm/jquery-serializejson@3.2.1/jquery.serializejson.min.js"></script>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.6/dist/js/bootstrap.bundle.min.js" integrity="sha384-j1CDi7MgGQ12Z7Qab0qlWQ/Qqz24Gc6BM0thvEMVjHnfYGF0rmFCozFSxQBxwHKO" crossorigin="anonymous"></script>

<style>
    body {
        font-family: Arial, sans-serif;
        background-color: #f8f8f8;
        color: #333;
        display: flex; /* flexbox 사용 */
        flex-direction: column; /* 세로 정렬 */
        justify-content: center; /* 수직 가운데 정렬 */
        align-items: center; /* 수평 가운데 정렬 */
        min-height: 100vh; /* 뷰포트 전체 높이 */
        margin: 0;
        padding: 20px; /* 전체적인 여백 */
        box-sizing: border-box; /* 패딩이 너비에 포함되도록 */
    }
    .error-container {
        background-color: #fff;
        border: 1px solid #ddd;
        border-radius: 8px;
        padding: 40px;
        max-width: 500px; /* 컨테이너 최대 너비 */
        text-align: center;
        box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
        display: flex;
        flex-direction: column;
        align-items: center;
    }
    .error-image {
        max-width: 250px; /* 이미지 최대 너비 */
        height: auto;
        margin-bottom: 30px; /* 이미지와 텍스트 사이 간격 */
    }
    h1 {
        color: #d9534f; /* 빨간색 계열 */
        margin-bottom: 15px;
        font-size: 2em; /* 큰 글씨 */
    }
    p {
        font-size: 1.2em;
        line-height: 1.6;
        margin-bottom: 30px;
    }
    .back-button {
        display: inline-block;
        background-color: #007bff; /* 파란색 계열 */
        color: white;
        padding: 12px 25px;
        text-decoration: none;
        border-radius: 5px;
        font-size: 1.1em;
        transition: background-color 0.3s ease;
    }
    .back-button:hover {
        background-color: #0056b3;
    }
</style>
</head>
<body>
    <div class="error-container">
        <img class="error-image" src="${pageContext.request.contextPath}/image/view?picOrder=221" alt="errorImg" />

        <h1>오류 페이지</h1>
        <p><%=request.getAttribute("errorMsg")%></p>

        <a href="javascript:history.back()" class="back-button">뒤로가기</a>
    </div>
</body>
</html>