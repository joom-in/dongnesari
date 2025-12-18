package com.dongnesari.comm.boardGeneral.controller;

import java.io.IOException;
import java.util.Map;

import com.dongnesari.comm.boardGeneral.dto.ScrapDTO;
import com.dongnesari.comm.boardGeneral.service.ScrapService;
import com.dongnesari.comm.member.dto.SessionDTO;
import com.dongnesari.comm.util.LDTGson;
import com.dongnesari.comm.util.ServletUtil;
import com.dongnesari.comm.util.하드코딩방지.어트리븉;
import com.google.gson.Gson;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/scrap/*")
public class ScrapController extends HttpServlet{
	private static final long serialVersionUID = 1L;
	//private static final Logger logger = LogManager.getLogger(ScrapController.class);
	
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String action = request.getPathInfo();
		if("/toggle".equals(action)) {
			handleScrapToggle(request, response);
		}else {
			response.sendError(HttpServletResponse.SC_NOT_FOUND);
		}
		
	}

	/**
	 * 스크랩 토글 처리
	 * @param request
	 * @param response
	 * @throws ServletException, IOException 
	 */
	private void handleScrapToggle(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// 0. 요청/응답을 json으로 만들어줄 친구 가져오고, 응답 방식 설정.
		Gson gson = LDTGson.create();
		response.setContentType("application/json;charset=UTF-8");
		
		// JSON 본문 읽고 파싱
		String requestJson = ServletUtil.readRequestBody(request);
		Map<String, String> jsonMap = gson.fromJson(requestJson, Map.class);
		
		//2. 로그인 세션 가져오기
		HttpSession session = request.getSession();
		SessionDTO loginData = (SessionDTO) session.getAttribute(어트리븉.로그인데이터.get());
		
		if (loginData == null) {
			response.getWriter().write(gson.toJson(Map.of("status", "no", "message", "로그인 필요")));
			return;
		}
		
		//postId 꺼내기
		int postId = Integer.parseInt(jsonMap.get("postId"));
		
		// 3. 서비스에 토글 요청
		ScrapDTO dto = new ScrapDTO();
		dto.setPostId(postId);
		dto.setMemId(loginData.getMemId());

		boolean nowScrapped = ScrapService.getInstance().toggleScrap(dto);

		// 4. 응답 반환
		response.getWriter().write(gson.toJson(
			nowScrapped
				? Map.of("status", "ok", "scrapped", true, "message", "스크랩 완료")
				: Map.of("status", "ok", "scrapped", false, "message", "스크랩 취소")
		));
		
	}
}
