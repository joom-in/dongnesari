<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="ctx" value="${pageContext.request.contextPath}" />

<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>앨범 사진 업로드</title>
    <link rel="stylesheet" href="${ctx}/resources/css/header.css" />
    <link rel="stylesheet" href="${ctx}/resources/css/footer.css" />
    <link rel="stylesheet" href="${ctx}/resources/css/group-create-edit.css" />
</head>
<body>
    <jsp:include page="/WEB-INF/views/common/header.jsp" />

    <div class="form-container">
        <h2>앨범 사진 업로드</h2>
        <form action="${ctx}/group/album/upload" method="post" enctype="multipart/form-data">
            <input type="hidden" name="groupId" value="${groupId}" />

            <div class="form-group">
                <label for="albumFiles" class="form-label">사진 선택</label>
                <input type="file" id="albumFiles" name="uploadFile" class="form-control-file" multiple required accept="image/*" />
                <small class="form-text text-muted">여러 장의 사진을 동시에 선택할 수 있습니다.</small>
            </div>

            <div class="form-actions">
                <button type="submit" class="btn-primary">업로드</button>
                <a href="${ctx}/group/info?groupId=${groupId}" class="btn-secondary">취소</a>
            </div>
        </form>
    </div>

    <jsp:include page="/WEB-INF/views/common/footer.jsp" />
</body>
</html>