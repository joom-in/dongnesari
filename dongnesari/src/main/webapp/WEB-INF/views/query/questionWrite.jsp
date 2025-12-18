<%@ page contentType="text/html; charset=UTF-8" language="java"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<!-- request 범위에 저장된 'board_info' 속성을 board라는 이름의 JSTL 변수로 설정 -->
<c:set var="board" value="${requestScope['board_info']}" />

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>글 작성</title>

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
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

</head>

<body data-context="<%=request.getContextPath()%>"
	data-board-name="${board.boardName}">

	<div class="container">
		<h2>글 작성</h2>
		<form id="post-form">

			<label for="categoryId">카테고리</label> <select id="categoryId"
				name="categoryId">
				<option value="" selected>카테고리를 선택하세요</option>
				<c:forEach var="category" items="${board.categories}">
					<option value="${category.categoryId}">${category.categoryName}</option>
				</c:forEach>
			</select> <label for="postTitle">제목</label> <input type="text" id="postTitle"
				name="postTitle" required>

			<!-- 부모 창에 숨겨진 picBundleId input -->
			<input type="hidden" id="picBundleId" name="picBundleId">

			<!-- 미리보기 이미지가 들어갈 곳 -->
			<div id="parentPreviewArea"></div>

			<!-- 버튼: 팝업 창 열기 -->
			<button type="button" onclick="openUploadPopup()">이미지 첨부</button>

			<!-- 지도 토글 버튼 -->
			<button type="button" id="toggleMapBtn" onclick="toggleMap()"
				style="margin-top: 10px;">위치 선택 (지도 열기/닫기)</button>

			<!-- Kakao 지도 영역 -->
			<div id="mapContainer"
				style="display: none; margin-top: 10px; border: 1px solid #ccc; padding: 10px;">

				<div style="margin-bottom: 10px;">
					<input type="text" id="addressInput"
						placeholder="주소검색 버튼을 클릭해 위치를 입력해주세요."
						style="width: 300px; padding: 5px;" readonly>
					<button type="button" onclick="searchAddress()"
						style="padding: 5px 10px; width: 100px;">주소검색</button>
				</div>

				<div id="map"
					style="width: 100%; height: 400px; border: 2px solid red;"></div>

				<!-- 좌표 정보 -->
				<input type="hidden" id="latitude" name="lati"> <input
					type="hidden" id="longitude" name="longi">
			</div>




			<label for="content">내용</label>
			<textarea id="content" name="content" required></textarea>

			<button type="button" id="writeBtn">등록하기</button>

			<div class="msg" id="msgBox"></div>
		</form>
	</div>

</body>

<script>

// 글쓰기 요청 관련 JS
const contextPath = $('body').data('context');
const boardName = $('body').data('board-name');

const postWrite = () => {
	$.ajax({
		url: contextPath + '/board/write',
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
$('#writeBtn').on('click', postWrite);

// 글쓰기 요청 관련 JS 끝

// 파일 첨부 관련 JS
function openUploadPopup() {
    window.open(
    	contextPath + '/file/form',
        'uploadPopup',
        'width=500,height=400,resizable=no,scrollbars=no'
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
                img.style.width = "120px";
                img.style.height = "120px";
                img.style.objectFit = "cover";
                img.style.margin = "5px";
                img.style.border = "1px solid #ccc";
                img.style.borderRadius = "4px";
                previewArea.appendChild(img);
            });
        })
        .catch(err => {
            console.error(err);
            alert("이미지 미리보기 로드 실패: " + err.message);
        });
}
// 파일 첨부 관련 JS 끝

function relayoutMap() {
    if (map) {
        map.relayout();
    }
}

function toggleMap() {
    const mapDiv = document.getElementById('mapContainer');
    const btn = document.getElementById('toggleMapBtn');
    const isHidden = mapDiv.style.display === 'none';

    if (isHidden) {
        mapDiv.style.display = 'block';
        btn.textContent = '위치 선택 취소';
        setTimeout(relayoutMap, 100);
    } else {
        mapDiv.style.display = 'none';
        btn.textContent = '📍 위치 선택 (지도 열기/닫기)';
        clearLocationSelection(); // ⬅️ 추가
    }
}

function clearLocationSelection() {
    // 마커 제거
    if (marker) {
        marker.setMap(null);
        marker = null;
    }

    // input 초기화
    const latInput = document.getElementById('latitude');
    const lngInput = document.getElementById('longitude');
    if (latInput) latInput.value = '';
    if (lngInput) lngInput.value = '';

    // 화면에 표시된 텍스트 초기화
    const info = document.getElementById('locationInfo');
    if (info) info.textContent = '지도를 클릭해서 위치를 선택하세요.';

    // 주소창 초기화
    const addr = document.getElementById('addressInput');
    if (addr) addr.value = '';
}
</script>


</html>