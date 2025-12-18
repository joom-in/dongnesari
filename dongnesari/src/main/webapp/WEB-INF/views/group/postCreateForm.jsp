<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="ctx" value="${pageContext.request.contextPath}" />

<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>게시글 작성</title>
    <link rel="stylesheet" href="${ctx}/resources/css/header.css" />
    <link rel="stylesheet" href="${ctx}/resources/css/footer.css" />
    <%-- '모임 수정' 폼과 동일한 CSS를 사용하여 디자인 통일 --%>
    <link rel="stylesheet" href="${ctx}/resources/css/postCreateForm.css" />
</head>
<body style="display:flex; flex-direction:column; min-height:100vh;">

  <jsp:include page="/WEB-INF/views/common/header.jsp" />

  <%-- 클래스 이름 변경 및 추가 --%>
  <div class="form-container" style="flex:1;">
      <h2>게시글 작성</h2>
      <form class="create-form" action="${ctx}/group/posts/create" method="post" enctype="multipart/form-data">
          <%-- 컨트롤러에서 넘겨준 ${groupId}를 사용합니다. --%>
          <input type="hidden" name="groupId" value="${groupId}" />

          <div class="form-group">
              <label for="title" class="form-label">제목</label>
              <input type="text"
                     id="title"
                     name="title"
                     class="form-control"
                     required
                     placeholder="제목을 입력하세요" />
          </div>

          <div class="form-group">
              <label for="content" class="form-label">내용</label>
              <textarea id="content" name="content" class="form-control" rows="8" required placeholder="내용을 입력하세요"></textarea>
          </div>

          <div class="form-group">
              <label for="uploadFile" class="form-label">첨부 파일</label>
              <input type="file" id="uploadFile" name="uploadFile" class="form-control-file" multiple accept="image/*" />
              <small class="form-text text-muted">최대 5장까지 첨부 가능합니다.</small>
          </div>

          <div class="form-actions">
    <button type="submit" class="btn-submit">등록</button>
    <a href="${ctx}/group/posts/list?groupId=${groupId}" class="btn-cancel">취소</a>
		</div>
      </form>
  </div>

  <jsp:include page="/WEB-INF/views/common/footer.jsp" />

  <script src="${ctx}/resources/js/group/group-post-create-form.js" defer></script>
</body>
</html>