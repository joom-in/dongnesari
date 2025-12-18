<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!-- /WEB-INF/views/file/fileUpload.jsp -->
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <link rel="stylesheet" href="<%=request.getContextPath()%>/resources/css/fileUpload.css">
  <title>파일 업로드</title>
</head>
<body>
  <h2>파일 업로드</h2>

  <form id="uploadForm" enctype="multipart/form-data">
    <input type="file" name="uploadFile" accept="image/*" multiple required><br><br>
    
    <!-- pic_bundle_id 저장용 hidden input -->
    <input type="hidden" name="picBundleId">
    
    <!-- 업로드된 이미지 미리보기 -->
    <div id="previewArea"></div><br>

    <button type="button" id="uploadBtn">업로드</button>
  </form>

  <!-- 외부 스크립트 연결 -->
  <script src="<%=request.getContextPath()%>/resources/js/file/fileUpload.js"></script>
</body>
</html>
