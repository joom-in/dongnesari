package com.dongnesari.comm.boardSpecific.controller;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.dongnesari.comm.boardSpecific.dto.ReportDetailDTO;
import com.dongnesari.comm.boardSpecific.service.QueryService;
import com.dongnesari.comm.boardSpecific.vo.QueryVO;
import com.dongnesari.comm.boardSpecific.vo.ReportVO;
import com.dongnesari.comm.common.exception.게시판예외;
import com.dongnesari.comm.common.exception.댓글예외;
import com.dongnesari.comm.common.exception.회원예외;
import com.dongnesari.comm.common.exception.신고예외;
import com.dongnesari.comm.member.dto.SessionDTO;
import com.dongnesari.comm.util.LDTGson;
import com.dongnesari.comm.util.ServletUtil;
import com.dongnesari.comm.util.하드코딩방지.비동기응답;
import com.dongnesari.comm.util.하드코딩방지.어트리븉;
import com.dongnesari.comm.util.하드코딩방지.파라미터;
import com.google.gson.Gson;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

//사용자의 문제 제기 또는 요청(질의)를 처리하는 컨트롤러
@MultipartConfig
@WebServlet("/query/*")
public class QueryController extends HttpServlet {
	private static final long serialVersionUID = 4L;

	private static final Logger logger = LogManager.getLogger(QueryController.class);	
	private Gson gson = LDTGson.create();
	private QueryService queryService = QueryService.getInstance();

	/**
	 * GET 방식 요청에 대한 분기 처리 메서드
	 * 
	 * 요청 경로에 따라 신고 폼, 내 신고 목록, 신고 상세보기 기능을 처리함
	 * ex) /query/report/form, /query/myreport 등
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// 요청 URI에서 /query 이후 경로 추출 (e.g., /report/form)
		String action = request.getPathInfo();
		
		// 쿼리 스트링 파라미터 추출 (e.g., type=댓글&info=123)
		String query = request.getQueryString();
		
		logger.info("action: {}, query: {}", action, query); //디버깅용
		
		// 경로(action)에 따라 기능 분기 처리 -- 하나의 서블릿이 여러 기능을 처리하도록
		switch (action) {
		case "/report/form" :
			handleForm(request, response); //신고 작성 폼
			break;
		case "/myreport" :
			handleMyReport(request, response); //내 신고 목록
			break;
		case "/report/detail" :
			handleReportDetail(request, response); //신고 상세 조회
			break;
		default:
			//위에 정의되지 않은 경로로 접근시 404 응답	
			response.sendError(HttpServletResponse.SC_NOT_FOUND);
		}
	}
	
	/**
	 * 신고 폼 요청. 메서드 : GET<br>
	 * 요청 형식 : dongnesari/query/report?type=XX&info=YY<br>
	 * 
	 * @param request XX : 신고대상타입(회원/글/댓글) / YY : 신고대상 식별번호(기본키)
	 * @param response ReportVO에 신고대상타입&식별자, 그리고 reason에 임시로 대상 설명 넣어서 반환 
	 * @author 송태호
	 * @throw 각종예외 : 신고 대상이 부적절할 때, 로그인하지 않았을 때 예외 페이지로.
	 */
	private void handleForm(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		// 1. 신고자가 원하는 신고 타입, 신고 대상 가져오기 --하드코딩 방지 enum
		String targetType = request.getParameter(파라미터.타입.get()); //신고타입
		String targetInfo = request.getParameter(파라미터.정보.get()); //신고정보
		
		//vo 객체를 만들어 위에서 가져온 신고타입/정보를 담음
		ReportVO vo = new ReportVO();
		
		vo.setTargetType(targetType);
		vo.setTargetInfo(targetInfo);
		
		// 2. 로그인 데이터(로그인해야 신고할 수 있으니) 가져오기
		HttpSession session = request.getSession();
		SessionDTO loginData = (SessionDTO) session.getAttribute(어트리븉.로그인데이터.get());
		
		// 3. 신고 대상에 대한 설명 데이터를 준비하고, jsp로 전달
		try {
			String target = queryService.setReportFrom(vo, loginData); //신고 대상에 대한 정보
			request.setAttribute(어트리븉.신고대상.get(), vo); //vo 객체를 jsp로 넘김..
			request.setAttribute(어트리븉.신고대상설명.get(), target);
			
			//Referer 헤더는 직전에 보던 페이지 URL을 의미
			String referer = request.getHeader("Referer");
			request.setAttribute(어트리븉.돌려보낼주소.get(), referer);
			
			request.getRequestDispatcher("/WEB-INF/views/query/reportForm.jsp").forward(request, response);
		} catch(게시판예외 | 댓글예외 | 신고예외 | 회원예외 e) { //멀티 캐치 구문 : catch 블록 하나로 여러 개의 예외 클래스를 동시에 처리
			ServletUtil.throwToErrorPage(e.getMessage(), request, response);
		}
	}
	
	/**
	 * 내가 작성한 신고 내역 목록 확인 메서드 : GET<br>
	 * 요청 형식 : dongnesari/query/myreport<br>
	 * 
	 * !! 마이페이지 같은곳으로 옮겨야 함 !!
	 * 
	 * @param request sessionDTO의 로그인데이터
	 * @param response List형 ReportDetailDTO 에 화면에 필요한 정보들의 리스트를 반환 
	 * @author 송태호
	 * @throw 로그인예외 로그인하지 않았을 때 로그인 필요한 서비스 alert 후 메인화면으로.
	 */
	private void handleMyReport(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		// 1. 로그인 데이터 가져오기
		HttpSession session = request.getSession();
		// 세션에서 로그인한 사용자 정보 꺼냄.
		SessionDTO loginData = (SessionDTO) session.getAttribute(어트리븉.로그인데이터.get());
		
		// 2. 해줘
		try {
			//서비스를 통해 신고 목록을 가져옴
			List<ReportDetailDTO> reportList = queryService.handleMyReportRequest(loginData);
			
			//가져온 신고내역 리스트를 request 범위에 저장 --> jsp에서 출력하기 위해
			request.setAttribute(어트리븉.내신고리스트.get(), reportList);
			request.getRequestDispatcher("/WEB-INF/views/query/myReport.jsp").forward(request, response);
		} catch(회원예외 e) {
			//예외 메시지를 포함해 이전 페이지로 리다이렉트 함.
			ServletUtil.returnToBackPageWithMsg(e.getMessage(), request, response);
		}
	}
	
	/**
	 * 내 신고내역 상세정보 요청. 메서드 : GET<br>
	 * 요청 형식 : dongnesari/query/report/detail?queryId=XX<br>
	 * 
	 * !! 마이페이지 같은곳으로 옮겨야 함 !!
	 * 
	 * @param request queryId : 질의글 고유번호 / sessionDTO의 로그인데이터
	 * @param response ReportDetailDTO에 화면에 필요한 정보 담아 반환 
	 * @author 송태호
	 * @throw 신고예외 자신이 작성한 신고가 아닐 경우
	 */
	private void handleReportDetail(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		// 1. 요청한 쿼리ID, 로그인 데이터 가져오기
		String strQueryId = request.getParameter(파라미터.질의글번호.get());
		
		//세션에서 로그인한 사용자 정보를 꺼냄
		HttpSession session = request.getSession();
		SessionDTO loginData = (SessionDTO) session.getAttribute(어트리븉.로그인데이터.get());
		
		// 2. 해줘
		try {
			//서비스에 신고 상세 정보 요청.
			ReportDetailDTO dto = queryService.setDetailPage(strQueryId, loginData);
			
			System.err.println(dto.debugString()); //디버깅용
			
			//서비스에서 받아온 dto 객체를 request에 저장
			request.setAttribute(어트리븉.신고내역상세.get(), dto);
			request.getRequestDispatcher("/WEB-INF/views/query/reportDetail.jsp").forward(request, response);
		} catch(회원예외 e) {
			ServletUtil.returnToBackPageWithMsg(e.getMessage(), request, response);
		}
	}
	
	/**
	 *  /query/* 경로로 들어오는 
	 *  POST 방식 요청을 분기처리하는 메서드.
	 */
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String action = request.getPathInfo();
		logger.info("action: {}", action);
		
		switch (action) {
		case "/report/write": //신고글 작성
			handleReport(request, response);
			break;
		case "/report/delete": //신고글 삭제
			handleDelReport(request, response);
			break;
		default:
			response.sendError(HttpServletResponse.SC_NOT_FOUND);
		}
	}
	
	/**
	 * 신고글 작성 요청. 메서드 : POST<br>
	 * 요청 형식 : dongnesari/query/report/write
	 * 
	 * @param request json 직렬화한 신고글 내용 + 로그인데이터
	 * @param response 요청 처리 후 응답할 status + code + message
	 * @author 송태호
	 * @throws 없는 신고대상 신고하거나 로그인 안했으면 에러페이지 
	 */
	private void handleReport(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// 1. 글쓰기 요청한 데이터 가져오고, 세션의 로그인 데이터도 가져옴.
		String jsonStr = ServletUtil.readRequestBody(request);
		logger.info("신고 작성 요청 시 받은 정보 : {}", jsonStr); //디버깅
		
		//json 문자열을 자바객체로 역직렬화 - 동일한 json을 두 객체로 파싱함
		QueryVO queryVO = gson.fromJson(jsonStr, QueryVO.class);
		ReportVO reportVO = gson.fromJson(jsonStr, ReportVO.class);
		
		//현재 로그인된 사용자의 세션정보를 가져옴
		HttpSession session = request.getSession();
		SessionDTO loginData = (SessionDTO) session.getAttribute(어트리븉.로그인데이터.get());
		
		// 2. 서비스에 신고 작성 요청 & 예외 처리
		response.setContentType("application/json;charset=UTF-8");
		try {
			queryService.handleReportRequest(queryVO, reportVO, loginData);
			//저장 성공 시 json 응답을 클라이언트에게 보냄
			response.getWriter().write(gson.toJson(비동기응답.성공.맵()));
		} catch (신고예외 | 댓글예외 | 게시판예외 e) {
			response.getWriter().write(gson.toJson(비동기응답.실패.맵()));
		} catch (회원예외 e) {
			response.getWriter().write(gson.toJson(비동기응답.로그인필요.맵()));
		}
	}
	
	/**
	 * 신고글 삭제 요청. 메서드 : POST<br>
	 * 요청 형식 : dongnesari/query/report/delete
	 * 
	 * @param request text/plain 삭제할 query_id + 로그인데이터
	 * @param response 요청 처리 후 응답할 status + code + message
	 * @author 송태호
	 * @throws 서비스가 던진 예외 받아서 에러페이지로 
	 */
	private void handleDelReport(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// 1. 글쓰기 요청한 데이터 가져오고, 세션의 로그인 데이터도 가져옴. -- request body에서 고유번호를 읽어옴.
		String strQueryId = ServletUtil.readRequestBody(request);
		System.err.println("삭제 요청받은거 : " + strQueryId);
		
		//사용자 정보를 세션에서 꺼냄
		HttpSession session = request.getSession();
		SessionDTO loginData = (SessionDTO) session.getAttribute(어트리븉.로그인데이터.get());
		
		// 2. 서비스에 신고 작성 요청 & 예외 처리
		response.setContentType("application/json;charset=UTF-8"); //응답 데이터 형식 json임을 명시
		try {
			queryService.handleDeleteRequest(strQueryId, loginData); //삭제 로직을 service에게 던짐.
			
			//삭제 성공 시, 클라이언트에게 json 응답을 보냄
			response.getWriter().write(gson.toJson(비동기응답.성공.맵()));
		} catch (신고예외 e) {
			e.printStackTrace();
			Map<String, Object> ajaxResponse = 비동기응답.실패.맵();
			ajaxResponse.put(비동기응답.필수요소.메시지(), e.getMessage());
			response.getWriter().write(gson.toJson(ajaxResponse));
		} catch (회원예외 e) {
			response.getWriter().write(gson.toJson(비동기응답.로그인필요.맵()));
		}
	}
}