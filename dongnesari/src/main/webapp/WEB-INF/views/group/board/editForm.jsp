<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head><title>게시글 수정</title></head>
<body>
  <h2>게시글 수정</h2>
  <form action="<c:url value='/group/board/edit'/>" method="post">
    <input type="hidden" name="groupId" value="${post.groupId}"/>
    <input type="hidden" name="postId"  value="${post.postId}"/>
    <div>
      <label>제목</label>
      <input type="text" name="title" value="${post.title}" required/>
    </div>
    <div>
      <label>내용</label>
      <textarea name="content" rows="10" required>${post.content}</textarea>
    </div>
    <button type="submit">저장</button>
  </form>
  <a href="<c:url value='/group/board/view?groupId=${post.groupId}&postId=${post.postId}'/>">취소</a>
</body>
</html>