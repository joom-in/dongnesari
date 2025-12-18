package com.dongnesari.comm.boardGeneral.controller;

import java.io.IOException;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.dongnesari.comm.boardGeneral.service.ReplyService;
import com.dongnesari.comm.boardGeneral.vo.ReplyVO;
import com.dongnesari.comm.common.exception.댓글예외;
import com.dongnesari.comm.member.dto.SessionDTO;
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

@MultipartConfig
@WebServlet("/reply/*")
public class ReplyController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private static final Logger logger = LogManager.getLogger(ReplyController.class);
	private ReplyService rService = ReplyService.getInstance();

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String action = request.getPathInfo(); // 예: /main, /write, /view 등
		String query = request.getQueryString();
		logger.info("action: {}, query: {}", action, query);
		
		switch (action) {
//		case "/asdf":
//			handleAsdf(request, response);
//			break;
		default:
			response.sendError(HttpServletResponse.SC_NOT_FOUND);
		}
	}
	
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String action = request.getPathInfo();
		logger.info("action: {}", action);
		
		switch (action) {
		case "/insert":
			handleInsertReply(request, response);
			break;
		case "/delete":
			handleDeleteReply(request, response);
			break;
		default:
			response.sendError(HttpServletResponse.SC_NOT_FOUND);
		}
	}
	
	/**
	 * 요청 형식 : dongnesari/reply/insert<br>
	 * 메서드 : POST
	 * @param request json 직렬화한 댓글 대상 게시글번호, 댓글 내용 / session의 로그인 데이터
	 * @param response 작성 요청 처리에 따른 응답
	 * @author 송태호, 윤현준
	 */
	private void handleInsertReply(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// 1. 요청을 JSON으로 파싱 후 VO에 담기.
		String jsonStr = ServletUtil.readRequestBody(request);
		Gson gson = LDTGson.create();
		ReplyVO vo = gson.fromJson(jsonStr, ReplyVO.class);
		logger.info("요청받은 데이터 : " + jsonStr);
		
		// 2. 로그인 데이터 가져오기
		HttpSession session = request.getSession();
		SessionDTO loginData = (SessionDTO) session.getAttribute(어트리븉.로그인데이터.get());
		
		// 3. 서비스에 "해줘"
		response.setContentType("application/json;charset=UTF-8");
		try {
			rService.handleInsertRequest(vo, loginData);
			response.getWriter().write(gson.toJson(비동기응답.성공.맵()));
		} catch(댓글예외 e) {
			logger.fatal(e.getMessage());
			Map<String, Object> map = 비동기응답.실패.맵();
			map.put(비동기응답.필수요소.메시지(), e.getMessage());
			response.getWriter().write(gson.toJson(map));
		}
	}
	
	/**
	 * 요청 형식 : dongnesari/reply/delete<br>
	 * 메서드 : POST
	 * @param request text/plain으로 전달하는 삭제 대상 댓글번호 / session의 로그인 데이터
	 * @param response 삭제 요청 처리에 따른 응답
	 * @author 송태호, 윤현준
	 */
	private void handleDeleteReply(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// 1. 요청을 JSON으로 파싱 후 VO에 담기.
		String strReplyId = ServletUtil.readRequestBody(request);
		Gson gson = LDTGson.create();
		
		// 2. 로그인 데이터 가져오기
		HttpSession session = request.getSession();
		SessionDTO loginData = (SessionDTO) session.getAttribute(어트리븉.로그인데이터.get());
		
		// 3. 서비스에 "해줘" 후 응답
		response.setContentType("application/json;charset=UTF-8");
		try {
			rService.handleDeleteRequest(strReplyId, loginData);
			response.getWriter().write(gson.toJson(비동기응답.댓글삭제성공.맵()));
		} catch(댓글예외 e) {
			logger.fatal(e.getMessage());
			Map<String, Object> map = 비동기응답.실패.맵();
			map.put(비동기응답.필수요소.메시지(), e.getMessage());
			response.getWriter().write(gson.toJson(map));
		}
	}
}