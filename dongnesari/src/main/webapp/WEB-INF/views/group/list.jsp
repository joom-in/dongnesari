<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<c:set var="ctx" value="${pageContext.request.contextPath}" />

<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="UTF-8">
  <title>소모임</title>

  <link rel="icon" href="${ctx}/resources/images/default/동네사리.png" type="image/png">
  <link rel="stylesheet" href="${ctx}/resources/css/header.css">
  <link rel="stylesheet" href="${ctx}/resources/css/footer.css">
  <link rel="stylesheet" href="${ctx}/resources/css/group-list.css">
</head>

<%-- ★★★ 이 구조로 변경해주세요 ★★★ --%>
<body style="display:flex; flex-direction:column; min-height:100vh;">

  <jsp:include page="/WEB-INF/views/board/header.jsp"/>

  <%-- 1. 모든 컨텐츠를 .group-list-container로 감쌉니다. --%>
  <div class="group-list-container" style="flex:1;">

    <%-- 2. 필터 바를 컨테이너 안으로 이동 --%>
    <div class="filter-bar">
      <form id="filterForm" action="${ctx}/group/list" method="get">
        <select name="category" class="category-select">
          <option value="">전체 카테고리</option>
          <c:forEach var="cat" items="${categories}">
            <option value="${cat.id}" ${param.category == cat.id ? 'selected' : ''}>
              ${cat.name}
            </option>
          </c:forEach>
        </select>
        <input class="search-input" type="text" name="q" placeholder="검색어를 입력해주세요" value="${fn:escapeXml(param.q)}"/>
        <button class="btn-search" type="submit">검색</button>
      </form>
    </div>

    <%-- 3. 타이틀과 '모임 만들기' 버튼을 title-bar로 묶어줍니다. --%>
    <div class="title-bar">
      <h2>소모임</h2>
      <a href="${ctx}/group/create" class="btn-create">모임 만들기</a>
    </div>

    <%-- 4. 그룹 목록 --%>
    <div class="group-list">
      <c:choose>
        <c:when test="${not empty groups}">
          <c:forEach var="g" items="${groups}">
            <div class="group-card">
              <a href="${ctx}/group/info?groupId=${g.id}">
                <c:choose>
                  <c:when test="${not empty g.thumbnailPicOrder and g.thumbnailPicOrder != 0}">
                    <img class="thumb" src="${ctx}/image/view?picOrder=${g.thumbnailPicOrder}" alt="${fn:escapeXml(g.name)}" />
                  </c:when>
                  <c:otherwise>
                    <img class="thumb" src="${ctx}/image/view?picOrder=386" alt="기본 이미지" />
                  </c:otherwise>
                </c:choose>
                <div class="info">
                  <div>
                    <div class="title">${fn:escapeXml(g.name)}</div>
                    <div class="meta">
                      <span class="category">${fn:escapeXml(g.category)}</span>
                    </div>
                  </div>
                  <div class="meta">
                    <span class="count">${g.memberCount}명</span>
                    <span class="count">${g.postCount}글</span>
                  </div>
                </div>
              </a>
            </div>
          </c:forEach>
        </c:when>
        <c:otherwise>
          <p class="empty-msg">등록된 모임이 없습니다.</p>
        </c:otherwise>
      </c:choose>
    </div>
    
  </div>

  <jsp:include page="/WEB-INF/views/common/footer.jsp"/>
  <script src="${ctx}/resources/js/group/group-list.js" defer></script>
</body>
</html>