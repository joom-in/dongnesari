<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>${board_info.boardName}&nbsp;게시판</title>
	<link rel="stylesheet" href="<%=request.getContextPath()%>/resources/css/header.css">
	<link rel="stylesheet" href="<%=request.getContextPath()%>/resources/css/genBoard.css">

</head>
<body>


<jsp:include page="/WEB-INF/views/board/header.jsp" />

<div class="search-container">
	<div class="search-input-wrapper">
		<input type="text" class="search-input" placeholder="게시글을 검색해주세요." id="searchInput">
		<button class="search-button" onclick="performSearch()">
			<svg width="18" height="18" viewBox="0 0 24 24" fill="none">
				<path d="M21 21L16.514 16.506M19 10.5C19 15.194 15.194 19 10.5 19S2 15.194 2 10.5 5.806 2 10.5 2 19 5.806 19 10.5Z" stroke="#fff" stroke-width="2" stroke-linecap="round"/>
			</svg>
		</button>
	</div>
</div>

<!-- 본문 컨텐츠 영역 -->
<div class="container">
    <h2>📋 ${board_page.generalBoardDTO.boardName} 게시판</h2>

    <form action="/dongnesari/board/write" method="GET">
    	<input type="hidden" name="board_name" value="${board_page.generalBoardDTO.boardName}">
        <button type="submit" class="write-button">+ 글쓰기</button>
    </form>
    
    <table class="table">
        <thead>
		    <tr>
		        <th>제목</th>
		        <th>작성자</th>
		        <th>카테고리</th>
		        <th>작성일</th>
		        <th>조회수</th>
		        <th>댓글수</th>
		        <th>좋아요</th>
		    </tr>
		</thead>
        <tbody>
		    <c:forEach var="post" items="${board_page.postList}">
		        <tr>
		            <td><a href="/dongnesari/board/detail?post_id=${post.postId}" class="title-link">
					    <c:out value="${post.postTitle}" />
					</a></td>
		            <td>
		                <c:choose>
		                    <c:when test="${not empty post.nickname}">${post.nickname}</c:when>
		                    <c:otherwise>${post.memId}</c:otherwise>
		                </c:choose>
		            </td>
		            <td>${post.categoryName}</td>
		            <td>${post.formatedCreateAt}</td>
		            <td>${post.viewCnt}</td>
		            <td>${post.replyCnt}</td>
		            <td>${post.likeCnt}</td>
		        </tr>
		    </c:forEach>
		</tbody>
    </table>
</div>

</body>
</html>