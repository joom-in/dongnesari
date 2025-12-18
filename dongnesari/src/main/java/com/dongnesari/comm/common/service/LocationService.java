package com.dongnesari.comm.common.service;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.StringJoiner;

import com.dongnesari.comm.common.dao.CommonDAO;
import com.dongnesari.comm.common.vo.AddressVO;
import com.dongnesari.comm.member.dto.KakaoGeoResponse;
import com.dongnesari.comm.util.PropertyReader;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;

public class LocationService {

	private static LocationService instance;

	public static LocationService getInstance() {
		if (instance == null) instance = new LocationService();
		return instance;
	}
	
	private CommonDAO commonDAO = CommonDAO.getInstance();
	
	private static final String KAKAO_API_KEY = PropertyReader.getKakaoRestKey();
	
	private static final Map<String, String> REGION_NAME_MAP = new HashMap<>();

	static {
	    REGION_NAME_MAP.put("서울특별시", "서울시");
	    REGION_NAME_MAP.put("부산광역시", "부산시");
	    REGION_NAME_MAP.put("대구광역시", "대구시");
	    REGION_NAME_MAP.put("인천광역시", "인천시");
	    REGION_NAME_MAP.put("광주광역시", "광주시");
	    REGION_NAME_MAP.put("대전광역시", "대전시");
	    REGION_NAME_MAP.put("울산광역시", "울산시");
	    REGION_NAME_MAP.put("세종특별자치시", "세종시");
	    REGION_NAME_MAP.put("경기도", "경기");
	    REGION_NAME_MAP.put("강원도", "강원");
	    REGION_NAME_MAP.put("충청북도", "충북");
	    REGION_NAME_MAP.put("충청남도", "충남");
	    REGION_NAME_MAP.put("전라북도", "전북");
	    REGION_NAME_MAP.put("전라남도", "전남");
	    REGION_NAME_MAP.put("경상북도", "경북");
	    REGION_NAME_MAP.put("경상남도", "경남");
	    REGION_NAME_MAP.put("제주특별자치도", "제주");
	}
	
	private static String simplifyRegion(String fullName) {
	    return REGION_NAME_MAP.getOrDefault(fullName, fullName);
	}
	
	private static String districtMap2String(Map<String, String> districtMap) {
		StringJoiner sj = new StringJoiner(" ");
    	if(districtMap.containsKey("depth1")) {
    		sj.add(districtMap.get("depth1"));
    	}
    	if(districtMap.containsKey("depth2")) {
    		sj.add(districtMap.get("depth2"));
    	}
    	if(districtMap.containsKey("depth3")) {
    		sj.add(districtMap.get("depth3"));
    	}
    	
    	return sj.toString();
	}
	
	
	/**
	 * 지오코딩 메서드. 주소 넣으면 위/경도 좌표 반환함.
	 * 
	 * @param address
	 * @return
	 * @throws IOException
	 */
	public double[] getCoordsByAddress(String address) throws IOException {
	    String encodedAddress = URLEncoder.encode(address, StandardCharsets.UTF_8);
	    String apiUrl = "https://dapi.kakao.com/v2/local/search/address.json?query=" + encodedAddress;

	    HttpURLConnection conn = (HttpURLConnection) new URL(apiUrl).openConnection();
	    conn.setRequestMethod("GET");
	    conn.setRequestProperty("Authorization", "KakaoAK " + KAKAO_API_KEY);

	    int responseCode = conn.getResponseCode();
	    InputStream is;
	    if (responseCode == 200) {
	        is = conn.getInputStream();
	    } else {
	        is = conn.getErrorStream();
	    }

	    try (BufferedReader br = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {
	        StringBuilder sb = new StringBuilder();
	        String line;
	        while ((line = br.readLine()) != null) {
	            sb.append(line).append("\n");
	        }
	        String responseBody = sb.toString();

	        System.out.println("Response Code: " + responseCode);

	        Gson prettyGson = new GsonBuilder().setPrettyPrinting().create();
	        Object jsonObj = prettyGson.fromJson(responseBody, Object.class);
	        String prettyJson = prettyGson.toJson(jsonObj);
	        System.out.println(prettyJson);
	        
	        if (responseCode != 200) {
	            // 에러 발생 시 null 반환하거나 예외 던지기
	            return null;
	        }

	        Gson gson = new Gson();
	        KakaoGeoResponse response = gson.fromJson(responseBody, KakaoGeoResponse.class);

	        if (response.documents == null || response.documents.isEmpty()) {
	            return null;
	        }

	        KakaoGeoResponse.Document loc = response.documents.get(0);
	        return new double[]{
	            Double.parseDouble(loc.x),
	            Double.parseDouble(loc.y)
	        };
	    }
	}

	/**
     * 1. 단일 좌표에 대해 역지오코딩 호출해서 시 / 구 / 동 명 리턴(시 기준)<br>
     * Map key의 "depth1", "depth2", "depth3"에 들어있음.<br>
     * 없을 수도 있으니 null이 아닐 때만 꺼내 쓸 것
     */
    public Map<String, String> reverseGeocode(double lat, double lon) throws Exception {
        String apiUrl = String.format(
                "https://dapi.kakao.com/v2/local/geo/coord2regioncode.json?x=%s&y=%s",
                URLEncoder.encode(String.valueOf(lon), StandardCharsets.UTF_8),
                URLEncoder.encode(String.valueOf(lat), StandardCharsets.UTF_8));

        HttpURLConnection conn = (HttpURLConnection) new URL(apiUrl).openConnection();
        conn.setRequestMethod("GET");
        conn.setRequestProperty("Authorization", "KakaoAK " + KAKAO_API_KEY);

        int responseCode = conn.getResponseCode();

        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(
                        responseCode == 200 ? conn.getInputStream() : conn.getErrorStream(),
                        StandardCharsets.UTF_8))) {

            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = br.readLine()) != null) sb.append(line);

            if (responseCode != 200) {
                System.err.println("Error response from Kakao API: " + sb);
                return null;
            }

            Gson gson = new Gson();
            JsonObject root = gson.fromJson(sb.toString(), JsonObject.class);
            
//            Gson prettyGson = new GsonBuilder().setPrettyPrinting().create();
//            String prettyJson = prettyGson.toJson(root);
//            System.out.println("[Kakao API 역지오코딩 응답]");
//            System.out.println(prettyJson);

            if (!root.has("documents") || root.getAsJsonArray("documents").size() == 0) {
                return null;
            }
            
            if (!root.has("documents") || root.getAsJsonArray("documents").size() == 0) {
                return null;
            }

            // 첫번째 결과
            JsonObject doc = root.getAsJsonArray("documents").get(0).getAsJsonObject();
            
            Map<String, String> addressMap = new HashMap<String, String>();
            
            // 시/도 추출 후 깔끔하게 (region_1depth_name)
            if (doc.has("region_1depth_name")) {
                String depth1 = simplifyRegion(doc.get("region_1depth_name").getAsString());
                addressMap.put("depth1", depth1);
            }
            
            // 구 추출 (region_2depth_name)
            if (doc.has("region_2depth_name")) {
            	String depth2 = doc.get("region_2depth_name").getAsString();
            	addressMap.put("depth2", depth2);
            }
            
            // 행정동 추출 (region_3depth_name 필드)
            if (doc.has("region_3depth_name")) {
            	String depth3 = doc.get("region_3depth_name").getAsString();
            	addressMap.put("depth3", depth3);
            }
            
            return addressMap;
        }
    }

	/**
     * 중심 좌표 기준 반경 거리(m) 만큼 N방향 좌표 생성
     * @param lat 중심 위도
     * @param lon 중심 경도
     * @param distanceM 반경 거리(m)
     * @param directions 방향 개수 (4~16 권장)
     * @return 주변 좌표 리스트 (lat, lon 쌍)
     */
    public List<double[]> getSurroundingPoints(double lat, double lon, double distanceM, int directions) {
        if (directions < 4) directions = 4;
        if (directions > 16) directions = 16;

        List<double[]> points = new ArrayList<>();
        double angleStep = 360.0 / directions;

        for (int i = 0; i < directions; i++) {
            double angle = Math.toRadians(i * angleStep);

            double deltaLat = (distanceM * Math.cos(angle)) / 111320.0;
            double deltaLon = (distanceM * Math.sin(angle)) / (111320.0 * Math.cos(Math.toRadians(lat)));

            double newLat = lat + deltaLat;
            double newLon = lon + deltaLon;

            points.add(new double[]{newLat, newLon});
        }

        return points;
    }

    /**
     * 2. 위경도 리스트를 받아 역지오코딩 반복 수행, 중복 제거 Set 반환
     */
    public Set<String> getNeighborDistrictSet(List<double[]> coords) {
        Set<String> districts = new HashSet<>();

        for (double[] coord : coords) {
            try {
                Map<String, String> addressMap = reverseGeocode(coord[0], coord[1]);
                if (addressMap != null) {
                    districts.add( districtMap2String(addressMap) );
                }

                // 호출 제한 방지용 딜레이 (예: 50ms)
                Thread.sleep(50);

            } catch (Exception e) {
                System.err.println("역지오코딩 실패: " + e.getMessage());
            }
        }

        return districts;
    }
    
    /**
 	 * 주변 좌표 리스트를 받아 중복 제거된 행정동명을 JSON 배열 문자열로 반환
 	 */
 	public String getNeighborDistrictJson(List<double[]> surroundingPoints) throws IOException {
 	    Set<String> districtSet = getNeighborDistrictSet(surroundingPoints);
 	    Gson gson = new Gson();
 	    return gson.toJson(districtSet);
 	}
    
 // 주소 저장하고, 저장했으면 주소 기본키, 못했으면 0 반환.
 	public int storeThisAddressAndGetAddrId(AddressVO vo) throws Exception {
 		String address = vo.getBaseAddr() + vo.getPlusAddr();
 		
 		String district = address2District(address);
 		
 		vo.setDistrict(district);
 		
 		return commonDAO.insertAddress(vo);
 	}
    
 	public String address2District(String address) throws Exception {
 		double[] coord = getCoordsByAddress(address);
 		return districtMap2String(reverseGeocode(coord[1], coord[0]));
 	}
 	
 	
 	
 	
    public static void main(String[] args) throws IOException {
    	LocationService ls = LocationService.getInstance();
        String address = "대전 중구 오류동";

        // 1. 주소 → 좌표 (지오코딩)
        double[] centerCoords = ls.getCoordsByAddress(address);
        if (centerCoords == null) {
            System.err.println("주소로부터 좌표를 가져올 수 없습니다.");
            return;
        }

        System.out.printf("중심 좌표: 위도 = %.6f, 경도 = %.6f\n", centerCoords[1], centerCoords[0]);
        
        int meter = 750;
        // 2. 중심 좌표 기준 주변 좌표 생성 (1km, 8방향)
        List<double[]> surroundingPoints = ls.getSurroundingPoints(centerCoords[1], centerCoords[0], meter, 8);

        // 3. 주변 좌표 → 행정동명 역지오코딩
        Set<String> surroundingDistricts = ls.getNeighborDistrictSet(surroundingPoints);

        // 4. 결과 출력
        System.out.println("\n==== 주변 " + meter + "행정동 목록 (중복 제거됨) ====");
        for (String district : surroundingDistricts) {
            System.out.println("- " + district);
        }
        
        // 5. Json 방식으로도 출력해보기
        Gson gson = new Gson();
        String json = gson.toJson(surroundingDistricts);

        System.out.println(json);
    }

}