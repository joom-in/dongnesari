<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page session="true"%>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
지금 로그인한 사람의 회원고유번호는 ${sessionDTO.memId } <br>
이름은 ${sessionDTO.name } <br>
닉네임은 ${sessionDTO.nickname } <br>


<a href="<%=request.getContextPath()%>/member/logout">로그아웃하기</a>
</body>
</html>