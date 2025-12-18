<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>동네살이 메인 페이지</title>
  <style>
    body {
      font-family: 'Segoe UI', sans-serif;
      background: #f4f4f4;
      padding: 50px;
    }
    h1 {
      font-size: 2rem;
      margin-bottom: 30px;
    }
    ul {
      list-style: none;
      padding: 0;
    }
    li {
      margin-bottom: 15px;
    }
    a {
      text-decoration: none;
      color: #333;
      font-size: 1.1rem;
      background: #fff;
      padding: 10px 15px;
      border-radius: 6px;
      box-shadow: 0 2px 4px rgba(0,0,0,0.1);
      display: inline-block;
    }
    a:hover {
      background: #e6e6e6;
    }
  </style>
</head>
<body>

<h1>🏘 동네살이 메인</h1>

<ul>
  <li><a href="/test/login">🔐 로그인 폼</a></li>
  <li><a href="/post/postWrite.jsp">📝 글쓰기 페이지</a></li>
  <li><a href="/post/detail.do?postId=101">🔍 게시글 상세보기 (예: postId=101)</a></li>
  <li><a href="/post/list.do">📋 게시글 목록 페이지 (추후 구현 시 연결)</a></li>
  <li><a href="/js/like.js" target="_blank">❤️ 좋아요 스크립트 (검사용)</a></li>
</ul>

<c:if test="${not empty sessionScope.sessionDTO}">
  <p>🙋‍♀️ 현재 로그인된 사용자: ${sessionScope.sessionDTO.memId}</p>
</c:if>

</body>
</html>