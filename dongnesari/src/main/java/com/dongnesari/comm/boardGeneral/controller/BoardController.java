package com.dongnesari.comm.boardGeneral.controller;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.dongnesari.comm.admin.dto.NoticeWriteRequestDTO;
import com.dongnesari.comm.boardGeneral.dto.GeneralBoardDTO;
import com.dongnesari.comm.boardGeneral.dto.PostDetailDTO;
import com.dongnesari.comm.boardGeneral.dto.PostReWriteFormDTO;
import com.dongnesari.comm.boardGeneral.dto.PostReWriteRequestDTO;
import com.dongnesari.comm.boardGeneral.dto.ReportCategoryDTO;
import com.dongnesari.comm.boardGeneral.dto.request.BoardPageReqDTO;
import com.dongnesari.comm.boardGeneral.dto.response.BoardPageDTO;
import com.dongnesari.comm.boardGeneral.dto.spaghetti.ReportBoardPageDTO;
import com.dongnesari.comm.boardGeneral.service.BoardService;
import com.dongnesari.comm.boardGeneral.vo.PostVO;
import com.dongnesari.comm.common.exception.게시판예외;
import com.dongnesari.comm.common.exception.회원예외;
import com.dongnesari.comm.common.vo.CoordinateVO;
import com.dongnesari.comm.group.dto.GroupSummaryDTO;
import com.dongnesari.comm.group.dto.filter.CategoryDTO;
import com.dongnesari.comm.group.dto.filter.GroupFilterDTO;
import com.dongnesari.comm.group.service.GroupService;
import com.dongnesari.comm.member.dto.SessionDTO;
import com.dongnesari.comm.util.LDTGson;
import com.dongnesari.comm.util.PrettyLDTGson;
import com.dongnesari.comm.util.ServletUtil;
import com.dongnesari.comm.util.하드코딩방지.비동기응답;
import com.dongnesari.comm.util.하드코딩방지.어트리븉;
import com.dongnesari.comm.util.하드코딩방지.파라미터;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@MultipartConfig
@WebServlet("/board/*")
public class BoardController extends HttpServlet {
	private static final long serialVersionUID = 4L;

	private static final Logger logger = LogManager.getLogger(BoardController.class);
	private BoardService bService = BoardService.getInstance();
	private Gson gson = LDTGson.create();

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String action = request.getPathInfo();
		String query = request.getQueryString();
		logger.info("action: {}, query: {}", action, query);
		
		switch (action) {
		case "/list":
			handleList(request, response);	
			break;
		case "/write":
			handleWriteGet(request, response);
			break;
		case "/detail":
			handleDetail(request, response);
			break;
		case "/rewrite":
			handleReWriteGet(request, response);
			break;
		case "/notice":
			handleNotice(request, response);
			break;
		case "/test-event":
		    request.getRequestDispatcher("/WEB-INF/views/test/eventBoard.jsp").forward(request, response);
		    break;	
		default:
			response.sendError(HttpServletResponse.SC_NOT_FOUND);
		}
	}
	
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String action = request.getPathInfo();
		switch (action) {
		case "/write":
			handleWritePost(request, response);
			break;
		case "/writea":
			handleWritePostA(request, response);
			break;
		case "/rewrite":
			handleReWritePost(request, response);
			break;
		case "/delete":
			handleDelete(request, response);
			break;
		case "/like.do":
			handleLikeToggle(request, response);
			break;
		default:
			response.sendError(HttpServletResponse.SC_NOT_FOUND);
		}
	}
	
	/**
	 * 게시판 페이지 요청. 메서드 : GET<br>
	 * 요청 형식 : dongnesari/board/list?파라미터들...<br> 
	 * 
	 * @param request 5종의 파라미터가 존재 가능.<br>
	 * board_name=XX : 게시판 이름. 필수 파라미터<br>
	 * page=YY : 원하는 페이지.<br>
	 * category_name=AA : 카테고리 이름.<br>
	 * keywrod=BB : 검색어.<br>
	 * type=CC : 검색어가 적용될 타입.
	 * @param response attribute : XX게시판의 YY페이지에 보여줄 게시글 목록 & 게시판 view
	 * @author 송태호
	 * @throws 게시판예외 서비스에서 준비해준 에러 메시지를 에러 페이지로 던짐 
	 */
	private void handleList(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String boardName = request.getParameter(파라미터.게시판이름.get());
		String categoryName = request.getParameter(파라미터.카테고리이름.get());
		String pageStr = request.getParameter(파라미터.게시판페이지.get());
		String keyword = request.getParameter(파라미터.검색어.get());
		String type = request.getParameter(파라미터.타입.get());
		String neighbor = request.getParameter(파라미터.이웃만.get());
		
		// 시설신고는 좀 결이 다른놈이라 다른데서 처리시킴
		if(boardName.equals("시설신고")) {
			handleReportList(request, response);
			return;
		}
		
		// 2. 내 로그인 상태를 받아온다.
		HttpSession session = request.getSession();
		SessionDTO loginData = (SessionDTO) session.getAttribute(어트리븉.로그인데이터.get());
		
		BoardPageReqDTO dto = new BoardPageReqDTO(boardName, categoryName, pageStr, keyword, type, neighbor);
		
		if ("소모임".equals(boardName)) {
	        // GroupService를 사용하기 위해 인스턴스를 가져옵니다.
	        GroupService groupService = GroupService.getInstance();

	        String cat = request.getParameter("category");
	        GroupFilterDTO filter = new GroupFilterDTO(cat);

	        // 1. 기존 모임 목록 조회
	        List<GroupSummaryDTO> groups = groupService.getGroupSummaries(filter);
	        request.setAttribute("groups", groups);

	        // 2. ◀-- 추가: 카테고리 목록도 함께 조회하여 JSP로 전달
	        List<CategoryDTO> categories = groupService.getAllCategories();
	        request.setAttribute("categories", categories);

	        // ※ 'region'과 'category' 파라미터도 request에 담아주면 JSP에서 활용하기 좋습니다.
	        request.setAttribute("category", cat);

	        request.getRequestDispatcher("/WEB-INF/views/group/list.jsp").forward(request, response);
	        return;
	    }
		
		try {
			// 김주민 추가: 이미지 포함 조회
	        BoardPageDTO bpDTO = bService.getBoardPage(dto, loginData);
			request.setAttribute(어트리븉.요청한게시판의페이지.get(), bpDTO);
			request.getRequestDispatcher("/WEB-INF/views/board/boardPage.jsp").forward(request, response);
		} catch (게시판예외 e) {
			ServletUtil.throwToErrorPage(e.getMessage(), request, response);
		}
	}
	
	private void handleReportList(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String boardName = request.getParameter(파라미터.게시판이름.get());
		String categoryName = request.getParameter(파라미터.카테고리이름.get());
		String pageStr = request.getParameter(파라미터.게시판페이지.get());
		String keyword = request.getParameter(파라미터.검색어.get());
		String type = request.getParameter(파라미터.타입.get());
		
		BoardPageReqDTO dto = new BoardPageReqDTO(boardName, categoryName, pageStr, keyword, type);
		
		
		try {
			ReportBoardPageDTO bpDTO = bService.getRptBoardPage(dto);
			request.setAttribute(어트리븉.요청한게시판의페이지.get(), bpDTO);
			request.getRequestDispatcher("/WEB-INF/views/board/reportBoardPage.jsp").forward(request, response);
		} catch (게시판예외 e) {
			ServletUtil.throwToErrorPage(e.getMessage(), request, response);
		}
	}
	
	/**
	 * 게시글 작성 "폼" 요청. 메서드 : GET<br>
	 * 요청 형식 : dongnesari/board/write?board_name=XX
	 * 
	 * @param request XX : 글쓰기 요청한 게시판 제목 / session : 로그인 데이터
	 * @param response 게시판 이름, 하위 카테고리 정보들이 들어있는 dto & XX 게시판의 글쓰기 화면 view
	 * @author 김주민, 송태호
	 * @throws 에러페이지 없는 게시판 이름를 요청하면 에러 페이지로 던져버림
	 */
	private void handleWriteGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		// 1. ?board_name 에 적은 게시판 이름을 받아온다.
		String boardName = request.getParameter(파라미터.게시판이름.get());
		logger.info(boardName + " 게시판에 글쓰기 폼 요청중.");
		
		// 2. 내 로그인 상태를 받아온다.
		HttpSession session = request.getSession();
		SessionDTO loginData = (SessionDTO) session.getAttribute(어트리븉.로그인데이터.get());
		
		// 3. 받아온 게시판 이름, 로그인 상태를 그대로 전달해서, 글쓰기 권한이 있는지 확인.
		// 게시판 이름이 없거나 로그인하지 않으면 나오는 오류를 잡아서 예외 종류와 일치하는 처리.
		try {
			GeneralBoardDTO boardDTO = bService.setWriteForm(boardName, loginData);
			request.setAttribute(어트리븉.게시판정보.get(), boardDTO);
			
			if("시설신고".equals(boardName)) { // 리팩토링 필요 : 하드코딩
				List<ReportCategoryDTO> list = bService.getAllCategories();
				request.setAttribute(어트리븉.신고카테고리목록.get(), list);
				request.getRequestDispatcher("/WEB-INF/views/post/postWriteA.jsp").forward(request, response);
			} else {
				request.getRequestDispatcher("/WEB-INF/views/post/postWrite.jsp").forward(request, response);
			}
		} catch(게시판예외 e) { // 없는 게시판 이름을 요청했으면
			ServletUtil.throwToErrorPage(e.getMessage(), request, response);
		} catch(회원예외 e) { // 로그인 안했으면 
			ServletUtil.returnToBackPageWithMsg(e.getMessage(), request, response);
		}
	}

	/**
	 * 게시글 상세 페이지 요청. 메서드 : GET<br>
	 * 요청 형식 : dongnesari/board/detail?post_id=XX<br>
	 * 
	 * @param request XX : 보려는 게시글의 고유번호
	 * @param response 게시글 상세정보 & 게시글 소속에 맞는 게시판의 상세보기 화면
	 * @author 김주민, 송태호
	 * @throws errorPage 게시글 번호 요청이 잘못되었거나, 없는 게시글을 요청하면 에러 페이지로 던져버림
	 */
	private void handleDetail(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// 1. 요청한 게시글 번호와 로그인 여부 확인
		String strPostId = request.getParameter(파라미터.게시글번호.get());
		HttpSession session = request.getSession();
		SessionDTO loginData = (SessionDTO) session.getAttribute(어트리븉.로그인데이터.get());
		
		
		
		// 2. post_id로 게시글 상세정보 요청
		try {
			PostDetailDTO dto = bService.setDetailPage(strPostId, loginData);
			
			if(dto.getReportPost() == null) {
				System.err.println("이건 신고글 아닌거같은데?");
			} else { 
				System.err.println("이건 신고글일거야!");
			}
			
			request.setAttribute(어트리븉.게시글상세.get(), dto);
			request.getRequestDispatcher("/WEB-INF/views/post/postDetail.jsp").forward(request, response);
		} catch(게시판예외 e) {
			ServletUtil.throwToErrorPage(e.getMessage(), request, response);
		}
	}
	
	// 회원 입장에서 공지사항 보기
	private void handleNotice(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// 1. 요청한 공지사항 글 번호 확인
		String strNoticeId = request.getParameter("notice_id");
		
		// 2. notice_id로 게시글 상세정보 요청
		try {
			NoticeWriteRequestDTO dto = bService.setNoticePage(strNoticeId);
			
			request.setAttribute("notice", dto);
			request.getRequestDispatcher("/WEB-INF/views/post/noticeDetailForMem.jsp").forward(request, response);
		} catch(게시판예외 e) {
			ServletUtil.throwToErrorPage(e.getMessage(), request, response);
		}
	}
	
	/**
	 * 게시글 수정 폼 요청. 메서드 : GET<br>
	 * 요청 형식 : dongnesari/board/rewrite?post_id=XX<br>
	 * 
	 * @param request post_id : 수정하려는 게시글의 고유번호 / session의 로그인 데이터
	 * @param response 수정할 게시글 정보 + 수정 화면
	 * @author 김주민, 송태호
	 * @throws 게시글 번호 요청이 잘못되었거나, 없는 게시글을 요청하면 에러 페이지로 던져버림
	 */
	private void handleReWriteGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// 1. 수정하고 싶은 게시글 번호, 요청자의 로그인 데이터를 준비.
		String strPostId = request.getParameter(파라미터.게시글번호.get());
		HttpSession session = request.getSession();
		SessionDTO sessionDTO = (SessionDTO) session.getAttribute(어트리븉.로그인데이터.get());
		
		try {
			PostReWriteFormDTO prwfDTO = bService.setReWriteForm(strPostId, sessionDTO);
			
			Gson newGson = PrettyLDTGson.create();
			System.out.println(newGson.toJson(prwfDTO).toString());
			
			request.setAttribute(어트리븉.게시글수정폼데이터.get(), prwfDTO);
			request.getRequestDispatcher("/WEB-INF/views/post/postReWrite.jsp").forward(request, response);
		} catch (게시판예외 e) { 
			// 게시글 번호가 이상하거나
			// 삭제/숨김상태인 게시글을 수정하려고 하거나
			// 본인 소유가 아닌 게시글을 수정하려고 한 경우
			ServletUtil.throwToErrorPage(e.getMessage(), request, response);
		}
	}
	
	/**
	 * 게시글 작성 요청. 메서드 : POST<br>
	 * 요청 형식 : dongnesari/board/write
	 * 
	 * @param request json 직렬화한 게시글 내용 + 로그인데이터
	 * @param response 요청 처리 후 응답할 status + code + message
	 * @author 김주민, 송태호
	 * @throws 게시글 번호 요청이 잘못되었거나, 없는 게시글을 요청하면 에러 페이지로 던져버림
	 */
	private void handleWritePost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// 1. 글쓰기 요청한 데이터 가져오고, 세션의 로그인 데이터도 가져옴.
		String jsonStr = ServletUtil.readRequestBody(request);
		logger.info("글 작성 요청 시 받은 정보 : {}", jsonStr);
		PostVO vo = gson.fromJson(jsonStr, PostVO.class);
		CoordinateVO cdVO = gson.fromJson(jsonStr, CoordinateVO.class);
		
		HttpSession session = request.getSession();
		SessionDTO loginData = (SessionDTO) session.getAttribute(어트리븉.로그인데이터.get());
		
		
		// 2. 서비스에 글쓰기 요청 & 예외 처리
		try {
			bService.handleWriteRequest(vo, cdVO, loginData);
			response.getWriter().write(gson.toJson(비동기응답.성공.맵()));
		} catch (게시판예외 e) {
			response.getWriter().write(gson.toJson(비동기응답.실패.맵()));
		} catch (회원예외 e) {
			response.getWriter().write(gson.toJson(비동기응답.로그인필요.맵()));
		}
	}
	
	private void handleWritePostA(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// 1. 글쓰기 요청한 데이터 가져오고, 세션의 로그인 데이터도 가져옴.
		String jsonStr = ServletUtil.readRequestBody(request);
		logger.info("글 작성 요청 시 받은 정보 : {}", jsonStr);
		PostVO vo = gson.fromJson(jsonStr, PostVO.class);
		CoordinateVO cdVO = gson.fromJson(jsonStr, CoordinateVO.class);
		
		Map<String, String> paramMap = gson.fromJson(jsonStr, new TypeToken<Map<String, String>>(){}.getType());

		// subcategoryId가 존재하면 그걸 사용, 아니면 rptCategoryId 사용
		String rptCategoryId = null;

		if (paramMap.containsKey("subcategoryId") && paramMap.get("subcategoryId") != null && !paramMap.get("subcategoryId").toString().isBlank()) {
		    rptCategoryId = paramMap.get("subcategoryId").toString();
		} else if (paramMap.containsKey("rptCategoryId") && paramMap.get("rptCategoryId") != null) {
		    rptCategoryId = paramMap.get("rptCategoryId").toString();
		}
		
		HttpSession session = request.getSession();
		SessionDTO loginData = (SessionDTO) session.getAttribute(어트리븉.로그인데이터.get());
		
		
		// 2. 서비스에 글쓰기 요청 & 예외 처리
		try {
			bService.handleWriteARequest(vo, cdVO, rptCategoryId, loginData);
			response.getWriter().write(gson.toJson(비동기응답.성공.맵()));
		} catch (게시판예외 e) {
			response.getWriter().write(gson.toJson(비동기응답.실패.맵()));
		} catch (회원예외 e) {
			response.getWriter().write(gson.toJson(비동기응답.로그인필요.맵()));
		}
	}
	
	/**
	 * 게시글 수정 요청. 메서드 : POST<br>
	 * 요청 형식 : dongnesari/board/rewrite
	 * 
	 * @param request json 직렬화한 게시글 내용 + 로그인데이터
	 * @param response 요청 처리 후 응답할 status + code + message
	 * @author 김주민, 송태호
	 * @throws 게시글 번호 요청이 잘못되었거나, 없는 게시글을 요청하면 에러 페이지로 던져버림
	 */
	private void handleReWritePost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		String jsonStr = ServletUtil.readRequestBody(request);		
		PostReWriteRequestDTO dto = gson.fromJson(jsonStr, PostReWriteRequestDTO.class);
		CoordinateVO coordDTO = gson.fromJson(jsonStr, CoordinateVO.class);
		
		HttpSession session = request.getSession();
		SessionDTO loginData = (SessionDTO) session.getAttribute(어트리븉.로그인데이터.get());
		
		// 서비스에 수정할수있는지 여부 판단해서 수정 맡기고, 결과만 받아오기.
		try {
			bService.handleReWriteRequest(dto, coordDTO, loginData);
			response.getWriter().write(gson.toJson(비동기응답.성공.맵()));
		} catch(게시판예외 e) {
			Map<String, Object> map = 비동기응답.글수정실패.맵();
			map.put(비동기응답.필수요소.메시지(), e.getMessage());
			response.getWriter().write(gson.toJson(map));
		}
	}

	/**
	 * 게시글 삭제 요청. 메서드 : POST<br> 
	 * 요청 형식 : dongnesari/board/delete
	 *  
	 * @param request text/plain으로 전송한 String형 targetPostId / session의 로그인 데이터
	 * @param response 삭제 요청 후 상태에 따른 응답
	 * @author 김주민, 송태호
	 */
	private void handleDelete(HttpServletRequest request, HttpServletResponse response) throws IOException {
		// 1. 삭제 요청한 게시글 번호, 세션의 로그인데이터 준비
		String targetPostId = ServletUtil.readRequestBody(request);
		logger.info("삭제요청한 게시글 : " + targetPostId);
		SessionDTO loginData = (SessionDTO) request.getSession().getAttribute(어트리븉.로그인데이터.get());
		
		// 2. 서비스에 삭제 요청
		response.setContentType("application/json;charset=UTF-8");
		try {
			bService.handleDeleteRequest(targetPostId, loginData);
			response.getWriter().write(gson.toJson(비동기응답.성공.맵()));
		} catch(게시판예외 e) {
			logger.fatal(e.getMessage());
			Map<String, Object> map = 비동기응답.실패.맵();
			map.put(비동기응답.필수요소.메시지(), e.getMessage());
			response.getWriter().write(gson.toJson(map));
		}
	}

	/**
	 * 좋아요 토글 요청. 메서드 : POST<br> 
	 * 요청 형식 : dongnesari/board/like.do
	 *  
	 * @param request text/plain으로 전송한 String형 targetPostId / session의 로그인 데이터
	 * @param response 토글 처리 후 상태에 따른 응답
	 * @author 송태호
	 */
	private void handleLikeToggle(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// 1. 클라이언트가 보낸 메시지 (좋아요 눌러달라는 게시글 번호) 확인
		String strPostId = ServletUtil.readRequestBody(request);
		System.err.println(strPostId);
		
		// 2. 로그인 데이터 가져오기
		HttpSession session = request.getSession();
		SessionDTO loginData = (SessionDTO) session.getAttribute(어트리븉.로그인데이터.get());
		
		// 3. 게시글 번호, 로그인 여부 전달하면서 좋아요 토글해달라고 요청
		response.setContentType("application/json;charset=UTF-8");
		try {
			boolean nowlike = "now-like".equals(bService.toggleLike(strPostId, loginData));
			response.getWriter().write(gson.toJson( nowlike ? 비동기응답.좋아요눌렀음.맵() : 비동기응답.좋아요취소했음.맵() ));
		} catch(회원예외 e) {
			// 로그인 안해서 빠꾸먹인거라고 상태&코드&메시지로 설명하고 빠꾸
			response.getWriter().write(gson.toJson(비동기응답.로그인필요.맵()));
			return; // 더 진행 안되게 끊기
		}
	}
}