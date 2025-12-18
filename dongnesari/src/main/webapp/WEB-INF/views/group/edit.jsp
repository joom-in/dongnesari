<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<c:set var="ctx" value="${pageContext.request.contextPath}" />

<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8" />
    <title>모임 수정 - ${detail.name}</title>
    <link rel="stylesheet" href="${ctx}/resources/css/header.css" />
    <link rel="stylesheet" href="${ctx}/resources/css/footer.css" />
    <link rel="stylesheet" href="${ctx}/resources/css/group-edit.css" />
</head>
<body>
<jsp:include page="/WEB-INF/views/common/header.jsp" />

<div class="form-container">
    <h2>모임 수정</h2>
    <form id="group-edit-form" class="edit-form" action="${ctx}/group/edit" method="post" enctype="multipart/form-data">
        <input type="hidden" name="groupId" value="${detail.id}" />

        <div class="form-group">
            <label for="name" class="form-label">모임 이름</label>
            <input type="text" id="name" name="name" class="form-control" value="<c:out value='${detail.name}'/>" required maxlength="100" />
        </div>

        <div class="form-group">
            <label for="category" class="form-label">카테고리</label>
			<select id="category" name="category" class="form-control" required>
			    <c:forEach var="cat" items="${categories}">
			        <option value="${cat.name}" ${cat.name == detail.category ? 'selected' : ''}>
			            <c:out value="${cat.name}"/>
			        </option>
			    </c:forEach>
			</select>
        </div>

        <div class="form-group">
            <label for="description" class="form-label">설명</label>
            <textarea id="description" name="description" class="form-control" rows="5" maxlength="4000" required><c:out value="${detail.description}"/></textarea>
        </div>

        <%-- ★★★ 이 부분이 수정되었습니다 ★★★ --%>
        <div class="form-group">
            <label for="thumbnail" class="form-label">썸네일 변경</label>
            <input type="file" id="thumbnail" name="thumbnail" class="form-control-file" accept="image/*" />
            <div class="thumbnail-preview">
                <c:if test="${not empty detail.thumbnailPicOrder and detail.thumbnailPicOrder != 0}">
                    <span>현재 썸네일:</span>
                </c:if>
                <img id="thumbnail-preview-img" 
                     src="<c:if test='${not empty detail.thumbnailPicOrder and detail.thumbnailPicOrder != 0}'>${ctx}/image/view?picOrder=${detail.thumbnailPicOrder}</c:if>" 
                     alt="썸네일 미리보기" 
                     <c:if test='${empty detail.thumbnailPicOrder or detail.thumbnailPicOrder == 0}'>style="display: none;"</c:if> />
            </div>
        </div>

        <div class="form-actions">
            <button type="submit" class="btn btn-primary">수정 완료</button>
            <a href="${ctx}/group/info?groupId=${detail.id}" class="btn btn-secondary">취소</a>
        </div>
    </form>
</div>

<jsp:include page="/WEB-INF/views/common/footer.jsp" />
<script src="${ctx}/resources/js/group/group-edit.js" defer></script>
</body>
</html>