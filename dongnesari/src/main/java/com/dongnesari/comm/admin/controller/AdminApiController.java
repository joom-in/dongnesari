package com.dongnesari.comm.admin.controller;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.dongnesari.comm.admin.dto.ReportAnswerDTO;
import com.dongnesari.comm.boardSpecific.dto.ReportLabelResponseDTO;
import com.dongnesari.comm.boardSpecific.service.QueryService;
import com.dongnesari.comm.common.exception.관리자예외;
import com.dongnesari.comm.util.LDTGson;
import com.dongnesari.comm.util.ServletUtil;
import com.dongnesari.comm.util.하드코딩방지.비동기응답;
import com.google.gson.Gson;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class AdminApiController extends HttpServlet {
	private static final long serialVersionUID = 4L;

	// 로깅용 로거
	private static final Logger logger = LogManager.getLogger(AdminApiController.class);
	
	// 응답 작성할 Gson
	private Gson gson = LDTGson.create();

//	private IAdminService service = AdminServiceImpl.getService();
	private QueryService queryService = QueryService.getInstance();
//	private BoardService boardService = BoardService.getInstance();

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		logger.info("관리자 페이지의 비동기 요청 처리 중.");
		
		// 모든 응답은 json 형식으로 작성됩니다.
		response.setContentType("application/json;charset=UTF-8");
		String action = request.getPathInfo();
		switch (action) {
		case "/reportlist" :
			handleReportList(request, response);
			break;
		case "/handlereport" :
			handleHandleReport(request, response);
			break;
		default:
			response.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED);
		}
	}
	

	/**
	 * 비동기로 사이트 내 신고 목록 요청 시 응답하는 메서드
	 * @param request
	 * @param response
	 * @throws IOException
	 */	
	private void handleReportList(HttpServletRequest request, HttpServletResponse response) throws IOException {
		
		try {
			String requestJson = ServletUtil.readRequestBody(request);
			logger.info("요청값 : " + requestJson);
			
			List<ReportLabelResponseDTO> reportRabelList = queryService.setAdminReportListPage();
			Map<String, Object> responseMap = 비동기응답.성공.맵();
			responseMap.put("data", reportRabelList);
			response.getWriter().write(gson.toJson(responseMap));
		} catch(관리자예외 e) {
			e.printStackTrace();
			response.getWriter().write(gson.toJson(비동기응답.실패.맵()));
		}
	}
	
	/**
	 * 비동기로 사이트 내 신고 목록 요청 시 응답하는 메서드
	 * @param request
	 * @param response
	 * @throws IOException
	 */	
	private void handleHandleReport(HttpServletRequest request, HttpServletResponse response) throws IOException {
		String requestJson = ServletUtil.readRequestBody(request);
		ReportAnswerDTO dto = gson.fromJson(requestJson, ReportAnswerDTO.class);
		logger.info("요청값 : " + requestJson);
		
		try {
			queryService.handleReportAnswer(dto);
			response.getWriter().write(gson.toJson(비동기응답.성공.맵()));
		} catch(Exception e) {
			e.printStackTrace();
			Map<String, Object> resultMap = 비동기응답.실패.맵();
			resultMap.put("message", e.getMessage());
			response.getWriter().write(gson.toJson(resultMap));
		}
	}
}