<%-- /WEB-INF/views/member/myProfileEditForm.jsp --%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %> 
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %> 
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %> 
<c:set var="contextPath" value="${pageContext.request.contextPath}"/>

<link rel="stylesheet" href="<c:url value='/resources/css/myProfileEdit.css'/>"/>

<script src="//t1.daumcdn.net/mapjsapi/bundle/postcode/prod/postcode.v2.js"></script>
<script src="<c:url value='/resources/js/member/myProfileEdit.js'/>"></script>


<form id="edit-profile-form"
      class="profile-edit-form"
      action="${contextPath}/member/myProfileEdit.do"
      method="post"
      enctype="multipart/form-data">
  
  <h3 class="text-center mb-4">프로필 수정</h3>

  <div class="profile-pic-wrapper" id="profile-pic-container">
    <img id="profile-pic-preview"
         src="<c:choose>
                <c:when test='${not empty myPageInfo.profile.picOrder and myPageInfo.profile.picOrder != 0}'>
                  <%-- 내 프로필 사진이 있으면 그걸 보여줌 --%>
                  ${contextPath}/image/view?picOrder=${fn:escapeXml(myPageInfo.profile.picOrder)}
                </c:when>
                <c:otherwise>
                  <%-- 내 프로필 사진이 없으면 378번 사진을 기본값으로 보여줌 --%>
                  ${contextPath}/image/view?picOrder=1
                </c:otherwise>
              </c:choose>"
         class="profile-pic"
         alt="프로필 사진">
    <div class="pic-hover-overlay">사진 변경</div>
  </div>

  <div class="profile-pic-buttons mb-4 text-center">
    <button type="button" class="btn btn-sm btn-secondary" id="btn-use-default-pic">
      기본 이미지로 변경
    </button>
  </div>

  <input type="file" id="profile-image-input" name="profileImage" accept="image/*" style="display:none;">
  <input type="hidden" id="pic-action" name="picAction" value="keep">

  <div class="mb-4">
    <label for="bio" class="form-label">소개말</label>
    <textarea class="form-control" id="bio" name="bio" rows="3"
              placeholder="자신을 소개해보세요.">${myPageInfo.bio}</textarea>
  </div>

  <hr class="my-4">

  <div class="mb-3">
    <label class="form-label">아이디</label>
    <input type="text" class="form-control"
           value="${myPageInfo.loginId}" readonly/>
  </div>
  <div class="mb-3">
    <label class="form-label">이름</label>
    <input type="text" class="form-control"
           value="${myPageInfo.name}" readonly/>
  </div>

  <div class="mb-3">
    <label for="nickname" class="form-label">닉네임</label>
    <div class="input-group">
      <input type="text" class="form-control" id="nickname" name="nickname"
             value="${myPageInfo.nickname}" required>
      <button class="btn btn-outline-secondary" type="button" id="btn-check-nickname">
        중복 확인
      </button>
    </div>
    <div id="nickname-feedback" class="form-text"></div>
  </div>

  <div class="mb-3">
    <label for="email" class="form-label">이메일</label>
    <div class="input-group">
      <input type="email" class="form-control" id="email" name="email"
             value="${myPageInfo.email}" required>
      <button class="btn btn-outline-secondary" type="button" id="btn-send-code">
        인증번호 발송
      </button>
    </div>
    <div id="email-feedback" class="form-text"></div>
  </div>
  <div id="email-verification-area" class="mb-3" style="display:none;">
    <div class="input-group">
      <input type="text" class="form-control" id="email-code" placeholder="인증번호 6자리를 입력하세요">
      <button class="btn btn-outline-success" type="button" id="btn-verify-code">
        인증번호 확인
      </button>
    </div>
  </div>

  <h5 class="mt-4">주소 정보</h5>
  <div class="mb-3">
    <label for="zipcode" class="form-label">우편번호</label>
    <input type="text" class="form-control" id="zipcode" name="zipcode"
           value="${myPageInfo.zipcode}" readonly>
  </div>
  <div class="mb-3">
    <label for="baseAddr" class="form-label">기본 주소</label>
    <input type="text" class="form-control" id="baseAddr" name="baseAddr"
           value="${myPageInfo.baseAddr}" readonly>
  </div>
  <div class="mb-3">
    <label for="plusAddr" class="form-label">상세 주소</label>
    <div class="input-group">
      <input type="text" class="form-control" id="plusAddr" name="plusAddr"
             value="${myPageInfo.plusAddr}" placeholder="상세 주소를 입력하세요">
      <button type="button" class="btn btn-outline-secondary" id="btn-search-address">
        주소 검색
      </button>
    </div>
  </div>

  <input type="hidden" id="old-zipcode" value="${myPageInfo.zipcode}">
  <input type="hidden" id="old-baseAddr" value="${myPageInfo.baseAddr}">
  <input type="hidden" id="old-plusAddr" value="${myPageInfo.plusAddr}">
  <input type="hidden" id="isAddressChanged" name="isAddressChanged" value="false">
  <input type="hidden" name="addrId" value="${myPageInfo.addrId}" />

  <div class="mb-4">
    <label class="form-label">가입일</label>
    <input type="text" class="form-control"
           value="${myPageInfo.joinDate}" readonly/>
  </div>

   <div class="d-flex justify-content-end">
    <button type="submit" class="btn btn-primary me-2" id="btn-submit-edit">수정 완료</button>
    <button type="button" class="btn btn-secondary" id="btn-cancel-edit">취소</button>
  </div>
</form>