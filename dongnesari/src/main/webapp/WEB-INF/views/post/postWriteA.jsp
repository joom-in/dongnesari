<%@ page contentType="text/html; charset=UTF-8" language="java"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<%-- request 범위에 저장된 'board_info' 속성을 board라는 이름의 JSTL 변수로 설정 --%>
<c:set var="board" value="${requestScope['board_info']}" />

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>공공시설물 신고</title>

<link rel="stylesheet" href="<%=request.getContextPath()%>/resources/css/postWriteA.css">

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script src="https://cdn.jsdelivr.net/npm/jquery-serializejson@3.2.1/jquery.serializejson.min.js"></script>
<%-- Kakao Maps API (SDK 수동 로드용) --%>
<script src="https://dapi.kakao.com/v2/maps/sdk.js?appkey=557be24f9d362c9494a3e009125955af&libraries=services&autoload=false"></script>
<%-- Kakao 주소 검색 API --%>
<script src="https://t1.daumcdn.net/mapjsapi/bundle/postcode/prod/postcode.v2.js"></script>
<%-- 지도 기능용 JS --%>
<script src="<%=request.getContextPath()%>/resources/js/location/locationMap.js" defer></script>

</head>

<body data-context="<%=request.getContextPath()%>" data-board-name="${board.boardName}">

    <!-- 헤더 -->
    <div class="header">
        <h1>공공시설물 신고센터</h1>
        <p>안전하고 편리한 도시환경을 위한 시민신고시스템</p>
    </div>

    <div class="container">
        <div class="form-card">
            <!-- 진행률 표시 -->
            <div class="progress-bar">
                <div class="progress-fill" id="progressFill"></div>
            </div>

            <form id="post-form">
                <!-- 1. 신고 유형 선택 -->
                <div class="form-section">
                    <h3 class="section-title">
                        <span class="section-icon">📋</span>
                        신고 유형 선택
                    </h3>
                    
                    <div class="form-group">
                        <label for="categoryId" class="form-label">
                           	성격 <span class="required">*</span>
                        </label>
                        <select id="categoryId" name="categoryId" class="form-control form-select" required>
                            <option value="">신고 유형을 선택해주세요</option>
                            <c:forEach var="category" items="${board.categories}">
                                <option value="${category.categoryId}">${category.categoryName}</option>
                            </c:forEach>
                        </select>
                    </div>
                    
                    <div class="form-group">
					  <label for="rptCategoryId" class="form-label">
					    카테고리 <span class="required">*</span>
					  </label>
					  <select id="rptCategoryId" name="rptCategoryId" class="form-control form-select" required>
					    <option value="">대분류를 선택해주세요</option>
					    <c:forEach var="r_category" items="${report_categories}">
					      <c:if test="${r_category.parentId == null}">
					        <option value="${r_category.categoryId}">${r_category.categoryName}</option>
					      </c:if>
					    </c:forEach>
					  </select>
					</div>
					
					<div class="form-group">
					  <label for="subcategoryId" class="form-label">
					    하위 카테고리 <span class="required">*</span>
					  </label>
					  <select id="subcategoryId" name="subcategoryId" class="form-control form-select">
					    <option value="">소분류를 선택해주세요</option>
					  </select>
					</div>

                    <div class="form-group">
                        <label for="postTitle" class="form-label">
                            신고 제목 <span class="required">*</span>
                        </label>
                        <input type="text" id="postTitle" name="postTitle" class="form-control" 
                               placeholder="예: 중앙공원 놀이터 시설 파손" required>
                    </div>
                </div>

                <!-- 2. 사진 첨부 -->
                <div class="form-section">
                    <h3 class="section-title">
                        <span class="section-icon">📷</span>
                        사진 첨부
                    </h3>
                    
                    <div class="image-upload-area" onclick="openUploadPopup()">
                        <div class="image-upload-icon">📸</div>
                        <p><strong>클릭하여 사진을 첨부해주세요</strong></p>
                        <p class="toggle-text">현장 사진은 신고 처리에 큰 도움이 됩니다</p>
                        
                    </div>
                        <!-- 미리보기 이미지 영역 -->
                        <div id="parentPreviewArea" class="preview-images"></div>

                    <!-- 숨겨진 필드 -->
                    <input type="hidden" id="picBundleId" name="picBundleId">
                </div>

                <!-- 3. 위치 정보 -->
                <div class="form-section">
                    <h3 class="section-title">
                        <span class="section-icon">📍</span>
                        위치 정보
                    </h3>
                    
                    <button type="button" id="toggleMapBtn" class="btn btn-outline" onclick="toggleMap()">
                         위치 선택 (지도 열기/닫기)
                    </button>

                    <!-- 지도 컨테이너 -->
                    <div id="mapContainer" class="map-container hidden">
                        <div class="map-header">
                            <input type="text" id="addressInput" class="form-control address-input"
                                   placeholder="주소검색 버튼을 클릭해 위치를 입력해주세요" readonly>
                            <button type="button" onclick="searchAddress()" class="btn btn-secondary">
                                주소검색
                            </button>
                        </div>
                        
                        <div id="map" class="map-content"></div>
                        
                        <!-- 좌표 정보 (숨겨진 필드) -->
                        <input type="hidden" id="latitude" name="lati">
                        <input type="hidden" id="longitude" name="longi">
                    </div>
                </div>

                <!-- 4. 상세 내용 -->
                <div class="form-section">
                    <h3 class="section-title">
                        <span class="section-icon">✍️</span>
                        상세 내용
                    </h3>
                    
                    <div class="form-group">
                        <label for="content" class="form-label">
                            신고 내용 <span class="required">*</span>
                        </label>
                        <textarea id="content" name="content" class="form-control textarea-control" 
                                  placeholder="발견하신 문제점을 자세히 설명해주세요.&#10;&#10;• 언제 발견하셨나요?&#10;• 어떤 상태인가요?&#10;• 위험도는 어느 정도인가요?" 
                                  required></textarea>
                    </div>

                    <div class="form-group">
                        <label class="form-label">공개 설정</label>
                        <div class="radio-group">
                            <label class="radio-item">
                                <input type="radio" name="postStat" value="ACTIVE" class="radio-input" checked>
                                <span class="radio-label">공개</span>
                            </label>
                            <label class="radio-item">
                                <input type="radio" name="postStat" value="HIDE" class="radio-input">
                                <span class="radio-label">비공개</span>
                            </label>
                        </div>
                    </div>
                </div>

               <!-- 제출 버튼 -->
                <div class="form-section">
                    <div class="button-group">
                        <button type="button" id="cancelBtn" class="btn btn-secondary btn-cancel">
                            취소
                        </button>
                        <button type="button" id="writeBtn" class="btn btn-success">
                            신고 접수하기
                        </button>
                    </div>
                    
                    <div class="alert" id="msgBox" style="display: none;"></div>
                </div>
            </form>
        </div>
    </div>

</body>

<script>
// 글쓰기 요청 관련 JS
const contextPath = $('body').data('context');
const boardName = $('body').data('board-name');

const postWrite = () => {
    // 위도/경도 값 검증 및 정리
    const formData = $('#post-form').serializeJSON();
    
    // 디버깅: 전송할 데이터 확인
    console.log('전송할 데이터:', formData);
    
    // 위도/경도가 빈 문자열이면 null로 설정
    if (!formData.lati || formData.lati.trim() === '') {
        formData.lati = null;
    }
    if (!formData.longi || formData.longi.trim() === '') {
        formData.longi = null;
    }
    
    console.log('정리된 데이터:', formData);
    
    $.ajax({
        url: contextPath + '/board/writea',
        method: 'POST',
        contentType: 'application/json',
        data: JSON.stringify(formData), 
        dataType: 'json',
        success: function(response) {
            if (response.status === 'ok') {
                showAlert('신고가 성공적으로 접수되었습니다! 처리 현황은 마이페이지에서 확인하실 수 있습니다.', 'success');
                setTimeout(() => {
                    window.location.href = contextPath + '/board/list?board_name=' + boardName;
                }, 2000);
            } else {
                showAlert(response.message, 'error');
            }
        },
        error: function(error) {
            console.error('AJAX 에러(아마도 응답없음)', error);
            showAlert('신고 접수 중 오류가 발생했습니다. 다시 시도해주세요.', 'error');
        }
    });
};

// 메시지 표시 함수
function showAlert(message, type) {
    const msgBox = document.getElementById('msgBox');
    msgBox.className = `alert alert-${type}`;
    msgBox.textContent = message;
    msgBox.style.display = 'block';
}

// 전송 버튼 클릭시
$('#writeBtn').on('click', postWrite);

//취소 버튼 클릭시
$('#cancelBtn').on('click', function() {
    if (confirm('작성 중인 내용이 모두 사라집니다. 정말 취소하시겠습니까?')) {
        // 이전 페이지로 돌아가기 또는 목록으로 이동
        history.back();
        // 또는 특정 페이지로 이동하고 싶다면:
        // window.location.href = contextPath + '/board/list?board_name=' + boardName;
    }
});

// 진행률 업데이트
function updateProgress() {
    const categoryId = document.getElementById('categoryId').value;
    const postTitle = document.getElementById('postTitle').value;
    const content = document.getElementById('content').value;
    
    let progress = 33; // 기본 33%
    
    if (categoryId && postTitle) progress = 66; // 66%
    if (categoryId && postTitle && content) progress = 100; // 100%
    
    document.getElementById('progressFill').style.width = progress + '%';
}

// 입력 필드 변경 감지
$('#categoryId, #postTitle, #content').on('input change', updateProgress);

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
                img.className = "preview-image";
                previewArea.appendChild(img);
            });
        })
        .catch(err => {
            console.error(err);
            showAlert("이미지 미리보기 로드 실패: " + err.message, 'error');
        });
}

// 지도 관련 JS
function relayoutMap() {
    if (map) {
        map.relayout();
    }
}

function toggleMap() {
    const mapDiv = document.getElementById('mapContainer');
    const btn = document.getElementById('toggleMapBtn');
    const isHidden = mapDiv.classList.contains('hidden');

    if (isHidden) {
        mapDiv.classList.remove('hidden');
        btn.innerHTML = '위치 선택 취소';
        setTimeout(relayoutMap, 100);
    } else {
        mapDiv.classList.add('hidden');
        btn.innerHTML = '위치 선택 (지도 열기/닫기)';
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

// 페이지 로드 시 진행률 초기화
document.addEventListener('DOMContentLoaded', updateProgress);


// 신고 카테고리 대분류 - 소분류 선택
const categories = [
    <c:forEach var="r_category" items="${report_categories}" varStatus="loop">
      {
        id: '${r_category.categoryId}',
        parentId: '${r_category.parentId != null ? r_category.parentId : ""}',
        name: '${r_category.categoryName}'
      }<c:if test="${!loop.last}">,</c:if>
    </c:forEach>
  ];
console.log(categories);

  const parentSelect = document.getElementById('rptCategoryId');
  const childSelect = document.getElementById('subcategoryId');

  
  
  parentSelect.addEventListener('change', () => {
    const selectedParentId = parentSelect.value;
    console.log(selectedParentId);

    if (!selectedParentId) {
      childSelect.innerHTML = '<option value="">소분류를 선택해주세요</option>';
      return;
    }

    const filteredChildren = categories.filter(cat => cat.parentId === selectedParentId);

    childSelect.innerHTML = '<option value="">소분류를 선택해주세요</option>';

    filteredChildren.forEach(child => {
      const option = document.createElement('option');
      option.value = child.id;
      option.textContent = child.name;
      childSelect.appendChild(option);
    });
  });

  window.addEventListener('DOMContentLoaded', () => {
    parentSelect.dispatchEvent(new Event('change'));
  });
</script>

</html>