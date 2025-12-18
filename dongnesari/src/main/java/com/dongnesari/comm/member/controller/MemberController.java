package com.dongnesari.comm.member.controller;

import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

import javax.mail.AuthenticationFailedException;
import javax.mail.internet.AddressException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.dongnesari.comm.boardGeneral.vo.PostVO;
import com.dongnesari.comm.common.exception.회원예외;
import com.dongnesari.comm.common.vo.AddressVO;
import com.dongnesari.comm.member.dto.ChangePasswordDTO;
import com.dongnesari.comm.member.dto.LoginDTO;
import com.dongnesari.comm.member.dto.ProfileImageDTO;
import com.dongnesari.comm.member.dto.PwResetDTO;
import com.dongnesari.comm.member.dto.SessionDTO;
import com.dongnesari.comm.member.dto.UserProfileDTO;
import com.dongnesari.comm.member.service.MemberService;
import com.dongnesari.comm.member.vo.EmailAuthVO;
import com.dongnesari.comm.member.vo.MemberVO;
import com.dongnesari.comm.util.LDTGson;
import com.dongnesari.comm.util.ServletUtil;
import com.dongnesari.comm.util.하드코딩방지.비동기응답;
import com.dongnesari.comm.util.하드코딩방지.어트리븉;
import com.google.gson.Gson;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;

@WebServlet("/member/*")
@MultipartConfig
public class MemberController extends HttpServlet {
	private static final long serialVersionUID = 3L;
	private MemberService service = MemberService.getInstance();
	
	private Gson gson = LDTGson.create();
	
	// 로깅용 로거
    private static final Logger logger = LogManager.getLogger(MemberController.class);
    
	@Override
	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	    String method = request.getMethod();
	    String action = request.getPathInfo();
	    String query = request.getQueryString();
	    logger.info("method: {}, action: {}, query: {}", method, action, query);

	    // 지원하는 요청 경로 목록
	    Set<String> validPaths = new HashSet<>();
	    validPaths.add("/login"); // GET + POST
	    validPaths.add("/register"); // GET + POST
	    validPaths.add("/profile");
	    validPaths.add("/logout");
	    validPaths.add("/lostidpw");
	    validPaths.add("/idfind");
	    validPaths.add("/foundid");
	    validPaths.add("/pwreset");
	    validPaths.add("/pwresetform");
	    
	    validPaths.add("/mypage");         // 마이페이지 메인
	    validPaths.add("/myPageInfo"); 
	    validPaths.add("/myProfileEdit");  // 본인 프로필 수정 폼 (myProfileEditForm.jsp)
	    
	    validPaths.add("/myProfileEdit.do");
	    validPaths.add("/login.do");
	    validPaths.add("/checkdupl.do");
	    validPaths.add("/checkduplnick.do");
	    validPaths.add("/sendcode.do");
	    validPaths.add("/checkemailcode.do");
	    validPaths.add("/sendidcode.do");
	    validPaths.add("/checkidfindcode.do");
	    validPaths.add("/pwresettask1.do");
	    validPaths.add("/pwresettask2.do");
	    validPaths.add("/updatepw.do");
	    validPaths.add("/kakaoCallback.do");  // 카카오
	    validPaths.add("/changePassword");     // 비밀번호 변경 폼
	    validPaths.add("/changePassword.do");  // 비밀번호 변경 처리

	    if (!validPaths.contains(action)) { // 이놈이 지원하는 경로가 아니면
	        response.sendError(HttpServletResponse.SC_NOT_FOUND); // 404 오류 보내기
	        return;
	    }
	    
	    switch(method) {
	    case "GET" :
	    	switch(action) {
	    	case "/login" :
	    		handleLoginGet(request, response);
	    		break;
	    	case "/register" : 
	    		handleRegisterGet(request, response);
	    		break;
	    	case "/profile" : 
	    		handleProfile(request, response);
	    		break;
	    	case "/logout" :
	    		handleLogout(request, response);
	    		break;
	    	case "/lostidpw" :
	    		handleLostIdPw(request, response);
	    		break;
	    	case "/idfind" :
	    		handleIdFind(request, response);
	    		break;
	    	case "/foundid" :
	    		handleFoundId(request, response);
	    		break;
	    	case "/pwreset" :
	    		handlePwReset(request, response);
	    		break;
	    	case "/pwresetform" :
	    		handlePwResetForm(request, response);
	    		break;
	    	case "/mypage" :
	    		handleMyPage(request, response);
	    		break;
	    	case "/myPageInfo" : 
	            handleMyPageInfo(request, response);
	            break;
	    	case "/myProfileEdit" : // <-- 이 case를 추가!
	            handleMyProfileEdit(request, response);
	            break;
	    	case "/changePassword":
	    	    handleChangePasswordForm(request, response);
	    	    break;
	    	default : 
	    		response.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED);
	    	}
	    	return;
	    	
	    case "POST" : 
	    	switch(action) {
	    	case "/checkdupl.do" :
	    		handleCheckDuplDo(request, response);
	    		break;
	    	case "/checkduplnick.do" :
	    		handleCheckDuplNickDo(request, response);
	    		break;
	    	case "/sendcode.do" :
	    		handleSendCodeDo(request, response);
	    		break;
	    	case "/checkemailcode.do" :
	    		handleCheckEmailCodeDo(request, response);
	    		break;
	    	case "/register" :
	    		handleRegisterPost(request, response);
	    		break;
	    	case "/login" :
	    		handleLoginPost(request, response);
	    		break;
	    	case "/sendidcode.do" :
	    		handleSendIdCodeDo(request, response);
	    		break;
	    	case "/checkidfindcode.do" :
	    		handleCheckIdFindCodeDo(request, response);
	    		break;
	    	case "/pwresettask1.do" :
	    		handlePwResetTask1Do(request, response);
	    		break;
	    	case "/pwresettask2.do" :
	    		handlePwResetTask2Do(request, response);
	    		break;
	    	case "/updatepw.do" :
	    		handleUpdatePwDo(request, response);
	    		break;
	    	case "/myProfileEdit.do" : 
	            handleMyProfileEditDo(request, response);
	            break;
	    	case "/changePassword.do" :
	    		handleChangePasswordDo(request, response);
	    		break;
	    	default : 
	    		response.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED);
	    	}
	    	return;
	    	
	    default : 
	    	response.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED);
	    	return;
	    }
	}
	
	/** 
	 * /dongnesari/member/login 으로 GET 요청 시 실행되어 로그인 폼 화면 제공.<br>
	 * 로그인되어 있으면 alert 하고 이전 페이지로 돌려보냄.<br>
	 * , 로그인 마친 후 돌아갈 주소를 세션에 저장.
	 * @author 송태호
	 */
	private void handleLoginGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession();
		SessionDTO loginData = (SessionDTO) session.getAttribute(어트리븉.로그인데이터.get());
		if(loginData != null) {
			ServletUtil.returnToBackPageWithMsg("이미 로그인되어 있습니다.", request, response);
		}
		session.invalidate();
		String referer = request.getHeader("Referer");
		request.getSession().setAttribute(어트리븉.돌려보낼주소.get(), referer);
		request.getRequestDispatcher("/WEB-INF/views/member/loginForm.jsp").forward(request, response);
	}
	
	/** 
	 * /dongnesari/member/register 로 GET 요청 시 실행되어 회원가입 폼 화면 제공.
	 * 세션 초기화(강제 로그아웃) 시킴.
	 * @author 송태호
	 */
	private void handleRegisterGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.getSession().invalidate();
		request.getRequestDispatcher("/WEB-INF/views/member/registerForm.jsp").forward(request, response);
	}

	private void handleProfile(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {
	    // 1. 파라미터로 memId를 받습니다.
	    String memId = request.getParameter("memId");
	    logger.info("프로필 조회 요청. memId: {}", memId);

	    

	    try {
	        // 2. memId로 프로필을 조회하는 서비스 메서드 호출
	        UserProfileDTO dto = service.getMyPageInfo(memId);

	        // 3. 조회된 DTO를 request 속성에 담아서 JSP로 포워드
	        request.setAttribute("profile", dto);
	        request.getRequestDispatcher("/WEB-INF/views/member/profile.jsp")
	               .forward(request, response);

	    } catch (IllegalStateException e) {
	        logger.error("프로필 조회 실패", e);
	        request.setAttribute("errorMsg", e.getMessage());
	        request.getRequestDispatcher("/WEB-INF/views/common/error.jsp")
	               .forward(request, response);
	    }
	}

	/** 
	 * /dongnesari/member/lostidpw 로 GET 요청 시 실행되어 ID/PW 찾기 화면 제공.
	 * @author 송태호
	 */
	private void handleLostIdPw(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// 아이디 비밀번호 찾기를 로그인 상태에서 하는것도 이상하므로 강제 로그아웃.
		request.getSession().invalidate();
		request.getRequestDispatcher("/WEB-INF/views/member/lostidpw.jsp").forward(request, response);
	}
	
	/** 
	 * /dongnesari/member/idfind 로 GET 요청 시 실행되어 ID 찾기 폼(이메일 인증) 제공.
	 * @author 송태호
	 */
	private void handleIdFind(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.getRequestDispatcher("/WEB-INF/views/member/idFind.jsp").forward(request, response);
	}
	
	/** 
	 * /dongnesari/member/logout 으로 GET 요청 시 실행되어, 세션을 초기화함.
	 * 이 주소를 요청한 주소를 refer에 저장해두고, 간단한 검사 후 리다이렉트.
	 * @author 송태호
	 */
	private void handleLogout(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// 세션에 저장한 로그인데이터 삭제
		request.getSession().invalidate();
		
		// 리퍼러에 저장된, 이 요청 하기 전 주소를 가져와서 다시 거기로 보내기
		String referer = request.getHeader("Referer");
		logger.info("referer : " + referer);
		
	    if (referer != null && referer.startsWith(request.getScheme() + "://" + request.getServerName())) {
	        response.sendRedirect(referer);
	    } else { // referer가 없거나 외부 도메인이면 로그인 화면으로
	        response.sendRedirect(request.getContextPath() + "/member/login");
	    }
	}
	
	private void handleFoundId(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession();
		if(session.getAttribute(어트리븉.찾은아이디들.get()) == null) {
			response.sendError(HttpServletResponse.SC_UNAUTHORIZED);
			return;
		}
		
		request.setAttribute(어트리븉.찾은아이디들.get(), session.getAttribute(어트리븉.찾은아이디들.get()));
		session.invalidate();
		
		request.getRequestDispatcher("/WEB-INF/views/member/foundId.jsp").forward(request, response);
	}
	
	private void handlePwReset(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.getRequestDispatcher("/WEB-INF/views/member/pwReset.jsp").forward(request, response);
	}
	
	private void handlePwResetForm(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession();
		String loginId = (String) session.getAttribute("pwReset-loginId");
		if(loginId == null) {
			request.setAttribute("errorMsg", "잘못된 요청입니다.");
			request.getRequestDispatcher("/WEB-INF/views/common/error.jsp").forward(request, response);
			return;
		}
		
		request.getRequestDispatcher("/WEB-INF/views/member/pwResetForm.jsp").forward(request, response);
	}
	
	private void handleCheckDuplDo(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// 요청 바디(JSON) 읽기
	    String loginId = ServletUtil.readRequestBody(request);
	    
	    logger.info("어 아이디 중복확인중이여");
		logger.info(loginId);
	    
	    
	    
	    boolean available = service.isAvailableId(loginId);
	    
	    // 중복체크 결과 전송
        Map<String, String> result = new HashMap<>();
        result.put("status", available ? "ok" : "no");
	    
        Gson gson = new Gson();
        response.setContentType("application/json");
        response.getWriter().write(gson.toJson(result));
	}
	
	private void handleCheckDuplNickDo(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// 요청 바디(JSON) 읽기
		String nickname = ServletUtil.readRequestBody(request);
		
		logger.info("어 닉네임 중복확인중이여");
		logger.info(nickname);
		
		
		
		boolean available = service.isAvailableNickname(nickname);
		
		// 중복체크 결과 전송
		Map<String, String> result = new HashMap<>();
		result.put("status", available ? "ok" : "no");
		
		Gson gson = new Gson();
		response.setContentType("application/json");
		response.getWriter().write(gson.toJson(result));
	}
	
	private void handleSendCodeDo(HttpServletRequest request, HttpServletResponse response) 
	        throws ServletException, IOException {
	    // 1) 요청 바디 읽기
	    String email = ServletUtil.readRequestBody(request).trim();

	    // 2) 양쪽 따옴표(") 제거
	    if (email.startsWith("\"") && email.endsWith("\"") && email.length() > 1) {
	        email = email.substring(1, email.length() - 1);
	    }

	    logger.info("어 이메일 보낼준비중이여 → [" + email + "]");

	    Map<String, String> result = new HashMap<>();

	    try {
	        String code = service.sendCodeToThisEmail(email);

	        String token = UUID.randomUUID().toString();
	        request.getSession().setAttribute("emailAuthToken", token);
	        service.storeEmailAuthRecrod(email, code, token);

	        result.put("status", "ok");
	    } catch (AddressException e) {
	        result.put("status", "no");
	        result.put("msg", "해당 주소로 이메일을 보내지 못했습니다.");
	    }

	    response.setContentType("application/json;charset=UTF-8");
	    response.getWriter().write(new Gson().toJson(result));
	}
	
	private void handleCheckEmailCodeDo(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// 요청 바디(JSON) 읽기
		String jsonStr = ServletUtil.readRequestBody(request);
		
		logger.info("어 보낸 이메일이랑 코드랑 세션 확인하는중이여");
		logger.info(jsonStr);
		
		HttpSession session = request.getSession();
		String authToken = (String) session.getAttribute("emailAuthToken");
		
		Map<String, String> result = new HashMap<>();
		Gson gson = LDTGson.create();
		
		if(authToken == null) {
			result.put("status", "no-auth-token");
		} else {
			EmailAuthVO vo = gson.fromJson(jsonStr, EmailAuthVO.class);
			vo.setAuthToken(authToken);
			
			
			
			boolean ok = service.verifyEmailAuth(vo);
			
			if(ok) {
				result.put("status", "ok");
				session.removeAttribute("emailAuthToken");
				session.setAttribute("verifiedEmail", vo.getEmail());
			} else {
				result.put("status", "not-found");
			}
		}
		
		response.setContentType("application/json");
		response.getWriter().write(gson.toJson(result));
	}
	
	private void handleRegisterPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// 1. 회원가입 요청한 정보와, 인증을 거쳐 세션에 저장된 "인증된 이메일"을 가져온다.
		String jsonStr = ServletUtil.readRequestBody(request);
		HttpSession session = request.getSession();
		String verifiedEmail = (String) session.getAttribute("verifiedEmail");
		
		// 2. 역직렬화해 필요한 VO에 각각 넣고,
		Gson gson = LDTGson.create();
		MemberVO memberVO = gson.fromJson(jsonStr, MemberVO.class);
		AddressVO addressVO = gson.fromJson(jsonStr, AddressVO.class);
		
		Map<String, String> result = new HashMap<>(); // 보낼 메시지 작성용
		
		response.setContentType("application/json");
		try {
			service.registerThisMan(memberVO, addressVO, verifiedEmail); // 회원가입 시켜
			session.invalidate();
			response.getWriter().write(gson.toJson(비동기응답.성공.맵()));
		} catch (회원예외 e) {
			result.put("status", "no");
			result.put("errorMsg", e.getMessage());
		}
	}
	
	private void handleLoginPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// 1. 요청 바디(JSON) 읽기
	    String jsonStr= ServletUtil.readRequestBody(request);
	    LoginDTO dto = gson.fromJson(jsonStr, LoginDTO.class);
	    
	    // 2. 응답.
	    response.setContentType("application/json");
	    try {
	        SessionDTO sessionDTO = service.login(dto); // 로그인 검증
	        HttpSession session = request.getSession();
	        String redirect_url = (String) session.getAttribute(어트리븉.돌려보낼주소.get());
	        if(redirect_url == null || redirect_url.isBlank()) redirect_url = request.getContextPath() + "/main/home";
	        if(redirect_url.contains("member")) redirect_url = request.getContextPath() + "/main/home";
	        session.invalidate();
	        request.getSession().setAttribute(어트리븉.로그인데이터.get(), sessionDTO);

	        // 로그인 성공 응답용 맵 만들고, url 달아주고, json으로 직렬화해 전송
	        Map<String, Object> resultMap = 비동기응답.성공.맵();
	        resultMap.put("redirect_url", redirect_url);
	        response.getWriter().write(gson.toJson(resultMap));
	    } catch (회원예외 e) {
	        Map<String, Object> result = 비동기응답.로그인실패.맵();
	        result.put(비동기응답.필수요소.메시지(), e.getMessage());
	        response.getWriter().write(gson.toJson(result));
	    }
	}
	
	private void handleSendIdCodeDo(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// 요청 바디(JSON) 읽기
		String email = ServletUtil.readRequestBody(request);
		
		logger.info("아이디찾기용 코드 보낼 준비중.");
		logger.info(email);
		
		
		Map<String, String> result = new HashMap<>();
		
		String code;
		try {
			code = service.sendIdCodeToThisEmail(email);
			
			String uuid = UUID.randomUUID().toString();
			HttpSession session = request.getSession();
			session.setAttribute("emailAuthToken", uuid);
			service.storeEmailAuthRecrod(email, code, uuid);
			
			result.put("status", "ok");
		} catch (AddressException e) {
			result.put("status", "no");
			result.put("msg", "해당 주소로 이메일을 보내지 못했습니다.");
		} catch (AuthenticationFailedException e) {
			result.put("status", "no");
			result.put("msg", "송신 메일 주소로 로그인하는 데 실패했습니다.");
		}
		
		Gson gson = new Gson();
		response.setContentType("application/json");
		response.getWriter().write(gson.toJson(result));
	}
	
	private void handleCheckIdFindCodeDo(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// 요청 바디(JSON) 읽기
		String jsonStr = ServletUtil.readRequestBody(request);
		
		logger.info("보낸 아디찾기용 이메일&코드랑 세션의 코드 확인하는중");
		logger.info(jsonStr);
		
		HttpSession session = request.getSession();
		String authToken = (String) session.getAttribute("emailAuthToken");
		
		Map<String, String> result = new HashMap<>();
		Gson gson = LDTGson.create();
		
		if(authToken == null) {
			result.put("status", "no-auth-token");
		} else {
			EmailAuthVO vo = gson.fromJson(jsonStr, EmailAuthVO.class);
			vo.setAuthToken(authToken);
			
			
			
			boolean checkResult = service.verifyEmailAuth(vo);
			
			if(checkResult) {
				String email = vo.getEmail();
				PwResetDTO pwDto = new PwResetDTO();
				pwDto.setEmail(email);
				List<String> loginIds = service.findLoginIds(pwDto);
				
				result.put("status", "ok");
				session.removeAttribute("emailAuthToken");
				session.setAttribute(어트리븉.찾은아이디들.get(), loginIds);
			} else {
				result.put("status", "not-found");
			}
		}
		
		response.setContentType("application/json");
		response.getWriter().write(gson.toJson(result));
	}
	
	private void handlePwResetTask1Do(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// 요청 바디(JSON) 읽기
		String jsonStr = ServletUtil.readRequestBody(request);
		
		logger.info("비번찾기 중 아이디, 이메일확인");
		logger.info(jsonStr);
		
		Gson gson = LDTGson.create();
		PwResetDTO dto = gson.fromJson(jsonStr, PwResetDTO.class);
		
		
		
		Map<String, String> result = new HashMap<>();
		
		
		if(!service.isThisInfoExistInOurSite(dto)) { // 입력한 아이디, 이메일이 실제로 있으면 
			result.put("status", "no");
			result.put("code", "member-not-found");
		} else {
			logger.info(dto.getEmail() + "로 비번찾기용 코드 보낼 준비중.");
			String email = dto.getEmail();
			
			String code;
			response.setContentType("application/json");
			try {
				code = service.sendIdCodeToThisEmail(email);
				
				String uuid = UUID.randomUUID().toString();
				HttpSession session = request.getSession();
				session.setAttribute("emailAuthToken", uuid);
				service.storeEmailAuthRecrod(email, code, uuid);
				
				result.put("status", "ok");
			} catch (AddressException e) {
				result.put("status", "no");
				result.put("code", "cant-send-email");
			} catch (AuthenticationFailedException e) {
				result.put("status", "no");
				result.put("code", "server-error");
				logger.fatal("emailsender.properties의 아이디/비밀번호로 로그인에 실패함.");
			}
			
		}
		
		
		response.getWriter().write(gson.toJson(result));
	}
	
	private void handlePwResetTask2Do(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// 요청 바디(JSON) 읽기
		String jsonStr = ServletUtil.readRequestBody(request);
		
		logger.info("비밀번호 재설정을 위해 요청에 넣은 loginId & email & code / + sessionCode 확인중.");
		
		HttpSession session = request.getSession();
		String authToken = (String) session.getAttribute("emailAuthToken");

		logger.info(jsonStr);
		logger.info(authToken);
		
		Gson gson = LDTGson.create();
		PwResetDTO dto = gson.fromJson(jsonStr, PwResetDTO.class);
		
		Map<String, String> result = new HashMap<>();
		
		if(authToken == null) { // 세션 코드가 없으면 오류
			result.put("status", "no");
			result.put("code", "no-auth-token");
		} else {
			EmailAuthVO vo = gson.fromJson(jsonStr, EmailAuthVO.class);
			vo.setAuthToken(authToken);
			
			
			
			if(service.checkThisEmailData(vo)) {
				result.put("status", "ok");
				session.removeAttribute("emailAuthToken");
				session.setAttribute(어트리븉.비번바꿀아이디.get(), dto.getLoginId());
			} else {
				result.put("status", "no");
				result.put("code", "not-found");
			}
		}
		
		response.setContentType("application/json");
		response.getWriter().write(gson.toJson(result));
	}
	
	private void handleUpdatePwDo(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// 요청 바디(JSON) 읽기
		String jsonStr = ServletUtil.readRequestBody(request);
		// 응답 준비
		Map<String, String> result = new HashMap<>();
		
		logger.info("비밀번호 재설정 요청 확인중.");
		
		HttpSession session = request.getSession();
		String sessionLoginId = (String) session.getAttribute("pwReset-loginId");
		
		Gson gson = LDTGson.create();
		LoginDTO dto = gson.fromJson(jsonStr, LoginDTO.class);
		
		logger.info(jsonStr);
		logger.info("세션에 떠있는 비밀번호 변경 대상 loginId : " + sessionLoginId);
		
		if( !sessionLoginId.equals( dto.getLoginId() ) ) { // 세션에 저장해둔, 클라이언트가 건들지 못하는 비번변경대상 아이디가 실제 유저가 요청한것과 다르면
			result.put("status", "no");
			result.put("code", "another-id");
			result.put("errormsg", "비밀번호 변경을 요청하셨던 아이디와 다릅니다.");
			return;
		} 
		
		session.invalidate(); // 세션에 띄운거 다 삭제
		
		
		try {
			service.updatePw(dto);
			result.put("status", "ok");
		} catch (IllegalArgumentException e) {
			result.put("status", "no");
			result.put("code", "pattern-invalid");
			result.put("errormsg", "사이트 규칙에 어긋나는 비밀번호 패턴을 요청하셨습니다.");
		}
		
		response.setContentType("application/json");
		response.getWriter().write(gson.toJson(result));
	}
	
	private void handleMyPage(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	    HttpSession session = request.getSession();
	    SessionDTO sessionDTO = (SessionDTO) session.getAttribute(어트리븉.로그인데이터.get());

	    if (sessionDTO == null) {
	        logger.warn("마이페이지 접근 시도: 로그인되지 않은 사용자.");
	        response.sendRedirect(request.getContextPath() + "/member/login?error=not_logged_in");
	        return; 
	    }

	    try {
	        
	        
	        String memId = sessionDTO.getMemId();
	        
	        UserProfileDTO myPageInfo = service.getMyPageInfo(memId); 
	        
	        request.setAttribute("myPageInfo", myPageInfo);
	        request.getRequestDispatcher("/WEB-INF/views/member/mypage.jsp").forward(request, response);

	    } catch (Exception e) {
	        logger.error("마이페이지 정보 조회 중 오류 발생. memId: {}", sessionDTO.getMemId(), e);
	        request.setAttribute("errorMsg", "회원 정보를 불러오는 중 오류가 발생했습니다. 다시 시도해 주세요.");
	        request.getRequestDispatcher("/WEB-INF/views/common/error.jsp").forward(request, response);
	    }
	}
	
	private void handleMyPageInfo(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	    HttpSession session = request.getSession();
	    SessionDTO sessionDTO = (SessionDTO) session.getAttribute(어트리븉.로그인데이터.get());

	    if (sessionDTO == null) {
	        response.sendError(HttpServletResponse.SC_UNAUTHORIZED);
	        return;
	    }

	    try {
	    	 String memId = sessionDTO.getMemId();

	    	    // 1) 기본 정보
	    	    UserProfileDTO myPageInfo = service.getMyPageInfo(memId);
	    	    request.setAttribute("myPageInfo", myPageInfo);

	    	    // 2) 내가 작성한 글 목록 — 여기서 memberService 가 아니라 service.getMyPosts(...) 로 호출!
	    	    List<PostVO> myPosts = service.getMyPosts(memId);
	    	    request.setAttribute("myPagePosts", myPosts);

	    	    // 3) JSP 프래그먼트 포워드
	    	    request.getRequestDispatcher("/WEB-INF/views/member/myPageInfoSummary.jsp")
	    	           .forward(request, response);

	    	} catch (Exception e) {
	        logger.error("마이페이지 기본정보 조회 중 오류", e);
	        response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
	        response.getWriter().write("정보를 불러오는 중 오류가 발생했습니다.");
	    }
	}
	
	  private void handleMyProfileEdit(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// 1. 세션에서 현재 로그인한 사용자의 정보를 가져옵니다.
		    HttpSession session = request.getSession();
		    SessionDTO sessionUser = (SessionDTO) session.getAttribute("login_data"); // "login_data"는 실제 사용하는 세션 키에 맞게 수정

		    // 로그인 안 된 사용자는 로그인 페이지로 보냅니다.
		    if (sessionUser == null) {
		        response.sendRedirect(request.getContextPath() + "/member/login");
		        return;
		    }

		    // ★★★ 여기가 가장 중요합니다 ★★★
		    // 2. 서비스(Service)를 통해 사용자의 모든 최신 정보를 DB에서 다시 조회합니다.
		    // 이 UserProfileDTO 안에는 반드시 사진 정보(picOrder)가 포함되어 있어야 합니다.
		    UserProfileDTO myPageInfo = service.getMyPageInfo(sessionUser.getMemId()); // 'memberService'는 실제 사용하는 서비스 객체 이름

		    // 3. 조회한 완전한 정보를 "myPageInfo"라는 이름으로 request에 담습니다.
		    request.setAttribute("myPageInfo", myPageInfo);
		    
		    // 4. 프로필 수정 폼 JSP로 포워드합니다.
		    request.getRequestDispatcher("/WEB-INF/views/member/myProfileEditForm.jsp").forward(request, response);
		}


	  private void handleMyProfileEditDo(HttpServletRequest request,
	          HttpServletResponse response)
	          throws ServletException, IOException {
	      response.setContentType("application/json; charset=UTF-8");
	      Gson gson = new Gson();
	      Map<String, String> result = new HashMap<>();

	      // --- 로그인 체크 ---
	      HttpSession session = request.getSession(false);
	      SessionDTO sessionDTO = (session == null)
	              ? null
	              : (SessionDTO) session.getAttribute(어트리븉.로그인데이터.get());
	      if (sessionDTO == null) {
	          result.put("status", "error");
	          result.put("msg", "세션이 만료되었거나 로그인이 필요합니다.");
	          response.getWriter().write(gson.toJson(result));
	          return;
	      }

	      try {
	          // --- 파라미터 수집 ---
	          String nickname = request.getParameter("nickname");
	          String email = request.getParameter("email");
	          if (email != null && email.trim().isEmpty()) {
	              email = null;
	          }
	          String bio = request.getParameter("bio");
	          String picAction = request.getParameter("picAction");
	          String isAddrChanged = request.getParameter("isAddressChanged");
	          String zipcode = request.getParameter("zipcode");
	          String baseAddr = request.getParameter("baseAddr");
	          String plusAddr = request.getParameter("plusAddr");
	          Part imagePart = request.getPart("profileImage");

	          // --- 기존 주소 ID ---
	          UserProfileDTO current = service.getMyPageInfo(sessionDTO.getMemId());
	          Integer addrId = current.getAddrId();

	          // --- DTO 세팅 ---
	          UserProfileDTO dto = new UserProfileDTO();
	          dto.setMemId(sessionDTO.getMemId());
	          dto.setNickname(nickname);
	          dto.setEmail(email);
	          dto.setBio(bio);
	          dto.getProfile().setPicAction(picAction);

	          if ("true".equals(isAddrChanged)) {
	              dto.setAddressChanged(true);
	              dto.setAddrId(addrId);
	              dto.setZipcode(zipcode);
	              dto.setBaseAddr(baseAddr);
	              dto.setPlusAddr(plusAddr);
	          }

	          // --- (1) 서비스 호출하여 DB 업데이트 ---
	          service.updateProfileAndAddress(dto, imagePart, request.getServletContext());

	          // ====================================================================
	          // ★★★ 여기가 수정된 핵심 부분입니다 ★★★
	          // ====================================================================
	          // (2) DB 업데이트가 성공했으므로, 가장 최신 정보를 DB에서 다시 조회합니다.
	          UserProfileDTO updatedUserInfo = service.getMyPageInfo(sessionDTO.getMemId());

	          // (3) 조회한 최신 정보로 세션 DTO를 갱신합니다.
	          sessionDTO.setNickname(updatedUserInfo.getNickname());
	          sessionDTO.setPicOrder(updatedUserInfo.getProfile().getPicOrder());

	          // (4) 갱신된 DTO를 세션에 다시 저장합니다.
	          session.setAttribute(어트리븉.로그인데이터.get(), sessionDTO);
	          // ====================================================================

	          result.put("status", "ok");

	      } catch (Exception e) {
	          logger.error("handleMyProfileEditDo 오류", e);
	          result.put("status", "error");
	          result.put("msg", "정보 수정 중 오류가 발생했습니다: " + e.getMessage());
	      }

	      response.getWriter().write(gson.toJson(result));
	  }
	    
	    /**
	     * 비밀번호 변경 폼 표시
	     */
	    private void handleChangePasswordForm(HttpServletRequest req, HttpServletResponse resp)
	            throws ServletException, IOException {
	        req.getRequestDispatcher("/WEB-INF/views/member/changePasswordForm.jsp")
	            .forward(req, resp);
	    }
	 
	    /**
	     * 비밀번호 변경 처리
	     */
	    private void handleChangePasswordDo(HttpServletRequest req, HttpServletResponse resp)
	            throws ServletException, IOException {
	        String json = ServletUtil.readRequestBody(req);
	        ChangePasswordDTO dto = new Gson().fromJson(json, ChangePasswordDTO.class);
	        Map<String,String> result = new HashMap<>();
	        
	        HttpSession session = req.getSession();
	        String loginId = (String) session.getAttribute("loginId");

	        try {
	        	MemberService.getInstance().changePassword(dto, session); 
	            result.put("status","ok");
	        } catch (IllegalArgumentException e) {
	            result.put("status","no");
	            result.put("msg", e.getMessage());
	        }
	        resp.setContentType("application/json; charset=UTF-8");
	        resp.getWriter().write(new Gson().toJson(result));
	    }
	    
	    @Override
	    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	        String uri = req.getRequestURI();
	        if (uri.endsWith("/mypage")) {      

	            handleMyPage(req, resp);
	        } else if (uri.endsWith("/myProfileEdit")) {
	            handleMyProfileEdit(req, resp);
	        } else {
	            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
	        }
	    }

	    @Override
	    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	        String uri = req.getRequestURI();
	        if (uri.endsWith("/myProfileEdit.do")) {
	            handleMyProfileEditDo(req, resp);
	        } else {
	            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
	        }
	    }
}