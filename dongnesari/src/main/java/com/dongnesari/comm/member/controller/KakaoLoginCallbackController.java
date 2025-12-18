package com.dongnesari.comm.member.controller;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.dongnesari.comm.member.dto.SessionDTO;
// import com.dongnesari.comm.util.비동기응답; // <<< 이 enum은 이제 사용하지 않습니다.
import com.dongnesari.comm.member.service.MemberService;
import com.dongnesari.comm.member.vo.MemberVO;
import com.google.gson.Gson; // JSON 파싱을 위해 여전히 필요 (카카오 API 응답 파싱)
import com.google.gson.JsonObject; // JSON 객체 처리를 위해 여전히 필요

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/**
 * 카카오 로그인 콜백 요청을 처리하는 전용 서블릿입니다.
 * 이 서블릿은 인가 코드를 받아 Access Token을 얻고, 사용자 정보를 조회하여 회원가입/로그인 처리를 합니다.
 * 로그인 성공/실패 여부에 따라 클라이언트를 다른 URL로 직접 리다이렉트합니다. (HTTP 302 Redirect)
 */
@WebServlet("/member/kakaoCallback.do")
public class KakaoLoginCallbackController extends HttpServlet {
    private static final long serialVersionUID = 4L;
    
    private static final Logger logger = LogManager.getLogger(KakaoLoginCallbackController.class);

    private MemberService memberService;

    // 이전 페이지 URL을 저장하는 세션 어트리뷰트 이름
    private static final String PREV_PAGE_URL_ATTR = "prevPageUrl"; 
    
    // !!! 핵심 수정: 로그인 사용자 정보를 저장하는 세션 어트리뷰트 이름을 boardHeader.jsp와 일치시킵니다. !!!
    private static final String LOGIN_DATA_ATTR = "login_data"; 

    // 중요: 카카오 REST API 키와 Redirect URI는 카카오 개발자 센터에 등록된 정보와 정확히 일치해야 합니다.
    // 실제 서비스 배포 시에는 보안상 별도의 설정 파일(예: properties 파일)에서 로드하는 것이 좋습니다.
    private static final String KAKAO_REST_API_KEY = "6aa498934077bf84c157d05936c2ca4b"; // TODO: 실제 키로 변경하세요.
    private static final String KAKAO_AUTH_SERVER_URL = "https://kauth.kakao.com/oauth/token";
    private static final String KAKAO_USER_INFO_API_URL = "https://kapi.kakao.com/v2/user/me";

    /**
     * 서블릿 초기화 시 MemberService 인스턴스를 가져옵니다.
     */
    @Override
    public void init() throws ServletException {
        super.init();
        memberService = MemberService.getInstance();
        logger.info("KakaoLoginCallbackController 초기화 완료.");
    }

    /**
     * GET 요청을 처리합니다. 카카오 인가 코드는 주로 GET 요청으로 전달됩니다.
     */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        handleKakaoCallback(req, resp);
    }

    /**
     * POST 요청을 처리합니다. 혹시 모를 POST 요청에도 대비합니다.
     */
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        handleKakaoCallback(req, resp);
    }

    /**
     * 카카오 로그인 콜백 요청을 처리하는 핵심 메서드입니다.
     * 인가 코드를 받아 Access Token을 얻고, 사용자 정보를 조회하여 회원가입/로그인 처리를 합니다.
     * 로그인 성공/실패 여부에 따라 클라이언트를 다른 URL로 직접 리다이렉트합니다.
     */
    private void handleKakaoCallback(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
        String code = req.getParameter("code"); 
        logger.info("카카오 콜백 요청 수신. 코드: {}", code);

        String finalRedirectUrl; // 최종적으로 브라우저가 리다이렉트될 URL

        try {
            if (code == null || code.isEmpty()) {
                logger.error("카카오 인가 코드가 없습니다.");
                finalRedirectUrl = req.getContextPath() + "/member/login?error=kakao_auth_failed";
                resp.sendRedirect(finalRedirectUrl); // 직접 리다이렉트
                return;
            }

            // 1. 인가 코드로 Access Token 요청
            String accessToken = getKakaoAccessToken(code, req.getContextPath());

            if (accessToken == null) {
                logger.error("카카오 Access Token 발급 실패. (API 키 또는 Redirect URI 불일치, 네트워크 문제 등 확인 필요)");
                finalRedirectUrl = req.getContextPath() + "/member/login?error=kakao_token_failed";
                resp.sendRedirect(finalRedirectUrl); // 직접 리다이렉트
                return;
            }

            // 2. Access Token으로 사용자 정보 요청
            Map<String, Object> kakaoUserInfo = getKakaoUserInfo(accessToken);

            if (kakaoUserInfo == null) {
                logger.error("카카오 사용자 정보 가져오기 실패.");
                finalRedirectUrl = req.getContextPath() + "/member/login?error=kakao_userinfo_failed";
                resp.sendRedirect(finalRedirectUrl); // 직접 리다이렉트
                return;
            }

            String kakaoId = String.valueOf(kakaoUserInfo.get("id"));
            String email = (String) kakaoUserInfo.get("email");
            String nickname = (String) kakaoUserInfo.get("nickname");

            logger.info("카카오 유저 정보 - ID: {}, Email: {}, Nickname: {}", kakaoId, email, nickname);

            // 3. MemberService를 통해 회원 여부 확인 및 처리 (회원가입 또는 로그인)
            MemberVO member = memberService.findOrCreateKakaoMember(kakaoId, email, nickname, null); 

            if (member != null) {
                HttpSession session = req.getSession();                
                SessionDTO sessionDTO = new SessionDTO(); 
                sessionDTO.setMemId(member.getMemId());      
                sessionDTO.setLoginId(member.getLoginId());  
                sessionDTO.setName(member.getName());        
                sessionDTO.setNickname(member.getNickname());
                sessionDTO.setKakaoId(kakaoId);

                // 로그인 정보를 세션에 저장 (boardHeader.jsp의 키와 일치시킴)
                session.setAttribute(LOGIN_DATA_ATTR, sessionDTO); 
                // 로그인 여부를 간단히 확인하는 용도 (선택 사항이지만 UI 변경에 유용)
                session.setAttribute("isLoggedIn", true); 

                logger.info("카카오 로그인 성공. 세션에 사용자 정보 저장됨: {}", sessionDTO.getLoginId());

                // 세션에서 이전 페이지 URL을 가져오고 제거
                String prevPageUrl = (String) session.getAttribute(PREV_PAGE_URL_ATTR);
                session.removeAttribute(PREV_PAGE_URL_ATTR);
                
                // 최종 리다이렉트 URL 결정
                // 유효한 이전 페이지 URL이 있고, 로그인/콜백 페이지로 다시 돌아가지 않는 경우
                if (prevPageUrl != null && !prevPageUrl.isEmpty() && 
                    prevPageUrl.startsWith(req.getContextPath()) && // 현재 웹 애플리케이션 내의 경로인지 확인
                    !prevPageUrl.contains(req.getContextPath() + "/member/login") && // 로그인 관련 페이지는 제외
                    !prevPageUrl.contains(req.getContextPath() + "/member/kakaoCallback.do")) { // 카카오 콜백 페이지는 제외
                    finalRedirectUrl = prevPageUrl;
                } else {
                    // 기본 페이지를 /board/list?board_name=테스트 로 설정 (임시 메인)
                    finalRedirectUrl = req.getContextPath() + "/main/home"; 
                }

                logger.info("카카오 로그인 최종 리다이렉트 URL (서버 직접 리다이렉트): {}", finalRedirectUrl);
                resp.sendRedirect(finalRedirectUrl); // 클라이언트를 최종 URL로 직접 리다이렉트
                
            } else {
                logger.error("카카오 회원 처리 후 MemberVO가 null입니다. MemberService 로직 확인 필요.");
                finalRedirectUrl = req.getContextPath() + "/member/login?error=kakao_process_failed";
                resp.sendRedirect(finalRedirectUrl); // 직접 리다이렉트
            }
        } catch (Exception e) {
            logger.error("카카오 로그인/회원가입 처리 중 오류 발생: {}", e.getMessage(), e);
            finalRedirectUrl = req.getContextPath() + "/member/login?error=server_error";
            resp.sendRedirect(finalRedirectUrl); // 직접 리다이렉트
        }
    }

    /**
     * 인가 코드로 카카오 Access Token을 얻는 메서드입니다.
     * @param code 카카오 인가 코드
     * @param contextPath 애플리케이션의 컨텍스트 경로 (Redirect URI 생성을 위해 필요)
     * @return 발급된 Access Token 문자열 또는 실패 시 null
     */
    private String getKakaoAccessToken(String code, String contextPath) {
        String accessToken = null;
        
        // TODO: 실제 서비스 배포 시 localhost:8080 부분을 실제 도메인과 포트로 변경해야 합니다.
        // 이 Redirect URI는 카카오 개발자 센터에 등록된 URI와 정확히 일치해야 합니다.
        String redirectUri = "http://localhost:8080" + contextPath + "/member/kakaoCallback.do"; 

        try {
            URL url = new URL(KAKAO_AUTH_SERVER_URL);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();

            conn.setRequestMethod("POST");
            conn.setDoOutput(true); // OutputStream으로 데이터를 전송하려면 true로 설정

            // 요청 파라미터 구성
            BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(conn.getOutputStream()));
            StringBuilder sb = new StringBuilder();
            sb.append("grant_type=authorization_code");
            sb.append("&client_id=" + KAKAO_REST_API_KEY); // REST API 키 사용
            sb.append("&redirect_uri=" + redirectUri);
            sb.append("&code=" + code);
            bw.write(sb.toString());
            bw.flush();

            int responseCode = conn.getResponseCode();
            logger.info("getKakaoAccessToken responseCode : {}", responseCode);

            // 응답 읽기
            BufferedReader br = null;
            if (responseCode == HttpURLConnection.HTTP_OK) { // 200 OK
                br = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            } else { // 에러 응답
                br = new BufferedReader(new InputStreamReader(conn.getErrorStream()));
            }

            String line;
            StringBuilder responseResult = new StringBuilder();
            while ((line = br.readLine()) != null) {
                responseResult.append(line);
            }
            String result = responseResult.toString();
            logger.info("getKakaoAccessToken response body : {}", result);

            if (responseCode == HttpURLConnection.HTTP_OK) {
                Gson gson = new Gson();
                JsonObject jsonObject = gson.fromJson(result, JsonObject.class);
                accessToken = jsonObject.get("access_token").getAsString();
            } else {
                logger.error("카카오 토큰 발급 오류 응답 (응답 코드: {}): {}", responseCode, result);
            }
            
            br.close();
            bw.close();
        } catch (IOException e) {
            logger.error("카카오 Access Token 요청 중 IOException 발생: {}", e.getMessage(), e);
        }
        return accessToken;
    }

    /**
     * Access Token을 사용하여 카카오 사용자 정보를 얻는 메서드입니다.
     * @param accessToken 발급받은 카카오 Access Token
     * @return 사용자 정보가 담긴 Map (id, email, nickname 등) 또는 실패 시 null
     */
    private Map<String, Object> getKakaoUserInfo(String accessToken) {
        Map<String, Object> userInfo = new HashMap<>();
        
        try {
            URL url = new URL(KAKAO_USER_INFO_API_URL);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST"); 
            conn.setRequestProperty("Authorization", "Bearer " + accessToken); 

            int responseCode = conn.getResponseCode();
            logger.info("getKakaoUserInfo responseCode : {}", responseCode);

            BufferedReader br = null;
            if (responseCode == HttpURLConnection.HTTP_OK) { // 200 OK
                br = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            } else { // 에러 응답
                br = new BufferedReader(new InputStreamReader(conn.getErrorStream()));
            }
            String line;
            StringBuilder responseResult = new StringBuilder();
            while ((line = br.readLine()) != null) {
                responseResult.append(line);
            }
            String result = responseResult.toString();
            logger.info("getKakaoUserInfo response body : {}", result);

            if (responseCode == HttpURLConnection.HTTP_OK) {
                Gson gson = new Gson();
                JsonObject jsonObject = gson.fromJson(result, JsonObject.class);

                userInfo.put("id", jsonObject.get("id").getAsLong()); 

                JsonObject kakaoAccount = null;
                if (jsonObject.has("kakao_account") && !jsonObject.get("kakao_account").isJsonNull()) {
                    kakaoAccount = jsonObject.getAsJsonObject("kakao_account");
                }

                if (kakaoAccount != null) { 
                    if (kakaoAccount.has("email") &&
                        !kakaoAccount.get("email_needs_agreement").getAsBoolean() && 
                        kakaoAccount.get("is_email_valid").getAsBoolean()) {
                        userInfo.put("email", kakaoAccount.get("email").getAsString());
                    } else {
                        userInfo.put("email", null); 
                        if (kakaoAccount.has("email_needs_agreement") && kakaoAccount.get("email_needs_agreement").getAsBoolean()) {
                             logger.warn("이메일 정보에 대한 사용자 동의가 필요합니다.");
                        } else if (kakaoAccount.has("is_email_valid") && !kakaoAccount.get("is_email_valid").getAsBoolean()) {
                             logger.warn("이메일 정보가 유효하지 않습니다.");
                        }
                    }

                    if (kakaoAccount.has("profile") && !kakaoAccount.get("profile").isJsonNull()) {
                        JsonObject profile = kakaoAccount.getAsJsonObject("profile");
                        if (profile.has("nickname") && !profile.get("nickname").isJsonNull()) {
                            userInfo.put("nickname", profile.get("nickname").getAsString());
                        } else {
                             userInfo.put("nickname", null);
                             logger.warn("프로필 닉네임 정보가 없거나 null입니다.");
                        }
                    } else {
                        userInfo.put("nickname", null); 
                        logger.warn("카카오 사용자 정보에 'profile' 필드가 없거나 null입니다. 사용자 동의 항목을 확인하세요.");
                    }
                } else {
                    logger.warn("카카오 사용자 정보에 'kakao_account' 필드가 없거나 null입니다. 사용자 동의 항목을 확인하세요.");
                    userInfo.put("email", null);
                    userInfo.put("nickname", null);
                }
            } else {
                logger.error("카카오 사용자 정보 오류 응답 (응답 코드: {}): {}", responseCode, result);
            }
            br.close();
        } catch (IOException e) {
            logger.error("카카오 사용자 정보 요청 중 IOException 발생: {}", e.getMessage(), e);
        }
        return userInfo;
    }
}