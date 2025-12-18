<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<c:set var="ctx" value="${pageContext.request.contextPath}" />

<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="UTF-8">
  <title><c:out value="${detail.name}" /> - 모임 상세</title>
  <link rel="stylesheet" href="${ctx}/resources/css/header.css" />
  <link rel="stylesheet" href="${ctx}/resources/css/footer.css" />
  <link rel="stylesheet" href="${ctx}/resources/css/group-info.css" />
</head>
<body>

  <jsp:include page="/WEB-INF/views/common/header.jsp" />

  <div class="group-info">
    
    <div class="info-header">
      <div class="info-main">
        <h2><c:out value="${detail.name}" /></h2>
        <p><c:out value="${detail.description}" /></p>
        <small>
          <i class="ico-location"></i>
          <c:out value="${detail.region}" /> · 
          <c:out value="${detail.category}" />
        </small>
        <div class="btns">
          <c:choose>
            <c:when test="${not empty loginUser and loginUser.memId == detail.leaderId}">
              <a href="${ctx}/group/edit?groupId=${detail.groupId}" class="btn-edit">모임 수정</a>
            </c:when>
            <c:when test="${membershipStatus == 'MEMBER'}">
              <a href="${ctx}/group/leave?groupId=${detail.groupId}" class="btn-leave">모임 탈퇴</a>
            </c:when>
            <c:when test="${membershipStatus == 'PENDING'}">
              <button class="btn-pending" disabled>승인 대기중</button>
            </c:when>
            <c:otherwise>
              <a href="${ctx}/group/join?groupId=${detail.groupId}" class="btn-join">모임 가입하기</a>
            </c:otherwise>
          </c:choose>
        </div>
      </div>
     
      <div class="info-album">
        <h3>앨범</h3>
        <div class="thumbs">

		  <c:forEach var="photo" items="${albumPhotos}">
		    <img src="${ctx}/image/view?picOrder=${photo.picOrder}" alt="앨범 사진" />
		  </c:forEach>
		</div>
        <c:if test="${not empty loginUser and loginUser.memId == detail.leaderId}">
          <a href="${ctx}/group/album/upload?groupId=${detail.groupId}" class="btn-add">+</a>
        </c:if>
      </div>
    </div>
 <div class="info-stats">
      <div class="stat">
        <h4>멤버 <c:out value="${detail.memberCount}" /></h4>
        <div class="members">
          <c:forEach var="m" items="${members}">
          <div class="member">
			  <img src="<c:choose>
			             <c:when test='${not empty m.picOrder and m.picOrder != 0}'>
			               ${ctx}/image/view?picOrder=${m.picOrder}
			             </c:when>
			             <c:otherwise>
			               ${ctx}/image/view?picOrder=1
			             </c:otherwise>
			           </c:choose>"
			       alt="${fn:escapeXml(m.nickname)}" />
			  <span><c:out value="${m.nickname}" /></span>
			</div>
          </c:forEach>
        </div>
      </div>
      <div class="stat">
        <h4>일정 <c:out value="${detail.scheduleCount}" /></h4>
        <ul class="schedules">
          <c:forEach var="s" items="${schedules}">
            <li>
             
              <span class="date">
                ${fn:substring(s.startTime.toString(),5,10)} 
              </span>
              <span class="title"><c:out value="${s.title}" /></span>
              <span class="info">
                ${fn:substring(s.startTime.toString(),11,16)}  · 정원 <c:out value="${s.capacity}" />
              </span>
            </li>
          </c:forEach>
        </ul>
      </div>
    </div>


    <div class="group-posts">
      <div class="post-header">
        <h4>게시글 <c:out value="${postCount}" /></h4>
        <div class="post-actions">
          <a href="${ctx}/group/posts/create?groupId=${detail.groupId}" class="btn-write">글쓰기</a>
        </div>
      </div>
      <ul class="post-list">
        <c:choose>
          <c:when test="${not empty posts}">
            <c:forEach var="p" items="${posts}" varStatus="st">
              <li class="post-item">
                <a href="${ctx}/group/posts/view?groupId=${detail.groupId}&postId=${p.postId}" class="post-link">
            
                  <div class="title">
                    <c:out value="${fn:length(p.content) > 20 ? fn:substring(p.content,0,20).concat('…') : p.content}" />
                  </div>
                 <div class="meta">
					  <span><c:out value="${p.authorNickname}" /></span> ·
					  <span>
					    ${fn:substring(p.createdAt.toString(),5,10)} <!-- "MM-dd" -->
					  </span>
					</div>
                </a>
              </li>
            </c:forEach>
          </c:when>
          <c:otherwise>
            <li class="post-item empty">게시글이 없습니다.</li>
          </c:otherwise>
        </c:choose>
      </ul>

      <div class="paging"><c:out value="${pagingHtml}" escapeXml="false"/></div>
    </div>
  </div>

  <jsp:include page="/WEB-INF/views/common/footer.jsp" />
  <script src="${ctx}/resources/js/group/group-info.js" defer></script>
</body>
</html>