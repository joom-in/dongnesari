<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!-- request 범위에 저장된 'board_info' 속성을 board라는 이름의 JSTL 변수로 설정 -->
<c:set var="post" value="${requestScope['post_rewrite'].post}" />

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>글 수정</title>
<link rel="icon" href="${pageContext.request.contextPath}/resources/images/default/동네사리.png" type="image/png">
<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/footer.css">
<link rel="stylesheet" href="<%=request.getContextPath()%>/resources/css/header.css">
<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script src="https://cdn.jsdelivr.net/npm/jquery-serializejson@3.2.1/jquery.serializejson.min.js"></script>

<script
	src="https://cdn.jsdelivr.net/npm/jquery-serializejson@3.2.1/jquery.serializejson.min.js"></script>

<!-- Kakao Maps API (SDK 수동 로드용) -->
<script
	src="https://dapi.kakao.com/v2/maps/sdk.js?appkey=557be24f9d362c9494a3e009125955af&libraries=services&autoload=false"></script>
<!-- Kakao 주소 검색 API -->
<script
	src="https://t1.daumcdn.net/mapjsapi/bundle/postcode/prod/postcode.v2.js"></script>
<!-- 지도 기능용 JS -->
<script
	src="<%=request.getContextPath()%>/resources/js/location/locationMap.js"
	defer></script>

<link rel="stylesheet"
	href="<%=request.getContextPath()%>/resources/css/genBoardWrite.css">

<c:if test="${not empty post_rewrite.coordinateVO}">
  <script>
    const presetLocation = {
      lati: ${post_rewrite.coordinateVO.lati},
      longi: ${post_rewrite.coordinateVO.longi}
    };
  </script>
</c:if>
<c:if test="${empty post_rewrite.coordinateVO}">
  <script>
    const presetLocation = null;
  </script>
</c:if>

<c:if test="${not empty post_rewrite.imgs}">
  <script>
    const presetImages = [
      <c:forEach var="img" items="${post_rewrite.imgs}" varStatus="status">
        "${pageContext.request.contextPath}/image/view?picOrder=${img.picOrder}"<c:if test="${!status.last}">,</c:if>
      </c:forEach>
    ];
  </script>
</c:if>
<c:if test="${empty post_rewrite.imgs}">
  <script>const presetImages = [];</script>
</c:if>


</head>

<body data-context="<%=request.getContextPath()%>" data-board-name="${post.boardName}">

<jsp:include page="/WEB-INF/views/board/header.jsp" />

<div class="container">
    <h2>글 수정</h2>
    <form id="post-form">
		<input type="hidden" id="postId" name="postId" value='${post.postId}'>
		<input type="hidden" id="memId" name="memId" value='${post.memId}'>
		
    	<label for="categoryId">카테고리</label>
        <select id="categoryId" name="categoryId">
        	<option value="" selected>카테고리를 선택하세요</option>
        	<c:forEach var="category" items="${post_rewrite.categoryList}">
				<option value="${category.categoryId}"
					<c:if test="${post.categoryId == category.categoryId}">selected</c:if>>
					${category.categoryName}</option>
			</c:forEach>
		</select>
    
        <!-- 제목 입력 -->
        <div class="form-field">
            <label for="postTitle">제목</label>
            <input type="text" id="postTitle" name="postTitle" placeholder="제목을 입력하세요" value="${post.postTitle }" required>
        </div>
        
        <!-- 이미지 첨부 섹션 -->
        <div class="image-section">
            <h3><i class="fas fa-camera"></i> 이미지 첨부</h3>
            <button type="button" class="upload-btn" onclick="openUploadPopup()">
                <i class="fas fa-upload"></i> 이미지 선택
            </button>
            
            <!-- 부모 창에 숨겨진 picBundleId input -->
            <input type="hidden" id="picBundleId" name="picBundleId">
            
            <!-- 미리보기 이미지가 들어갈 곳 -->
            <div id="parentPreviewArea"></div>
        </div>

        <!-- 위치 선택 섹션 -->
        <div class="location-section">
            <h3><i class="fas fa-map-marker-alt"></i> 위치 첨부</h3>
            <button type="button" class="location-toggle-btn" id="toggleMapBtn" onclick="toggleMap()">
                <i class="fas fa-plus"></i>
                <span>위치 선택</span>
            </button>
            
            <!-- 선택된 위치 표시 -->
            <div class="selected-location" id="selectedLocation">
                <i class="fas fa-map-marker-alt location-icon"></i>
                <span class="location-text" id="selectedAddress">선택된 위치가 없습니다</span>
                <button type="button" class="remove-location" onclick="clearLocationSelection()" title="위치 제거">
                    <i class="fas fa-times"></i>
                </button>
            </div>
            
            <!-- 지도 컨테이너 -->
            <div class="map-container" id="mapContainer">
                <div class="address-search">
                    <input type="text" id="addressInput" placeholder="주소를 검색하여 정확한 위치를 찾아보세요" readonly>
                    <button type="button" onclick="searchAddress()">
                        <i class="fas fa-search"></i> 주소검색
                    </button>
                </div>
                
                <div class="map-area">
                    <div class="map-guide">
                        <i class="fas fa-hand-pointer"></i> 지도를 클릭하여 위치를 선택하세요
                    </div>
                    <div id="map"></div>
                </div>
                
                <!-- 좌표 정보 (숨김) -->
                <input type="hidden" id="latitude" name="lati">
                <input type="hidden" id="longitude" name="longi">
            </div>
        </div>
			
        <!-- 내용 입력 -->
        <div class="form-field">
            <label for="content">내용</label>
            <textarea id="content" name="content" placeholder="내용을 입력하세요" required>${post.content }</textarea>
        </div>

        <!-- 버튼 그룹 -->
        <div class="button-group">
            <button type="button" class="cancel-btn" onclick="goBack()">취소</button>
            <button type="button" id="rewrite-btn">등록하기</button>
        </div>
    </form>
</div>

<script>

const contextPath = $('body').data('context');
const boardName = $('body').data('board-name');

const postReWrite = () => {
	const data = $('#post-form').serializeJSON();
	console.log(data); // 이 안에 picBundleId가 있는지 확인
	
	$.ajax({
		url: contextPath + '/board/rewrite',
		method: 'POST',
		contentType: 'application/json',
		data: JSON.stringify($('#post-form').serializeJSON()), 
		dataType: 'json',
		success: function(response) {
			if (response.status === 'ok') {
				window.location.href = contextPath + '/board/list?board_name=' + boardName;
			} else {
				alert(response.message);
			}
		},
		error: function(error) {
			console.error('AJAX 에러(아마도 응답없음)', error);
		}
	});
};


//전송 버튼 클릭시
$('#rewrite-btn').on('click', postReWrite);

//지도 관련 함수들
function relayoutMap() {
    if (map) {
        map.relayout();
    }
}

function toggleMap() {
    const mapContainer = document.getElementById('mapContainer');
    const toggleBtn = document.getElementById('toggleMapBtn');
    const isHidden = !mapContainer.classList.contains('show');

    if (isHidden) {
        // 지도 열기
        mapContainer.classList.add('show');
        toggleBtn.classList.add('active');
        toggleBtn.innerHTML = '<i class="fas fa-times"></i><span>위치 선택 취소</span>';
        
        // 지도 리레이아웃
        setTimeout(relayoutMap, 100);
    } else {
        // 지도 닫기
        mapContainer.classList.remove('show');
        toggleBtn.classList.remove('active');
        toggleBtn.innerHTML = '<i class="fas fa-plus"></i><span>위치 선택</span>';
        
        // 위치 선택 초기화
        clearLocationSelection();
    }
}

function clearLocationSelection() {
    const selectedLocation = document.getElementById('selectedLocation');
    const addressInput = document.getElementById('addressInput');
    const latInput = document.getElementById('latitude');
    const lngInput = document.getElementById('longitude');
    
    // 선택된 위치 숨김
    selectedLocation.classList.remove('show');
    
    // 입력값 초기화
    if (addressInput) addressInput.value = '';
    if (latInput) latInput.value = '';
    if (lngInput) lngInput.value = '';
    
    // 마커 제거 (실제 구현시 - 기존 코드와 연동)
    if (typeof marker !== 'undefined' && marker) {
        marker.setMap(null);
        marker = null;
    }
    
    // 화면에 표시된 텍스트 초기화 (기존 코드 호환)
    const info = document.getElementById('locationInfo');
    if (info) info.textContent = '지도를 클릭해서 위치를 선택하세요.';
}

// 위치 선택 완료시 호출되는 함수 (기존 locationMap.js에서 호출하도록 수정 필요)
function onLocationSelected(address, lat, lng) {
    const selectedLocation = document.getElementById('selectedLocation');
    const selectedAddress = document.getElementById('selectedAddress');
    
    // 좌표 저장
    document.getElementById('latitude').value = lat;
    document.getElementById('longitude').value = lng;
    document.getElementById('addressInput').value = address;
    
}

// 위치 제거 버튼 이벤트 (중복 방지)
document.addEventListener('DOMContentLoaded', function() {
    const removeBtn = document.querySelector('.remove-location');
    if (removeBtn && !removeBtn.hasAttribute('data-event-added')) {
        removeBtn.setAttribute('data-event-added', 'true');
        removeBtn.addEventListener('click', function(e) {
            e.preventDefault();
            clearLocationSelection();
        });
    }
});

function openUploadPopup() {
    window.open(
        contextPath + '/file/form',
        'uploadPopup',
        'width=500,height=460,resizable=no,scrollbars=no'
    );
}

//부모 창에서 picBundleId를 받아온 뒤 호출
function onUploadComplete(picBundleId) {
    document.getElementById("picBundleId").value = picBundleId;

    fetch("/dongnesari/file/list?picBundleId=" + encodeURIComponent(picBundleId))
        .then(resp => {
            if (!resp.ok) throw new Error("이미지 목록 요청 실패");
            return resp.json();
        })
        .then(data => {
            const previewArea = document.getElementById("parentPreviewArea");
            previewArea.innerHTML = ""; // 기존 이미지 초기화

            data.imageUrls.forEach(url => {
                const img = document.createElement("img");
                img.src = url;
                img.alt = "업로드된 이미지";
                previewArea.appendChild(img);
            });
            
        })
        .catch(err => {
            console.error(err);
        });
}

document.addEventListener('DOMContentLoaded', function () {
    // 기존 remove-location 이벤트 연결
    const removeBtn = document.querySelector('.remove-location');
    if (removeBtn && !removeBtn.hasAttribute('data-event-added')) {
        removeBtn.setAttribute('data-event-added', 'true');
        removeBtn.addEventListener('click', function(e) {
            e.preventDefault();
            clearLocationSelection();
        });
    }

    // ✅ 글 수정 시, 위치 좌표가 있을 경우 지도 자동 오픈 + 마커 표시
    if (presetLocation) {
        // 지도 열기
        const mapContainer = document.getElementById('mapContainer');
        const toggleBtn = document.getElementById('toggleMapBtn');

        mapContainer.classList.add('show');
        toggleBtn.classList.add('active');
        toggleBtn.innerHTML = '<i class="fas fa-times"></i><span>위치 선택 취소</span>';

        // 지도 리레이아웃
        setTimeout(function () {
            relayoutMap();

            // 좌표를 지도에 표시
            const latLng = new kakao.maps.LatLng(presetLocation.lati, presetLocation.longi);
            if (typeof marker === 'undefined' || !marker) {
                marker = new kakao.maps.Marker({ position: latLng });
            } else {
                marker.setPosition(latLng);
            }
            marker.setMap(map);
            map.setCenter(latLng);

            // 위치 정보 표시
            onLocationSelected('기존에 표시한 주소가 있습니다!', presetLocation.lati, presetLocation.longi);
        }, 200);
    }
    
    if (Array.isArray(presetImages) && presetImages.length > 0) {
        const previewArea = document.getElementById("parentPreviewArea");
        previewArea.innerHTML = ""; // 혹시 초기화 필요 시

        presetImages.forEach(url => {
            const img = document.createElement("img");
            img.src = url;
            img.alt = "기존 첨부 이미지";
            previewArea.appendChild(img);
        });
    }
    
});




</script>

<jsp:include page="/WEB-INF/views/common/footer.jsp" />

</body>
</html>