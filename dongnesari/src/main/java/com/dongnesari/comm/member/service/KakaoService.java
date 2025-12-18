package com.dongnesari.comm.member.service;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;

import com.google.gson.Gson;
import com.google.gson.JsonObject;

public class KakaoService {
    // REST API 키로 반드시 교체하세요!
    private final String restApiKey  = "6aa498934077bf84c157d05936c2ca4b";
    private final String redirectUri = "http://localhost:8080/dongnesari/member/kakaoCallback.do";

    /** 1) 인가 코드로 액세스 토큰 발급 */
    public String getAccessToken(String code) throws IOException {
        URL url = new URL("https://kauth.kakao.com/oauth/token");
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("POST");
        conn.setDoOutput(true);
        conn.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");

        String params =
            "grant_type=authorization_code" +
            "&client_id=" + URLEncoder.encode(restApiKey, "UTF-8") +
            "&redirect_uri=" + URLEncoder.encode(redirectUri, "UTF-8") +
            "&code=" + URLEncoder.encode(code, "UTF-8");

        try (OutputStream os = conn.getOutputStream()) {
            os.write(params.getBytes("UTF-8"));
        }

        int responseCode = conn.getResponseCode();
        if (responseCode != 200) {
            // 에러 바디 읽어서 예외 처리
            try (BufferedReader br = new BufferedReader(new InputStreamReader(conn.getErrorStream(), "UTF-8"))) {
                StringBuilder err = new StringBuilder();
                String line;
                while ((line = br.readLine()) != null) err.append(line);
                throw new IOException("카카오 토큰 발급 오류: " + err);
            }
        }

        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(conn.getInputStream(), "UTF-8"))) {
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = br.readLine()) != null) sb.append(line);

            Gson gson = new Gson(); // Gson 객체 생성
            JsonObject json = gson.fromJson(sb.toString(), JsonObject.class); // Gson으로 직접 파싱

            
            return json.get("access_token").getAsString();
        }
    }

    /** 2) 액세스 토큰으로 프로필 조회 */
    public JsonObject getUserProfile(String accessToken) throws IOException {
        URL url = new URL("https://kapi.kakao.com/v2/user/me");
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");
        conn.setRequestProperty("Authorization", "Bearer " + accessToken);

        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(conn.getInputStream(), "UTF-8"))) {
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = br.readLine()) != null) sb.append(line);

            Gson gson = new Gson(); // Gson 객체 생성
            return gson.fromJson(sb.toString(), JsonObject.class);
        }
    }
}
