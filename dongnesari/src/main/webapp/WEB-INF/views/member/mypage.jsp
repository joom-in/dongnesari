<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page session="true"%>

<html>
<head>
<meta charset="UTF-8">
<title>마이페이지</title>
<link rel="icon" href="${pageContext.request.contextPath}/resources/images/default/동네사리.png" type="image/png">
<%-- Bootstrap 및 jQuery CDN --%>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.6/dist/css/bootstrap.min.css" rel="stylesheet" xintegrity="sha384-4Q6Gf2aSP4eDXB8Miphtr37CMZZQ5oXLH2yaXMJ2w8e2ZtHTl7GptT4jmndRuHDT" crossorigin="anonymous">
<script src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.1/jquery.min.js"></script>
<script src="https://cdn.jsdelivr.net/npm/jquery-serializejson@3.2.1/jquery.serializejson.min.js"></script>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.6/dist/js/bootstrap.bundle.min.js" xintegrity="sha384-j1CDi7MgGQ12Z7Qab0qlWQ/Qqz24Gc6BM0thvEMVjHnfYGF0rmFCozFSxQBxwHKO" crossorigin="anonymous"></script>

<%-- 마이페이지 전용 CSS (모든 탭에서 필요한 CSS는 여기에 미리 로드) --%>
<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/mypage.css">
<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/myPageInfoSummary.css">
<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/profile.css">
<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/pwResetForm.css">
<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/myProfileEdit.css"> 


<script>
  // JavaScript에서 사용할 컨텍스트 경로를 전역 변수로 선언
  const contextPath = '<%= request.getContextPath() %>';
</script>

</head>
<body>

<jsp:include page="/WEB-INF/views/common/header.jsp" />

<div class="mypage-wrapper">
    <%-- 로그인 여부 확인 (마이페이지는 로그인 필수) --%>
    <c:choose>
        <c:when test="${not empty sessionScope.login_data}">
            <%-- **** 여기가 수정됩니다! Bootstrap row/col 제거 **** --%>
            <div class="mypage-layout-content"> <%-- 사이드바와 메인 컨텐츠를 감싸는 새로운 div --%>
                <div class="mypage-sidebar">
                    <h2>마이페이지</h2>
                    <ul class="mypage-menu">
                        <%-- data-url 속성을 사용하여 AJAX로 로드할 URL 지정 --%>
                        <li><a class="menu-item active" data-url="<%=request.getContextPath()%>/member/myPageInfo" href="#">기본 정보</a></li> <%-- 기본 화면 --%>
                        <li><a class="menu-item" data-url="<%=request.getContextPath()%>/member/myProfileEdit" href="#">내 정보 수정</a></li> <%-- myProfileEditForm.jsp로 연결 --%>
                        <li><a class="menu-item" data-url="<%=request.getContextPath()%>/member/changePassword" href="#">비밀번호 변경</a></li>  
                        <li><a class="menu-item danger-link" data-url="<%=request.getContextPath()%>/member/withdraw" href="#">회원 탈퇴</a></li>
                    </ul>
                </div>

                <div id="mypageContentArea" class="mypage-main-content">
                    <%-- 초기 로딩될 내용을 여기에 삽입하거나, 비워두고 JavaScript로 로드 --%>
                    <div class="alert alert-info text-center" role="alert">메뉴를 선택해주세요.</div>
                </div>
                <div class="loader" id="loader"></div> <%-- 로딩 스피너 --%>
            </div> <%-- mypage-layout-content 끝 --%>
        </c:when>
        <c:otherwise>
            <div class="alert alert-warning text-center mt-5" role="alert">
                마이페이지는 로그인 후 이용 가능합니다. <a href="<%=request.getContextPath()%>/member/login">로그인하기</a>
            </div>
        </c:otherwise>
    </c:choose>
</div>

<%-- 마이페이지 전용 JavaScript --%>
 <script src="${pageContext.request.contextPath}/resources/js/member/mypage.js"></script>

</body>
</html>