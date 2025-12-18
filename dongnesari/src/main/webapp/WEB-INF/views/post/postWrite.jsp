<%@ page contentType="text/html; charset=UTF-8" language="java"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<!-- request 범위에 저장된 'board_info' 속성을 board라는 이름의 JSTL 변수로 설정 -->
<c:set var="board" value="${requestScope['board_info']}" />

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>글 쓰기</title>
<link rel="icon" href="${pageContext.request.contextPath}/resources/images/default/동네사리.png" type="image/png">
<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>

<script
	src="https://cdn.jsdelivr.net/npm/jquery-serializejson@3.2.1/jquery.serializejson.min.js"></script>

<!-- Kakao Maps API (SDK 수동 로드용) -->
<script
	src="https://dapi.kakao.com/v2/maps/sdk.js?appkey=<%=System.getenv("KAKAO_MAP_API_KEY")%>&libraries=services&autoload=false"></script>
<!-- Kakao 주소 검색 API -->
<script
	src="https://t1.daumcdn.net/mapjsapi/bundle/postcode/prod/postcode.v2.js"></script>
<!-- 지도 기능용 JS -->
<script
	src="<%=request.getContextPath()%>/resources/js/location/locationMap.js"
	defer></script>

<link rel="stylesheet"
	href="<%=request.getContextPath()%>/resources/css/genBoardWrite.css">

<script src="https://cdn.jsdelivr.net/npm/jquery-serializejson@3.2.1/jquery.serializejson.min.js"></script>
<link rel="stylesheet" href="<%=request.getContextPath()%>/resources/css/header.css">
<link rel="stylesheet" href="<%=request.getContextPath()%>/resources/css/genBoardWrite.css">


</head>

<body data-context="<%=request.getContextPath()%>"
	data-board-name="${board.boardName}">

<jsp:include page="/WEB-INF/views/board/header.jsp" />

<div class="container">
    <h2>📝 글 작성</h2>
    
    <form id="post-form">
        <!-- 카테고리 선택 -->
        <div class="form-field">
            <label for="categoryId">카테고리</label>
            <select id="categoryId" name="categoryId" required>
                <option value="">카테고리를 선택하세요</option>
                <c:forEach var="category" items="${board.categories}">
                    <option value="${category.categoryId}">${category.categoryName}</option>
                </c:forEach>
            </select>
        </div>

        <!-- 제목 입력 -->
        <div class="form-field">
            <label for="postTitle">제목</label>
            <input type="text" id="postTitle" name="postTitle" placeholder="제목을 입력하세요" required>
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
            <textarea id="content" name="content" placeholder="내용을 입력하세요" required></textarea>
        </div>

        <!-- 버튼 그룹 -->
        <div class="button-group">
            <button type="button" class="cancel-btn" onclick="goBack()">취소</button>
            <button type="button" id="writeBtn">등록하기</button>
        </div>
        
        <!-- 메시지 영역 -->
        <div class="msg" id="msgBox"></div>
    </form>
</div>

<script>
const contextPath = $('body').data('context');
const boardName = $('body').data('board-name');

const postWrite = () => {
    // 폼 유효성 검사
    const categoryId = $('#categoryId').val();
    const postTitle = $('#postTitle').val().trim();
    const content = $('#content').val().trim();
    
    if (!categoryId) {
        showMessage('카테고리를 선택해주세요.', 'error');
        return;
    }
    
    if (!postTitle) {
        showMessage('제목을 입력해주세요.', 'error');
        return;
    }
    
    if (!content) {
        showMessage('내용을 입력해주세요.', 'error');
        return;
    }
    
    // 로딩 상태로 변경
    $('#writeBtn').text('등록 중...').prop('disabled', true);
    $('.container').addClass('loading');
    
    $.ajax({
        url: contextPath + '/board/write',
        method: 'POST',
        contentType: 'application/json',
        data: JSON.stringify($('#post-form').serializeJSON()), 
        dataType: 'json',
        success: function(response) {
            if (response.status === 'ok') {
                    window.location.href = contextPath + '/board/list?board_name=' + encodeURIComponent(boardName);
            } else {
                showMessage(response.message || '등록에 실패했습니다.', 'error');
            }
        },
        error: function(xhr, status, error) {
            console.error('AJAX 에러:', error);
            showMessage('서버 오류가 발생했습니다. 다시 시도해주세요.', 'error');
        },
        complete: function() {
            // 로딩 상태 해제
            $('#writeBtn').text('등록하기').prop('disabled', false);
            $('.container').removeClass('loading');
        }
    });
};

// 메시지 표시 함수
function showMessage(message, type) {
    const msgBox = $('#msgBox');
    msgBox.text(message)
          .removeClass('success error')
          .addClass(type)
          .show();
    
    // 3초 후 메시지 숨김
    setTimeout(() => {
        msgBox.fadeOut();
    }, 3000);
}

// 취소 버튼 함수
function goBack() {
    if (confirm('작성 중인 내용이 삭제됩니다. 정말 취소하시겠습니까?')) {
        window.location.href = contextPath + '/board/list?board_name=' + encodeURIComponent(boardName);
    }
}

// 전송 버튼 클릭시
$('#writeBtn').on('click', postWrite);

// 엔터키로 폼 제출 방지 (textarea 제외)
$('#post-form').on('keypress', function(e) {
    if (e.which === 13 && e.target.tagName !== 'TEXTAREA') {
        e.preventDefault();
    }
});

// 이미지 업로드 팝업
function openUploadPopup() {
    window.open(
        contextPath + '/file/form',
        'uploadPopup',
        'width=500,height=460,resizable=no,scrollbars=no'
    );
}

// 부모 창에서 picBundleId를 받아온 뒤 호출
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
            
            showMessage('이미지가 성공적으로 첨부되었습니다.', 'success');
        })
        .catch(err => {
            console.error(err);
            showMessage("이미지 미리보기 로드 실패: " + err.message, 'error');
        });
}

// 파일 첨부 관련 JS 끝

// 지도 관련 함수들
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
    
    // 선택된 주소 표시
    selectedAddress.textContent = address || '선택된 위치';
    selectedLocation.classList.add('show');
    
    // 좌표 저장
    document.getElementById('latitude').value = lat;
    document.getElementById('longitude').value = lng;
    document.getElementById('addressInput').value = address;
    
    showMessage('위치가 선택되었습니다.', 'success');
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

</script>

</body>
</html>