<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>${post_detail.postTitle} - 동네살이</title>
<link rel="icon" href="${pageContext.request.contextPath}/resources/images/default/동네사리.png" type="image/png">
<link rel="stylesheet" href="<%=request.getContextPath()%>/resources/css/postDetail.css">
<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/footer.css">
<link rel="stylesheet" href="<%=request.getContextPath()%>/resources/css/header.css">

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script src="<%=request.getContextPath()%>/resources/js/post/postDetail.js"></script>

<style>
.report-info {
  margin-top: 20px;
  padding: 15px 20px;
  background-color: #f9f9f9;
  border-left: 4px solid #4DAEFF;
  border-radius: 8px;
  font-family: 'Segoe UI', sans-serif;
}

.report-progress {
  font-size: 16px;
  margin-bottom: 10px;
}

.admin-reply {
  font-size: 15px;
  background-color: #fff;
  padding: 10px;
  border-radius: 6px;
  border: 1px solid #ddd;
}
.admin-reply p {
  margin: 5px 0 0;
  white-space: pre-wrap;
}

.status-label {
  display: inline-block;
  padding: 4px 10px;
  margin-left: 6px;
  border-radius: 12px;
  color: white;
  font-size: 14px;
  font-weight: bold;
  min-width: 70px;
  text-align: center;
}

/* 상태별 배경색 */
.status-label.UNREAD {
  background-color: #888;
}

.status-label.TRANSFER {
  background-color: #4DAEFF;
}

.status-label.DONE {
  background-color: #4CAF50;
}

.status-label.REJECT {
  background-color: #F44336;
}
</style>

</head>

<body
data-context-path="<%=request.getContextPath()%>"
data-board-name="${post_detail.boardName}"
>

	<jsp:include page="/WEB-INF/views/board/header.jsp" />
	
	<div class="container">
		<h1>게시글 상세보기</h1>

		<!-- 본인이 작성한 글에만 수정/삭제 버튼 표시 -->
		<c:if test="${post_detail.isAuthor}">
		<div class="button-box">
			<form action="/dongnesari/board/rewrite" method="get">
				<input type="hidden" name="post_id" value="${post_detail.postId}" />
				<button type="submit">수정</button>
			</form>
			
			<button type="button" id="post-delete-btn" data-post-id="${post_detail.postId}">
			    삭제
			</button>
		</div>
		</c:if>

		<!-- 게시글 헤더 -->
		<div class="post-header">
			<div
				style="display: flex; justify-content: space-between; align-items: flex-start;">
				<div class="post-title">${post_detail.postTitle}</div>

				<!-- 스크랩 영역 -->
				<div id="scrap-btn" class="scrap-btn"
					data-scrapped="${post_detail.isScrapped}"
					style="cursor: pointer; display: inline-block;" role="button"
					tabindex="0" aria-label="스크랩">
					<img id="scrap-icon"
						src="<%=request.getContextPath() %>/resources/images/default/${post_detail.isScrapped ? 'bookmark-yellow.png' : 'bookmark-empty.png'}"
						alt="스크랩 아이콘" style="width: 24px; height: 24px;" />
				</div>
				
			</div>
			<div class="post-info">
				<div>
					<strong>작성자:</strong> ${post_detail.nickname}
				</div>
				<div>
					<strong>조회수:</strong> ${post_detail.viewCnt}
				</div>
				<div>
					<strong>작성일:</strong> ${post_detail.createAt}
				</div>
				<div>
					<strong>카테고리:</strong> ${post_detail.categoryName}
				</div>
			</div>
		</div>

		<!-- 게시글 내용 -->
		<div class="post-content-area">
		
		
			
			<!-- 첨부 이미지 -->
			<%--
			<c:if test="${not empty post_detail.imgDirs}">
			<div class="post_imgs">
				<c:forEach var="pic" items="${post_detail.imgDirs}">
				    <img src="${pic}" alt="업로드된 이미지" />
				</c:forEach>
			</div>
			</c:if>
			 --%>
			<c:if test="${not empty post_detail.imgInfos}">
			<div class="post_imgs">
				<c:forEach var="pic" items="${post_detail.imgInfos}">
				    <img src="${pageContext.request.contextPath}/image/view?picOrder=${pic.picOrder}" alt="이미지" />
				</c:forEach>
			</div>
			</c:if>
			 

				
			<!-- 게시글 본문 -->
			<div class="post-content">${post_detail.content}</div>
			
						<!-- 좌표 들어있으면 카카오지도로 보여주는거임 -->
						<c:if test="${not empty post_detail.coord}">
						<div class="map-section">
						    <div class="map-container-wrapper">
						        <!-- 지도 영역 -->
						        <div class="map-area">
						            <div id="postMap" style="width:100%;height:350px;"></div>
						        </div>
						        
						        <!-- 정보 패널 -->
						        <div class="map-info-panel">
						            <div class="location-icon-wrapper">
						                <span class="location-icon">📍</span>
						            </div>
						            
						            <h3 class="location-title">위치 정보</h3>
						            
						            <div class="location-address">
						                <input type="text" id="postAddress" readonly 
						                       style="border:none;background:transparent;font-size:15px;color:#555;width:100%;padding:0;"
						                       value="주소를 불러오는 중...">
						            </div>
						            
						            <div class="location-actions">
						                <button type="button" class="action-btn copy-address-btn" 
						                        onclick="navigator.clipboard.writeText(document.getElementById('postAddress').value); alert('주소가 복사되었습니다!');">
						                    주소 복사
						                </button>
						                <a href="https://map.kakao.com/" class="action-btn directions-btn" target="_blank">
						                    길찾기
						                </a>
						            </div>
						            
						            <div class="location-meta">
						                <div>등록한 위치</div>
						                <div class="coordinates">
						                    위도: <c:out value="${post_detail.coord.lati}" /><br>
						                    경도: <c:out value="${post_detail.coord.longi}" />
						                </div>
						            </div>
						        </div>
						    </div>
						</div>
						</c:if>

			<c:if test="${post_detail.reportPost != null}">
				<div class="report-info">
					<div class="report-progress">
						<strong>📌 현재 처리상태 :</strong>
						<c:set var="progress" value="${post_detail.reportPost.progress}" />
						<span class="status-label ${progress}"> <c:choose>
								<c:when test="${progress == 'UNREAD'}">처리 전</c:when>
								<c:when test="${progress == 'TRANSFER'}">이관됨</c:when>
								<c:when test="${progress == 'DONE'}">처리 완료</c:when>
								<c:when test="${progress == 'REJECT'}">반려됨</c:when>
								<c:otherwise>알 수 없음</c:otherwise>
							</c:choose>
						</span>
					</div>

					<c:if test="${post_detail.reportPost.adminReply != null}">
						<div class="admin-reply">
							<strong>📝 관리자 답변 :</strong>
							<p>${post_detail.reportPost.adminReply}</p>
						</div>
					</c:if>
				</div>
			</c:if>

			<!-- 2. 기존 공유 버튼을 드롭다운 메뉴로 교체 -->
			<div class="share-section">
				<div class="action-menu">
					<button class="action-menu-btn" onclick="toggleDropdown()">⋯</button>

					<div class="dropdown-overlay" onclick="closeDropdown()"></div>

					<div class="dropdown-content" id="actionDropdown">
						<button class="dropdown-item" onclick="sharePost()">📤
							공유하기</button>
						<div class="dropdown-divider"></div>
						<button class="dropdown-item danger report-btn" data-type="post"
							data-info="${post_detail.postId}" onclick="reportPost(this)">
							🚨 신고하기</button>
					</div>
				</div>
			</div>

		</div>

		<!-- 좋아요 영역 -->
		<div id="likeArea">
			<input type="hidden" id="postId" value="${post_detail.postId}" />
			<button type="button" id="like-btn" class="heart-btn">
				<c:choose>
					<c:when test="${post_detail.isLike}">❤️ 좋아요</c:when>
					<c:otherwise>🤍 좋아요</c:otherwise>
				</c:choose>
			</button>
			<span id="likeCount">
				<c:choose>
					<c:when test="${post_detail.likeCnt > 0}">${post_detail.likeCnt}</c:when>
					<c:otherwise>0</c:otherwise>
				</c:choose>
			</span>	
		</div>

		<!-- 댓글 섹션 -->
		<div class="reply-section">
			<h3>댓글 <span id="replyCount">${post_detail.replyCnt}</span>개</h3>

			<!-- 댓글 목록 -->
			<ul id="replyList" class="reply-list">
	    	<c:choose>
	        <c:when test="${not empty post_detail.replyList}">
			<c:forEach var="reply" items="${post_detail.replyList}">
				<li class="reply-item">
								<div class="reply-header">
									<div class="reply-header-left">
										<span class="reply-nickname">${reply.nickname}</span>
										<%-- 내 댓글이 아닐 때만 신고 버튼 표시 --%>
						                <c:if test='${reply.isMyReply != true}'>
						                <div class="reply-report">
						                    <button type="button" class="report-btn" data-type="reply"
						                        data-info="${reply.replyId}">🚨</button>
						                </div>
						                </c:if>
									</div>
									<span class="reply-time">${reply.formatedCreateAt}</span>
								</div>
								<div class="reply-content">${reply.content}</div>

					<c:if test='${reply.isMyReply == true}'>
						<button type="button" data-reply-id="${reply.replyId}" class="reply-del-btn">
							삭제
						</button>
					</c:if>
				</li>
			</c:forEach>
			</c:when>
	        <c:otherwise>
	            <li class="text-center text-muted">댓글이 없습니다.</li>
	        </c:otherwise>
	    </c:choose>
			</ul>

			<!-- 댓글 작성 폼 -->
			<div class="reply-form-area">
				<h4>댓글 작성</h4>
				<c:choose>
				<c:when test="${not empty sessionScope.login_data}">
					<textarea id="replyContent" class="form-control" rows="3"
						placeholder="댓글을 입력하세요"></textarea>
					<button id="reply-btn" class="btn btn-primary mt-2">댓글 등록</button>
					<div id="replyMessage" class="mt-2"></div>
				</c:when>
				<c:otherwise>
					<div class="alert alert-info text-center">
						댓글을 작성하려면 <a href="<%=request.getContextPath()%>/member/login">로그인</a>이 필요합니다.
					</div>
				</c:otherwise>
				</c:choose>
			</div>
		</div>

		<!-- 목록 버튼 -->
		<div>
			<button type="button" onclick="location.href='/dongnesari/board/list?board_name=${post_detail.boardName}'">
				목록으로 돌아가기
			</button>
		</div>
	</div>

<jsp:include page="/WEB-INF/views/common/footer.jsp" />

</body>

<script src="<%=request.getContextPath()%>/resources/js/query/reportBtn.js"></script>
<script src="https://dapi.kakao.com/v2/maps/sdk.js?appkey=0a22de62e70ef7e982a9201429f55f7f&libraries=services"></script>
<script>
function showPostMap(lat, lng) {
    const container = document.getElementById('postMap');
    const options = {
        center: new kakao.maps.LatLng(lat, lng),
        level: 3
    };

    const map = new kakao.maps.Map(container, options);

    const marker = new kakao.maps.Marker({
        position: new kakao.maps.LatLng(lat, lng),
        map: map
    });

    // 역지오코딩
    const geocoder = new kakao.maps.services.Geocoder();
    geocoder.coord2Address(lng, lat, function(result, status) {
        if (status === kakao.maps.services.Status.OK) {
            const address = result[0].address.address_name;
            document.getElementById('postAddress').value = address;
        } else {
            document.getElementById('postAddress').value = "주소를 찾을 수 없습니다.";
        }
    });
}
</script>

<!-- 4. JavaScript 함수들 추가 (기존 script 태그 안에 추가) -->
<script>
function toggleDropdown() {
    const dropdown = document.getElementById('actionDropdown');
    const overlay = document.querySelector('.dropdown-overlay');
    
    const isOpen = dropdown.classList.contains('show');
    
    if (isOpen) {
        closeDropdown();
    } else {
        dropdown.classList.add('show');
        overlay.classList.add('show');
    }
}

function closeDropdown() {
    const dropdown = document.getElementById('actionDropdown');
    const overlay = document.querySelector('.dropdown-overlay');
    
    dropdown.classList.remove('show');
    overlay.classList.remove('show');
}

function sharePost() {
    navigator.clipboard.writeText(window.location.href);
    alert('링크가 복사되었습니다!');
    closeDropdown();
}

function reportPost(element) {
    // 기존 reportBtn.js의 신고 로직 호출
    // 또는 직접 처리
    closeDropdown();
}

// ESC 키로 드롭다운 닫기
document.addEventListener('keydown', function(e) {
    if (e.key === 'Escape') {
        closeDropdown();
    }
});

// 외부 클릭 시 드롭다운 닫기
document.addEventListener('click', function(e) {
    const actionMenu = document.querySelector('.action-menu');
    if (actionMenu && !actionMenu.contains(e.target)) {
        closeDropdown();
    }
});
</script>

<c:if test="${not empty post_detail.coord}">
<script>
    const postLat = ${post_detail.coord.lati};
    const postLng = ${post_detail.coord.longi};

    showPostMap(postLat, postLng);
</script>
</c:if>

</html>