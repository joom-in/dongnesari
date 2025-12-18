<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<c:set var="ctx" value="${pageContext.request.contextPath}" />

<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="UTF-8">
  <title>소모임 만들기</title>
  <link rel="stylesheet" href="${ctx}/resources/css/header.css">
  <link rel="stylesheet" href="${ctx}/resources/css/footer.css">
  <link rel="stylesheet" href="${ctx}/resources/css/group-create.css">
</head>
<body style="display:flex; flex-direction:column; min-height:100vh;">

  <jsp:include page="/WEB-INF/views/common/header.jsp"/>

  <div class="create-container" style="flex:1;">
    <h2>새 소모임 만들기</h2>
    <form id="createForm"
          action="${ctx}/group/create"
          method="post"
          enctype="multipart/form-data">
      
      <div class="form-row">
        <label for="name">모임명<span class="required">*</span></label>
        <input type="text" id="name" name="name" maxlength="100" required/>
      </div>

      <div class="form-row">
        <label for="category">카테고리<span class="required">*</span></label>
        <select id="category" name="category" required>
          <option value="">선택하세요</option>
          <c:forEach var="cat" items="${categories}">
            <option value="${cat.id}">${cat.name}</option>
          </c:forEach>
        </select>
      </div>

      <div class="form-row">
        <label for="description">소개<span class="required">*</span></label>
        <textarea id="description" name="description" rows="4" required></textarea>
      </div>

      <div class="form-row">
        <label for="thumbnail">대표 이미지</label>
        <input type="file" id="thumbnail" name="thumbnail" accept="image/*"/>
      </div>

      <div class="form-actions">
        <button type="submit" class="btn-submit">모임 생성</button>
        <a href="${ctx}/group/list" class="btn-cancel">취소</a>
      </div>
    </form>
  </div>

  <jsp:include page="/WEB-INF/views/common/footer.jsp"/>

  <script src="${ctx}/resources/js/group/group-create.js" defer></script>
</body>
</html>