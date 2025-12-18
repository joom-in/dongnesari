/**
 * 카카오 지도 기능
 */

var map = null;
var marker = null;

/* window.onload 이후 kakao객체가 준비되었는지 수동 확인 */
window.onload = function() {
    kakao.maps.load(function() {
        var container = document.getElementById('map');
        var options = {
            center: new kakao.maps.LatLng(36.325033987773601, 127.408932253974001), //대덕인재개발원 좌표
            level: 3
        };
        map = new kakao.maps.Map(container, options);
        
        //지도 클릭 이벤트 등록
        kakao.maps.event.addListener(map, 'click', function(mouseEvent){
        	//클릭한 위치의 좌표 정보
        	var latlng = mouseEvent.latLng;
        	var lat = latlng.getLat(); //위도
        	var lng = latlng.getLng(); //경도
			
			//마커 업데이트
			updateMarker(lat, lng);
			
			//좌표 정보 업데이트
			updateLocationInfo(lat, lng);
        });
        
    });
};

/**
 * updateMarker(lat, lng)
 *  - 지도 위에 표시되는 마커를 업데이트하는 함수.
 *  - 기존 마커가 있으면 지우고, 새 좌표로 마커를 다시 생성한다.
 *
 * @param {number} lat - 위도
 * @param {number} lng - 경도
 */
function updateMarker(lat, lng){
	//기존 마커가 있다면 제거
	if(marker){
		marker.setMap(null);
	}
	
	//새로운 마커 생성
	var position = new kakao.maps.LatLng(lat,lng);
	marker = new kakao.maps.Marker({
		position: position,
		map: map
	});
}

/**
 * updateLocationInfo(lat, lng)
 *  - 선택한 위치의 좌표를 hidden input에 저장하는 함수.
 *  - 폼 전송 시 서버로 위도/경도 값을 넘기기 위해 사용.
 *
 * @param {number} lat - 위도
 * @param {number} lng - 경도
 */
function updateLocationInfo(lat, lng){
    //hidden input에 좌표 저장 (서버로 전송용)
    var latInput = document.getElementById('latitude');
    var lngInput = document.getElementById('longitude');

    if (latInput) { //null이 아닐 때만 실행
        latInput.value = lat;
    }
    if (lngInput) {
        lngInput.value = lng;
    }
	
	console.log('위도를 ', lat, ', 경도를 ', lng, '로 설정');
}

/* 주소 검색 함수 */
/*function searchAddress(){
	var geocoder = new kakao.maps.services.Geocoder(); //주소-좌표 변환 객체 선언
	var address = document.getElementById('addressInput').value;
	
	if(!address.trim()){
		alert('주소를 입력해주세요.');
		return;
	}
	
	geocoder.addressSearch(address, function(result, status){
		if(status === kakao.maps.services.Status.OK){
			var lat = parseFloat(result[0].y);
			var lng = parseFloat(result[0].x);
			var coords = new kakao.maps.LatLng(lat, lng);
			
			// 마커 업데이트
            updateMarker(lat, lng);
            
            // 지도 중심 이동
            map.setCenter(coords);
            
            // 좌표 정보 업데이트
            updateLocationInfo(lat, lng);
			
			console.log('주소 검색 결과 - 위도:', lat, '경도:', lng);
		}else {
			alert('주소를 찾을 수 없습니다. 다른 주소로 시도해주세요.');
		}
	})
}*/


/**
 * searchAddress()
 *  - 카카오(다음) 우편번호/주소 검색 팝업을 띄우는 함수.
 *  - 사용자가 팝업에서 주소를 선택하면 oncomplete 콜백이 실행되고,
 *    선택된 주소를 input에 넣은 뒤 convertAddressToCoords()로 넘겨
 *    다시 좌표로 변환하여 지도/마커/좌표 정보를 갱신한다.
 */
function searchAddress() {
    new daum.Postcode({
        oncomplete: function(data) {
            const fullAddr = data.address;
            document.getElementById('addressInput').value = fullAddr;
            convertAddressToCoords(fullAddr);
        }
    }).open();
}

/**
 * convertAddressToCoords(address)
 *  - 문자열 주소를 카카오 지오코딩 서비스로 좌표(위도, 경도)로 변환하는 함수.
 *  - 변환이 성공하면 지도 중심을 이동시키고, 마커와 hidden input의 좌표 값도 갱신한다.
 *
 * @param {string} address - 좌표로 변환할 도로명/지번 주소
 */
function convertAddressToCoords(address) {
	// 주소-좌표 변환 객체 생성
    const geocoder = new kakao.maps.services.Geocoder();

	// 주소 → 좌표 검색
    geocoder.addressSearch(address, function(result, status) {
        if (status === kakao.maps.services.Status.OK) {
			// 결과에서 위도(y), 경도(x)를 숫자로 변환
            const lat = parseFloat(result[0].y);
            const lng = parseFloat(result[0].x);
            const coords = new kakao.maps.LatLng(lat, lng);

            // 지도 중심 이동
            map.setCenter(coords);

            // 마커 표시
            updateMarker(lat, lng);

            // hidden input에 좌표 저장
            updateLocationInfo(lat, lng);

            console.log("주소 → 좌표 변환 완료:", lat, lng);
        } else {
            alert('주소를 좌표로 변환할 수 없습니다.');
        }
    });
}

