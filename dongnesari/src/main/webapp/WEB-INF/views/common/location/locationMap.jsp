<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>카카오 지도 테스트</title>
    
    <!-- autoload=false로 SDK수동제어 -->
    <script src="https://dapi.kakao.com/v2/maps/sdk.js?appkey=0a22de62e70ef7e982a9201429f55f7f&libraries=services&autoload=false"></script>
    
    <!-- 외부 JS 불러오기 -->
    <script src="/dongnesari/resources/js/location/locationMap.js" defer></script>
</head>
<body>
    <h3>📍 지도에서 위치를 클릭해보시죠.</h3>
    
    <!-- 검색 UI 추가 -->
    <div style="margin-bottom: 10px;">
        <input type="text" id="addressInput" placeholder="주소검색 버튼을 클릭해 위치를 입력해주세요." style="width: 300px; padding: 5px;" readonly>
        <button onclick="searchAddress()" style="padding: 5px 10px;">주소검색</button>
    </div>
    
    <div id="map" style="width:500px; height:400px; border:2px solid red;"></div>

    <!-- 선택된 좌표 정보 표시 -->
    <div style="margin-top: 10px; padding: 10px; background-color: #f9f9f9; border: 1px solid #ddd;">
        <strong>선택된 위치:</strong>
        <div id="locationInfo" style="color: #666;">지도를 클릭해서 위치를 선택하세요.</div>
    </div>

    <!-- 서버로 전송될 좌표 데이터(숨겨진 input) -->
    <input type="hidden" id="latitude" name="latitude" value="">
    <input type="hidden" id="longitude" name="longitude" value="">
    
    
	<!-- Kakao 주소 검색 API -->
	<script src="https://t1.daumcdn.net/mapjsapi/bundle/postcode/prod/postcode.v2.js"></script>
</body>
</html>