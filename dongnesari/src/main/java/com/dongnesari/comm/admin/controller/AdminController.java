package com.dongnesari.comm.admin.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.dongnesari.comm.admin.dao.AdminDaoImpl;
import com.dongnesari.comm.admin.dao.IAdminDao;
import com.dongnesari.comm.admin.dto.AdminReportDetailDTO;
import com.dongnesari.comm.admin.dto.MemberSearchDTO;
import com.dongnesari.comm.admin.dto.NoticeDetailDTO;
import com.dongnesari.comm.admin.dto.NoticeListDTO;
import com.dongnesari.comm.admin.dto.NoticeWriteRequestDTO;
import com.dongnesari.comm.admin.dto.PictureAdminDTO;
import com.dongnesari.comm.admin.dto.PostManageDTO;
import com.dongnesari.comm.admin.dto.PostSummaryDTO;
import com.dongnesari.comm.admin.service.AdminServiceImpl;
import com.dongnesari.comm.admin.service.IAdminService;
import com.dongnesari.comm.admin.vo.AdminMemberVO;
import com.dongnesari.comm.admin.vo.AdminVO;
import com.dongnesari.comm.admin.vo.CategoryVO;
import com.dongnesari.comm.admin.vo.NoticeVO;
import com.dongnesari.comm.admin.vo.PaginationVO;
import com.dongnesari.comm.boardGeneral.dao.PostDAO;
import com.dongnesari.comm.boardGeneral.dao.ReplyDAO;
import com.dongnesari.comm.boardGeneral.dto.PostDetailDTO;
import com.dongnesari.comm.boardGeneral.dto.ReplyDetailDTO;
import com.dongnesari.comm.boardGeneral.dto.ReportCategoryDTO;
import com.dongnesari.comm.boardGeneral.service.BoardService;
import com.dongnesari.comm.boardGeneral.service.ReplyService;
import com.dongnesari.comm.boardGeneral.vo.GenCategoryVO;
import com.dongnesari.comm.boardGeneral.vo.PostVO;
import com.dongnesari.comm.boardGeneral.vo.ReplyVO;
import com.dongnesari.comm.common.exception.관리자예외;
import com.dongnesari.comm.common.exception.댓글예외;
import com.dongnesari.comm.member.dto.SessionDTO;
import com.dongnesari.comm.util.LDTGson;
import com.dongnesari.comm.util.PrettyLDTGson;
import com.dongnesari.comm.util.ServletUtil;
import com.dongnesari.comm.util.하드코딩방지.DB코드;
import com.dongnesari.comm.util.하드코딩방지.비동기응답;
import com.dongnesari.comm.util.하드코딩방지.어트리븉;
import com.google.gson.Gson;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class AdminController extends HttpServlet {
	private static final long serialVersionUID = 4L;

	
	// 로깅용 로거
	private static final Logger logger = LogManager.getLogger(AdminController.class);

	private IAdminService service = AdminServiceImpl.getService();
//	private QueryService queryService = QueryService.getInstance();
	private BoardService boardService = BoardService.getInstance();
	
	private Gson gson = LDTGson.create();

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String action = request.getPathInfo();
		String query = request.getQueryString();
		logger.info("action: {}, query: {}", action, query);

		switch (action) {
		case "/login":
			handleAdminLoginPage(request, response);
			break;
		case "/main":
			handleMain(request, response);
			break;
		case "/home":
			handleHome(request, response);
			break;
		case "/adminlist":
			handleAdminList(request, response);
			break;
		case "/admindetail":
			handleAdminDetail(request, response);
			break;
		case "/adminupdate":
			handleAdminUpdate(request, response);
			break;
		case "/memberlist":
			handleMemberList(request, response);
			break;
		case "/memberdetail":
			handleMemberDetail(request, response);
			break;
		case "/postlist":
			handlePostList(request, response);
			break;
		case "/postdetail":
			handlePostDetail(request, response);
			break;
		case "/facilityreportlist":
			handleFacilityReportList(request, response);
			break;
		case "/reportlist":
			handleReportList(request, response);
			break;
		case "/noticelist":
			handleNoticeList(request, response);
			break;
		case "/noticewrite":
			handleNoticeWrite(request, response);
			break;
		case "/noticedetail":
			handleNoticeDetail(request, response);
			break;
		case "/noticeupdate":
            handleNoticeUpdatePage(request, response);
            break;
		case "/reportdetail" :
    		handleReportDetail(request, response);
    		break;
		default:
			response.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED);
		}
	}


	/**
	 * 관리자 로그인 페이지 요청. 메서드 : GET<br>
	 * @param request
	 * @param response
	 * @throws ServletException
	 * @throws IOException
	 */
	private void handleAdminLoginPage(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.getRequestDispatcher("/WEB-INF/views/admin/adminLogin.jsp").forward(request, response);

	}
	

	private void handleMain(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {

	    

	    // 기본값은 홈
	    String view = request.getParameter("view");
	    String page = "/WEB-INF/views/admin/adminHome.jsp"; // 기본값

	    
	    if (view == null || "home".equals(view)) {
	    	
	    	// 핸들러안에 했는데 안먹어서 직접넣음 들어갈게 많아서 좀 길어질듯.......
	    	
	        
	        int todayNewMembers = service.getTodayNewMembers();
	        int totalMembers = service.getTotalMembers();
	        int todayNewPosts = service.getTodayNewPosts();
	        int totalPosts = service.getTotalPosts();
	        List<PostSummaryDTO> topPosts = service.getTodayTopPosts();
	        List<NoticeListDTO> adminNotices = service.getAdminNotices();
	        List<PostVO> unreadList = service.getUnreadReportedPosts();
	        List<Map<String, Object>> categoryStats = service.getCategoryStats();
	        List<Map<String, Object>> monthStats = service.getMonthlyJoinStats();
	        List<Map<String, Object>> dongStats = service.getMemberDongStats();
	        


	        request.setAttribute("todayNewMembers", todayNewMembers);
	        request.setAttribute("totalMembers", totalMembers);
	        request.setAttribute("todayNewPosts", todayNewPosts);
	        request.setAttribute("totalPosts", totalPosts);
	        request.setAttribute("topPosts", topPosts);
	        request.setAttribute("adminNotices", adminNotices);
	        request.setAttribute("unreadList", unreadList);
	        request.setAttribute("categoryStats", categoryStats);
	        request.setAttribute("monthStats", monthStats);
	        request.setAttribute("dongStats", dongStats);
	        
	        
	        

	        page = "/WEB-INF/views/admin/adminHome.jsp";
	    } else if ("adminlist".equals(view)) {
	        page = "/WEB-INF/views/admin/adminList.jsp";
	    } else if ("adminupdate".equals(view)) {
	    	page = "/WEB-INF/views/admin/adminUpdateForm.jsp";
	    } else if ("admindetail".equals(view)) {
	        String admId = request.getParameter("admId");
	        AdminVO vo = service.getAdminByLoginId(admId);
	        request.setAttribute("admin", vo); // JSP에서 사용할 관리자 정보
	        page = "/WEB-INF/views/admin/adminDetail.jsp";
	     }else if ("memberlist".equals(view)) {
	        page = "/WEB-INF/views/admin/memberlist.jsp";
	    } else if ("postlist".equals(view)) {
	        page = "/WEB-INF/views/admin/adminPostList.jsp";
	    } else if ("facilityreportlist".equals(view)) {
	        page = "/WEB-INF/views/admin/facilityReportList.jsp";
	        List<GenCategoryVO> list = boardService.getValidateCategories("시설신고");
	        request.setAttribute(어트리븉.하위카테고리들.get(), list);
			// 검색창의 카테고리에 띄워주려는 거임.
	        List<ReportCategoryDTO> list2 = boardService.getAllCategories();
			request.setAttribute(어트리븉.신고카테고리목록.get(), list2);
	    } else if ("noticelist".equals(view)) {
	        page = "/WEB-INF/views/admin/adminNoticeList.jsp";
	    }  else if ("reportlist".equals(view)) {
	        page = "/WEB-INF/views/admin/adminReportList.jsp";
	    } 
	    

	    request.setAttribute("pageToInclude", page);
	    request.getRequestDispatcher("/WEB-INF/views/admin/adminMain.jsp").forward(request, response);
	}

	
	
	private void handleHome(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {
		
		// 이 안에 했는데 안먹어서 직접넣음

	    // JSP 페이지로 포워딩
	    request.getRequestDispatcher("/WEB-INF/views/admin/adminMain.jsp").forward(request, response);
	}
	
	// https://chatgpt.com/s/t_68640792718c8191b5d80b97c7706548
	// controller + 셋어트리뷰트 + jsp 방식과 기존의 javascript 올인 방식 비교
	// 요약 : 기존 방식이 더 어렵지만 효과적일 수 있다.
	private void handleAdminList(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.getRequestDispatcher("/WEB-INF/views/admin/adminList.jsp").forward(request, response);
	}
	
	
	private void handleAdminDetail(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		request.getRequestDispatcher("/WEB-INF/views/admin/adminDetail.jsp").forward(request, response);
	}

	// 관리자 수정
	private void handleAdminUpdate(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {

	    String loginId = request.getParameter("loginId");
	    logger.info("가져온 관리자 로그인 ID : " + loginId);

	    AdminVO vo = service.getAdminByLoginId(loginId);

	    if (vo == null) {
	        logger.warn("조회된 관리자 정보가 없습니다. (vo == null)");
	        // 로그인 ID가 잘못된 경우 상세페이지로 리다이렉트하면서 실패 전달
	        response.sendRedirect(request.getContextPath() + "/admin/admindetail?result=fail");
	        return;
	    }

	    logger.info("조회된 관리자 : " + vo.debugString());

	    request.setAttribute("admin", vo);
	    request.getRequestDispatcher("/WEB-INF/views/admin/adminUpdateForm.jsp").forward(request, response);
	}


	// 회원 조회
	private void handleMemberList(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		request.getRequestDispatcher("/WEB-INF/views/admin/memberlist.jsp").forward(request, response);
	}

	// 회원 상세정보
	private void handleMemberDetail(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		
		// 리팩 : 이렇게 겟파라미터한 스트링을 예외처리없이 바로 쓰면
		// 파라미터가 null이거나, 빈 값이거나 할 때 예외코드가 브라우저에 뜨게됨
		String loginId = request.getParameter("loginId");
		logger.info("넘어온 loginId: " + loginId);
		AdminMemberVO vo = service.getMemberDetail(loginId);

		// 내부에서 포함할 JSP 설정
	    String includePage = "/WEB-INF/views/admin/memberDetail.jsp";

	    // request 속성 설정
	    request.setAttribute("member", vo);
	    request.setAttribute("pageToInclude", includePage);

	    // 메인 페이지에 포함시켜서 forward
	    request.getRequestDispatcher("/WEB-INF/views/admin/adminMain.jsp").forward(request, response);
	}


	// 관리자 게시글 목록 화면 포워딩
	private void handlePostList(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		// postList.jsp 뷰 페이지로 이동
		request.getRequestDispatcher("/WEB-INF/views/admin/adminPostList.jsp").forward(request, response);
	}



	// 시설물 신고글 목록 화면 포워딩
	private void handleFacilityReportList(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		List<GenCategoryVO> list = boardService.getValidateCategories("시설신고");
		
		// 검색창의 카테고리에 띄워주려는 거임.
		request.setAttribute(어트리븉.하위카테고리들.get(), list);
		// postList.jsp 뷰 페이지로 이동
		request.getRequestDispatcher("/WEB-INF/views/admin/facilityReportList.jsp").forward(request, response);
	}
	

	// 신고 목록 확인하는 페이지
	private void handleReportList(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.getRequestDispatcher("/WEB-INF/views/admin/adminReportList.jsp").forward(request, response);
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String action = request.getPathInfo();
		switch (action) {
		case "/login.do":
			handleAdminLoginDo(request, response);
			break;
		case "/logout.do":
			handleAdminLogoutDo(request, response);
			break;
		case "/memberlist.do":
			handleMemberListDo(request, response);
			break;
		case "/adminlist.do":
			handleAdminListDo(request, response);
			break;
		case "/admininsert.do":
			handleAdminInsertDo(request, response);
			break;
		case "/adminupdate.do":
			handleAdminUpdateDo(request, response);
			break;
		case "/admindelete.do":
			handleAdminDeleteDo(request, response);
			break;
		case "/admincheckdupl.do":
			handleAdminCheckDuplDo(request, response);
			break;
		case "/postlist.do":
			handlePostListDo(request, response);
			break;
		case "/reportpostlist.do":
			handleReportPostListDo(request, response);
			break;
//		case "/postlist-mini.do":
//			handlePostListMini(request, response);
//			break;
		case "/adminpostdelete.do":
			handleAdminPostDelete(request, response);
			break;
		case "/replyinsert.do":
			handleReplyInsertDo(request, response);
			break;
		case "/noticelist.do":
			handleNoticeListDo(request, response);
			break;
		case "/noticewrite.do":
			handleNoticeWriteDo(request, response);
			break;
		case "/noticestatus.do":
            handleNoticeStatusUpdateDo(request, response);
            break;
        case "/noticeupdate.do":
            handleNoticeUpdateDo(request, response);
            break;
        case "/noticedelete.do":
            handleNoticeDeleteDo(request, response);
            break;
        case "/switchprogress.do" :
			handleProgressSwitchDo(request, response);
			break;

		default:
			response.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED);
		}
	}
	
	// 리팩 : 비동기 방식이 더 어울릴 듯? 다만 포스트-동기 방식도 나쁘지않음.
	private void handleAdminLoginDo(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");

		// 1. 파라미터 꺼내기
		String loginId = request.getParameter("admLoginid");
		String pw = request.getParameter("admPw");

		logger.info("로그인 시도: ID={}, PW={}", loginId, pw);

		// 2. 서비스 호출 → 아이디로 관리자 조회
		IAdminService service = AdminServiceImpl.getService();
		AdminVO vo = service.getAdminByLoginId(loginId);

		// 3. 검증
		if (vo != null && vo.getAdmPw().equals(pw)) {
			// 로그인 성공 → 세션 저장
			request.getSession().setAttribute("loginAdmin", vo);
			logger.info("로그인 성공: {}", vo.getAdmLoginid());

			// 로그인 성공 정보 보내기 애니메이션 추가
			request.setAttribute("loginSuccess", true);
			// 다시 login.jsp로 forward → 애니메이션 후 페이지 이동시키려고!
			request.getRequestDispatcher("/WEB-INF/views/admin/adminLogin.jsp").forward(request, response);
			return;

			/* response.sendRedirect(request.getContextPath() + "/admin/main"); 기존 쓰는것 */
		} else {
			// 로그인 실패 → 다시 로그인 페이지로
			logger.info("로그인 실패");
			// 
			response.sendRedirect(request.getContextPath() + "/admin/login?error=fail");
		}
	}

	// 로그아웃 처리
	private void handleAdminLogoutDo(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// 세션 무효화 (관리자 정보 삭제)
		request.getSession().invalidate();

		// 로그인 페이지로 리다이렉트
		response.sendRedirect(request.getContextPath() + "/admin/login");
	}

	
	// 회원조회 + 검색
	private void handleMemberListDo(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {
	    request.setCharacterEncoding("UTF-8");
	    response.setContentType("application/json;charset=UTF-8");

	    String jsonStr = ServletUtil.readRequestBody(request);
	    Gson gson = LDTGson.create();

	    MemberSearchDTO vo = gson.fromJson(jsonStr, MemberSearchDTO.class);

	    int page = vo.getPage() > 0 ? vo.getPage() : 1;
	    int pageSize = vo.getPageSize() > 0 ? vo.getPageSize() : 10;

	    // 1. 총 개수 먼저!
	    IAdminService service = AdminServiceImpl.getService();
	    int totalCount = service.getMemberTotalCount(vo);

	    // 2. Pagination 객체 생성
	    PaginationVO pagination = new PaginationVO(page, totalCount, pageSize, 5);

	    // 3. row info 세팅
	    vo.setStartRow(pagination.getStartRow());
	    vo.setEndRow(pagination.getEndRow());

	    // 4. 서비스 호출 (목록)
	    List<AdminMemberVO> list = service.getPagedMemberList(vo);

	    // 5. 응답 포장
	    Map<String, Object> resultMap = new HashMap<>();
	    resultMap.put("list", list);
	    resultMap.put("totalCount", totalCount);
	    resultMap.put("pagination", pagination); // 꼭 필요!

	    PrintWriter out = response.getWriter();
	    out.print(gson.toJson(resultMap));
	    out.flush();
	}


	
	// 관리자 조회
	private void handleAdminListDo(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		List<AdminVO> adminList = service.getAllAdmins();

		logger.info("adminList: " + adminList);
		
		// null 제거 (🚨 이거 꼭 필요!)
		// 왜 필요하죠?
//		adminList.removeIf(admin -> admin == null);

		// JSON으로 바로 응답
		// 리팩 : 오류처리안함
		response.setContentType("application/json;charset=utf-8");
		PrintWriter out = response.getWriter();
		Gson gson = LDTGson.create();
		String result = gson.toJson(adminList);

		logger.info("gson: " + gson);
		out.print(result);
		out.flush();
	}

	// 관리자 추가
	private void handleAdminInsertDo(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String loginId = request.getParameter("admLoginid");
		String pw = request.getParameter("admPw");
		String name = request.getParameter("admName");
		String rsdntNum = request.getParameter("rsdntNum");

		AdminVO vo = new AdminVO(loginId, pw, name, rsdntNum);

		int cnt = service.insertAdmin(vo);

		response.setContentType("text/plain;charset=UTF-8");
		response.getWriter().write(cnt > 0 ? "success" : "fail");
	}

	// 관리자 수정
	private void handleAdminUpdateDo(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// form에서 전달된 값 받기
		String admId = request.getParameter("admId");
		String loginId = request.getParameter("admLoginId");
		String pw = request.getParameter("admPw");
		String name = request.getParameter("admName");
		String rsdntNum = request.getParameter("rsdntNum");

		logger.info("POST 요청 받음 → admId: " + admId);

		// VO에 담기
		AdminVO vo = new AdminVO(loginId, pw, name, rsdntNum);
		vo.setAdmLoginid(loginId);
		vo.setAdmPw(pw);

		// DB update
		int res = service.updateAdmin(vo);
		logger.info("업데이트 결과: " + res);

		// 응답처리
		if (res > 0) {
			// 수정 성공 시 상세 페이지로 이동
			response.sendRedirect(request.getContextPath() + "/admin/admindetail?admId=" + loginId + "&result=success");
		} else {
			// 실패 시 다시 수정폼으로 이동
			response.sendRedirect(request.getContextPath() + "/admin/adminupdate?loginId=" + loginId + "&result=fail");
		}
	}

	// 관리자 삭제
	private void handleAdminDeleteDo(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String admId = request.getParameter("admId");
		int cnt = service.deleteAdmin(admId);
		
		// 동기 / 비동기 요청을 아무거나 받을수있는건지?
		// 요청이 AJAX인지 확인
		String isAjax = request.getHeader("X-Requested-With");

		if ("XMLHttpRequest".equals(isAjax)) {
			// ✅ AJAX 요청일 경우: 텍스트 응답
			response.setContentType("text/plain; charset=UTF-8");
			response.getWriter().write(cnt > 0 ? "success" : "fail");
		} else {
			// ✅ 일반 form 요청일 경우: 페이지 이동 (redirect)
			if (cnt > 0) {
				response.sendRedirect(request.getContextPath() + "/admin/adminlist?result=deleteSuccess");
			} else {
				response.sendRedirect(
						request.getContextPath() + "/admin/admindetail?admId=" + admId + "&result=deleteFail");
			}
		}
	}

	// 관리자 아이디 중복체크
	private void handleAdminCheckDuplDo(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String loginId = request.getParameter("admLoginid");
		boolean isDuplicated = service.checkLoginId(loginId) != null;

		response.setContentType("application/json;charset=utf-8");
		response.getWriter().print("{\"duplicated\": " + isDuplicated + "}");
	}

	// 게시글 목록 JSON 응답
	private void handlePostListDo(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		response.setContentType("application/json;charset=UTF-8");
	    request.setCharacterEncoding("UTF-8");

	    // 1. 파라미터 꺼내기
	    String searchField = request.getParameter("searchField"); // title, nickname
	    String keyword = request.getParameter("keyword");
	    String categoryId = request.getParameter("categoryId");
	    String postStat = request.getParameter("postStat");
	    String startDate = request.getParameter("startDate");
	    String endDate = request.getParameter("endDate");
	    String type = request.getParameter("type");

	    int page = 1; // 기본 1페이지
	    int pageSize = 10; // 기본 페이지 크기

	    try {
	        String pageParam = request.getParameter("page");
	        String sizeParam = request.getParameter("pageSize");

	        if (pageParam != null) page = Integer.parseInt(pageParam);
	        if (sizeParam != null) pageSize = Integer.parseInt(sizeParam);
	    } catch (NumberFormatException e) {
	        logger.warn("페이지 파라미터 파싱 실패, 기본값 사용");
	    }

	    int startRow = (page - 1) * pageSize + 1;
	    int endRow = page * pageSize;

	    // 2. Map에 담기
	    Map<String, Object> paramMap = new HashMap<>();
	    paramMap.put("searchField", searchField);
	    paramMap.put("keyword", keyword);
	    paramMap.put("categoryId", categoryId);
	    paramMap.put("postStat", postStat);
	    paramMap.put("startDate", startDate);
	    paramMap.put("endDate", endDate);
	    paramMap.put("startRow", startRow);
	    paramMap.put("endRow", endRow);
	    paramMap.put("type", type);
	    
	    Gson gson = LDTGson.create();
	    System.err.println("요청할거 게시글 조건 : " + gson.toJson(paramMap));

	    // 3. 서비스 호출
	    List<PostManageDTO> list = service.getPagedPostList(paramMap);
	    int totalCount = service.getTotalPostCount(paramMap); // 전체 글 수 (for 페이지네이션)

	    // 디버그 출력
	    logger.info("총 게시글 수: " + totalCount);
	    logger.info("조회된 게시글 수: " + list.size());
	    logger.info("첫 번째 게시글 제목: " + (list.isEmpty() ? "없음" : list.get(0).getPostTitle()));

	    // 4. JSON 응답 작성
	    Map<String, Object> result = new HashMap<>();
	    result.put("postList", list);
	    result.put("totalCount", totalCount);

	    String json = gson.toJson(result);

	    PrintWriter out = response.getWriter();
	    out.print(json);
	    out.flush();
	}
	
	// 게시글 목록 JSON 응답
	private void handleReportPostListDo(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		response.setContentType("application/json;charset=UTF-8");
		request.setCharacterEncoding("UTF-8");
		
		// 1. 파라미터 꺼내기
		String searchType = request.getParameter("searchType"); // title, nickname
		String keyword = request.getParameter("keyword");
		String rptCategoryId = request.getParameter("rptCategoryId");
		String rptSubCategoryId = request.getParameter("rptSubCategoryId");
		String postStat = request.getParameter("postStat");
		String startDate = request.getParameter("startDate");
		String endDate = request.getParameter("endDate");
		
		int page = 1; // 기본 1페이지
		int pageSize = 10; // 기본 페이지 크기
		
		try {
			String pageParam = request.getParameter("page");
			String sizeParam = request.getParameter("pageSize");
			
			if (pageParam != null) page = Integer.parseInt(pageParam);
			if (sizeParam != null) pageSize = Integer.parseInt(sizeParam);
		} catch (NumberFormatException e) {
			logger.warn("페이지 파라미터 파싱 실패, 기본값 사용");
		}
		
		int offset = (page - 1) * pageSize;
		
		
		logger.info("검색조건 : {}, 키워드 : {}, 상위카테고리 : {}, 하위카테고리 : {}", searchType, keyword, rptCategoryId, rptSubCategoryId);
		logger.info("글상태 : {}, 시작일 : {}, 종료일 : {}", postStat, startDate, endDate);
		logger.info("페이지 : {}, 페이지당글수 : {}, 오프셋 : {}", page, pageSize, offset);
		
		// 2. Map에 담기
		Map<String, Object> paramMap = new HashMap<>();
		paramMap.put("searchType", searchType);
		paramMap.put("keyword", (keyword != null && !keyword.isBlank()) ? keyword : null);
		paramMap.put("rptCategoryId", (rptCategoryId != null && !rptCategoryId.isBlank()) ? rptCategoryId : null);
		paramMap.put("rptSubCategoryId", (rptSubCategoryId != null && !rptSubCategoryId.isBlank()) ? rptSubCategoryId : null);
		paramMap.put("postStat", (postStat != null && !postStat.isBlank()) ? postStat : null);
		paramMap.put("startDate", (startDate != null && !startDate.isBlank()) ? startDate : null);
		paramMap.put("endDate", (endDate != null && !endDate.isBlank()) ? endDate : null);
		paramMap.put("offset", offset);
		paramMap.put("pageSize", pageSize);
		
		// 3. 서비스 호출
		List<PostManageDTO> list = service.getPagedReportPostList(paramMap);
		int totalCount = service.getTotalReportPostCount(paramMap); // 전체 글 수 (for 페이지네이션)
		
		// 디버그 출력
		logger.info("총 게시글 수: " + totalCount);
		logger.info("조회된 게시글 수: " + list.size());
		logger.info("첫 번째 게시글 제목: " + (list.isEmpty() ? "없음" : list.get(0).getPostTitle()));
		
		// 4. JSON 응답 작성
		Map<String, Object> result = new HashMap<>();
		result.put("postList", list);
		result.put("totalCount", totalCount);
		
		String json = gson.toJson(result);
		System.err.println("응답으로 나온거 : " + json);
		
		PrintWriter out = response.getWriter();
		out.print(json);
		out.flush();
	}
	
	
	// 글 상세보기
	private void handlePostDetail(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {

	    String postIdStr = request.getParameter("postId");
	    Integer postId = null;

	    try {
	        postId = Integer.parseInt(postIdStr);
	    } catch (NumberFormatException e) {
	        response.sendError(HttpServletResponse.SC_BAD_REQUEST, "유효하지 않은 postId");
	        return;
	    }

	    PostDAO postDAO = PostDAO.getInstance();
	    PostDetailDTO post = postDAO.getPostDetailById(postId);

	    if (post == null) {
	        response.sendError(HttpServletResponse.SC_NOT_FOUND, "게시글을 찾을 수 없습니다.");
	        return;
	    }

	    // 댓글 불러와서 넣기
	    ReplyDAO replyDAO = ReplyDAO.getInstance();
	    List<ReplyDetailDTO> replyList = replyDAO.getReplyListByPostId(postId);
	    post.setReplyList(replyList);

	    // 첨부파일 리스트 불러오기 (Null 체크 추가)
	    IAdminService pictureService = AdminServiceImpl.getService();
	    List<PictureAdminDTO> pictureList = new ArrayList<>();

	    if (post.getPicBundleId() != null) {
	        pictureList = pictureService.selectPictureAdminList(post.getPicBundleId());
	    }

	    request.setAttribute(어트리븉.게시글상세.get(), post);
	    request.setAttribute("pictureList", pictureList);
	    request.getRequestDispatcher("/WEB-INF/views/admin/adminPostDetail.jsp").forward(request, response);
	}
	
	
	private void handleReplyInsertDo(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	    request.setCharacterEncoding("UTF-8");
	    response.setContentType("text/plain; charset=UTF-8");

	    try {
	        // 세션에서 사용자 또는 관리자 로그인 정보 꺼냄
	        SessionDTO loginData = (SessionDTO) request.getSession().getAttribute("login");
	        AdminVO admin = (AdminVO) request.getSession().getAttribute("loginAdmin");

	        // 사용자나 관리자 모두 없으면 로그인 필요 응답
	        if (loginData == null && admin == null) {
	            response.getWriter().write("loginRequired");
	            return;
	        }

	        // 파라미터 꺼내기
	        String postIdStr = request.getParameter("postId");
	        String content = request.getParameter("replyContent");

	        if (postIdStr == null || postIdStr.isBlank() || content == null || content.isBlank()) {
	            response.getWriter().write("fail");
	            return;
	        }

	        int postId = Integer.parseInt(postIdStr);

	        // VO 생성
	        ReplyVO vo = new ReplyVO();
	        vo.setPostId(postId);
	        vo.setReplyContent(content);

	        // 사용자라면 사용자 정보에서 memId 꺼내고, 관리자라면 adminId 꺼내서 사용
	        if (loginData != null) {
	            vo.setMemId(loginData.getMemId());
	        } else {
	            vo.setMemId(admin.getAdmId());  // 관리자용 댓글 식별자 (관리자도 댓글 작성 가능)
	        }

	        // 서비스 호출
	        ReplyService service = ReplyService.getInstance();
	        service.handleInsertRequest(vo, loginData);  // loginData는 null일 수도 있음 → 서비스에서 처리해야 함

	        response.getWriter().write("success");

	    } catch (댓글예외 e) {
	        logger.error("댓글 작성 실패: {}", e.getMessage());
	        response.getWriter().write("fail");
	    } catch (Exception e) {
	        logger.error("댓글 등록 중 예외 발생", e);
	      
	        response.getWriter().write("fail");
	    }
	}

	
	
	// 공지사항 조회
	private void handleNoticeList(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	    request.getRequestDispatcher("/WEB-INF/views/admin/adminNoticeList.jsp").forward(request, response);
	}
	
	
	// 공지사항 전체조회 출력
	private void handleNoticeListDo(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	    response.setContentType("application/json;charset=UTF-8");
	    request.setCharacterEncoding("UTF-8");

	    // 🔹 1. 파라미터 수집
	    String searchField = request.getParameter("searchField");  // title 또는 nickname
	    String keyword = request.getParameter("keyword");
	    String categoryId = request.getParameter("categoryId");
	    String isUsing = request.getParameter("isUsing");
	    String startDate = request.getParameter("startDate");
	    String endDate = request.getParameter("endDate");

	    int page = 1;
	    int pageSize = 10;

	    try {
	        String pageParam = request.getParameter("page");
	        String sizeParam = request.getParameter("pageSize");

	        if (pageParam != null) page = Integer.parseInt(pageParam);
	        if (sizeParam != null) pageSize = Integer.parseInt(sizeParam);
	    } catch (NumberFormatException e) {
	        logger.warn("페이지 파라미터 파싱 실패. 기본값 사용");
	    }

	    int startRow = (page - 1) * pageSize + 1;
	    int endRow = page * pageSize;

	    // 🔹 2. 파라미터를 Map으로 정리
	    Map<String, Object> paramMap = new HashMap<>();
	    paramMap.put("searchField", searchField);
	    paramMap.put("keyword", keyword);
	    paramMap.put("categoryId", categoryId);
	    paramMap.put("isUsing", isUsing);
	    paramMap.put("startDate", startDate);
	    paramMap.put("endDate", endDate);
	    paramMap.put("startRow", startRow);
	    paramMap.put("endRow", endRow);

	    // 🔹 3. 서비스 호출
	    List<NoticeListDTO> list = service.getPagedNoticeList(paramMap);
	    int totalCount = service.getTotalNoticeCount(paramMap);

	    logger.info("총 공지사항 수: " + totalCount);
	    logger.info("조회된 공지사항 수: " + list.size());

	    // 🔹 4. 결과 JSON으로 변환
	    Map<String, Object> result = new HashMap<>();
	    result.put("noticeList", list);
	    result.put("totalCount", totalCount);

	    Gson gson = LDTGson.create();
	    String json = gson.toJson(result);

	    PrintWriter out = response.getWriter();
	    out.print(json);
	    out.flush();
	}

	
	// 공지사항 작성뷰
	private void handleNoticeWrite(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	    // 1. 카테고리 목록 조회
	    List<CategoryVO> categoryList = service.getNoticeCategories(); 
	    logger.info("카테고리 목록 사이즈: " + categoryList.size());

	    // 2. request에 데이터 담기
	    request.setAttribute("categoryList", categoryList);

	    // 3. 글쓰기 화면 JSP를 포함할 수 있도록 메인에 포함 지시
	    request.setAttribute("pageToInclude", "/WEB-INF/views/admin/noticeWrite.jsp");

	    // 4. adminMain.jsp 안에서 include로 보여줌
	    request.getRequestDispatcher("/WEB-INF/views/admin/adminMain.jsp").forward(request, response);
	}
	
	// 공지사항 상세보기 (include 방식)
	private void handleNoticeDetail(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	    String noticeIdStr = request.getParameter("noticeId");

	    // 유효성 검사
	    if (noticeIdStr == null || !noticeIdStr.matches("\\d+")) {
	        response.sendRedirect(request.getContextPath() + "/admin/main?view=noticelist&error=invalidId");
	        return;
	    }

	    int noticeId = Integer.parseInt(noticeIdStr);

	    // 공지사항 상세 조회
	    NoticeDetailDTO notice = service.getNoticeDetail(noticeId);

	    if (notice == null) {
	        response.sendRedirect(request.getContextPath() + "/admin/main?view=noticelist&error=notfound");
	        return;
	    }

	    // 첨부파일 목록 조회
	    List<PictureAdminDTO> pictureList = service.getPicturesByNoticeId(noticeId);

	    // 포함할 내부 JSP 경로 설정
	    String includePage = "/WEB-INF/views/admin/noticeDetail.jsp";

	    // request에 담기
	    request.setAttribute("notice", notice);
	    request.setAttribute("pictureList", pictureList);
	    request.setAttribute("pageToInclude", includePage);

	    // 메인 레이아웃으로 forward (동기 방식)
	    request.getRequestDispatcher("/WEB-INF/views/admin/adminMain.jsp").forward(request, response);
	}
    
    
    /**
    업데이트 페이지 뷰
    @param request
    @param response
    @throws ServletException
    @throws IOException*/
    private void handleNoticeUpdatePage(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 1. 파라미터로 전달된 noticeId 가져오기
        String noticeIdParam = request.getParameter("noticeId");
        int noticeId = 0;
        try {
            noticeId = Integer.parseInt(noticeIdParam);
        } catch (NumberFormatException e) {
            // 잘못된 요청이면 목록 페이지로 이동
            response.sendRedirect(request.getContextPath() + "/admin/noticelist");
            return;
        }

        // 2. 해당 공지사항 상세정보 조회
        NoticeDetailDTO notice = service.getNoticeDetail(noticeId);
        if (notice == null) {
            // 없는 ID면 목록으로
            response.sendRedirect(request.getContextPath() + "/admin/noticelist");
            return;
        }

        // 3. 첨부 이미지 목록 조회 (선택 사항)
        List<PictureAdminDTO> pictureList = service.getPicturesByNoticeId(noticeId);

        // 4. 카테고리 목록 조회
        List<CategoryVO> categoryList = service.getNoticeCategories();

        // 5. request에 데이터 담기
        request.setAttribute("notice", notice);
        request.setAttribute("pictureList", pictureList);
        request.setAttribute("categoryList", categoryList);

        // 6. 수정 폼 페이지로 포워딩
        request.setAttribute("pageToInclude", "/WEB-INF/views/admin/noticeUpdate.jsp");
        request.getRequestDispatcher("/WEB-INF/views/admin/adminMain.jsp").forward(request, response);
    }
    
	// 미니 글 리스트용 게시글 목록 (상세페이지에서만 사용)
//	private void handlePostListMini(HttpServletRequest request, HttpServletResponse response) throws IOException {
//		response.setContentType("application/json;charset=UTF-8");
//
//		// 1. 파라미터 꺼내기 (예: postId=100)
//		int postId = Integer.parseInt(request.getParameter("postId"));
//		logger.info("전달된 postId = " + postId);
//
//		// 2. 서비스 호출 시 postId 전달
//
//		List<PostManageDTO> list = service.getMiniPostList(postId);
//
//		// 3. JSON으로 응답
//		Gson gson = LDTGson.create();
//		String json = gson.toJson(list);
//
//		PrintWriter out = response.getWriter();
//		out.print(json);
//		out.flush();
//	}

	/**
	 * 게시글을 관리자 권한으로 삭제 처리 (post_stat = 'ADMDEL') 실제 삭제가 아닌 상태값만 변경하는 소프트 딜리트 방식
	 */

	private void handleAdminPostDelete(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		response.setContentType("application/json;charset=UTF-8");
		request.setCharacterEncoding("UTF-8"); // 인코딩

		Map<String, Object> resMap = new HashMap<>();

		try {
			int postId = Integer.parseInt(request.getParameter("postId"));
			logger.info("관리자 삭제 요청 - postId: " + postId);
			String postStat = request.getParameter("postStat");

			int result = service.adminDeletePost(postId, postStat);

			if (result > 0) {
				logger.info("게시글 상태 ADMDEL로 변경 성공");
				resMap.put("success", true);
			} else {
				logger.warn("게시글 상태 변경 실패 또는 존재하지 않는 게시글");
				resMap.put("success", false);
			}

		} catch (NumberFormatException e) {
			logger.error("postId 파라미터 파싱 실패", e);
			response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
			resMap.put("success", false);
			resMap.put("message", "잘못된 게시글 ID 형식입니다.");
		} catch (Exception e) {
			logger.error("게시글 삭제 처리 중 예외 발생", e);
			response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
			resMap.put("success", false);
			resMap.put("message", "서버 오류가 발생했습니다.");
		}

		// 객체로 JSON 응답
		Gson gson = LDTGson.create();
		String json = gson.toJson(resMap);

		PrintWriter out = response.getWriter();
		out.print(json);
		out.flush();
	}

	// 글 등록 처리 (POST 요청)
	private void handleNoticeWriteDo(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		
		String jsonStr = ServletUtil.readRequestBody(request);
		NoticeWriteRequestDTO dto = gson.fromJson(jsonStr, NoticeWriteRequestDTO.class);

		// 세션 또는 파라미터에서 관리자 ID 가져오기
		AdminVO admin = (AdminVO) request.getSession().getAttribute("loginAdmin");
		String loginId = admin.getAdmId();
	
		// VO 객체에 데이터 세팅
		dto.setAdmId(loginId);
		
		// 슈퍼 하드코딩 위험! 리팩토링!
		switch(dto.getGenBoardId()) {
		case 1 : dto.setCategoryId(61); break;	
		case 21 : dto.setCategoryId(2); break;
		case 23 : dto.setCategoryId(3); break;
		case 24 : dto.setCategoryId(21); break;
		case 41 : dto.setCategoryId(101); break;
		}
		
//		관리자 공지는 61, 보드아이디는 1
//		시설물 공지는 2, 보드아이디는  21
//		동네생활  공지는 3, 보드아이디는 23
//		소식 공지는 21 보드아이디는  24
//		중고거래 공지는 101, 보드아이디는 41
		
		Gson debugGson = PrettyLDTGson.create();
		System.err.println(debugGson.toJson(dto));
		
		IAdminDao adminDAO = AdminDaoImpl.getDao();
		
		int result = adminDAO.insertNotice2(dto);

		// 응답 처리
		response.setContentType("application/json; charset=UTF-8");
		
		if(result > 0) {
			response.getWriter().write(gson.toJson(비동기응답.성공.맵()));
		} else {
			response.getWriter().write(gson.toJson(비동기응답.실패.맵()));
		}
		
	}

	
	/**
	 * 공지사항 다건 삭제 처리 (POST)
	 * 요청: /admin/noticedelete.do
	 * 요청 바디(JSON): [1, 2, 3]
	 * 응답: "success" / "fail"
	 */
	private void handleNoticeDeleteDo(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {

	    // JSON 형식으로 넘어온 noticeId 리스트 읽기
	    String json = ServletUtil.readRequestBody(request); // 요청 body를 문자열로 읽기
	    Gson gson = LDTGson.create();
	    List<Integer> noticeIds = gson.fromJson(json, new com.google.gson.reflect.TypeToken<List<Integer>>() {}.getType());

	    logger.info("💥 삭제 요청 받은 ID 목록: " + noticeIds);

	    // 서비스 호출
	    int result = service.deleteNotices(noticeIds);

	    // 응답 처리
	    response.setContentType("text/plain;charset=UTF-8");
	    response.getWriter().write(result > 0 ? "success" : "fail");
	}
	
	
	/**
    
	[POST] /admin/noticestatusupdate.do
	공지사항의 사용 여부 상태를 변경하는 요청을 처리
	요청 파라미터:
	noticeId: 공지사항 ID (int)
	isUsing: 변경할 상태 값 ("Y" or "N")
	응답:
	성공: "success"
	실패: "fail" or "invalid-id"
	*/
	private void handleNoticeStatusUpdateDo(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	    String noticeIdStr = request.getParameter("noticeId");
	    String isUsing = request.getParameter("isUsing");

	        int noticeId = 0;
	        try {
	            noticeId = Integer.parseInt(noticeIdStr);
	        } catch (NumberFormatException e) {
	            response.setStatus(400); // 잘못된 파라미터
	            response.getWriter().write("invalid-id");
	            return;
	        }

	        int result = service.updateNoticeStatus(noticeId, isUsing);

	        response.setContentType("text/plain; charset=UTF-8");
	        response.getWriter().write(result > 0 ? "success" : "fail");
	    }
	
	/**
	 * 공지사항 글 수정 폼
	 * @param request
	 * @param response
	 * @throws IOException*/
	private void handleNoticeUpdateDo(HttpServletRequest request, HttpServletResponse response) throws IOException {// 1. 파라미터 받기
	    String loginId = request.getParameter("admId"); // 실제로는 세션에서 꺼내는 게 좋음

	        String title = request.getParameter("noticeTitle");
	        String content = request.getParameter("content");
	        String isUsing = request.getParameter("isUsing") == null ? "N" : "Y"; // 체크 안 하면 null

	        int categoryId = 0;
	        int noticeId = 0;
	        try {
	            categoryId = Integer.parseInt(request.getParameter("categoryId"));
	            noticeId = Integer.parseInt(request.getParameter("noticeId"));
	        } catch (NumberFormatException e) {
	            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
	            response.getWriter().write("Invalid parameter");
	            return;
	        }

	        // 2. VO 객체 세팅
	        NoticeVO vo = new NoticeVO();
	        vo.setNoticeId(noticeId);
	        vo.setNoticeTitle(title);
	        vo.setContent(content);
	        vo.setCategoryId(categoryId);
	        vo.setIsUsing(isUsing);
	        vo.setAdmId(loginId);

	        // 3. DB 수정
	        int result = service.updateNotice(vo);

	        // 4. 응답
	        response.setContentType("text/plain; charset=UTF-8");
	        response.getWriter().write(result > 0 ? "success" : "fail");
	    }
	
	/**
	 * 신고 상태 변경용 메서드
	 * @param request
	 * @param response
	 * @throws IOException
	 * @author 송태호
	 */	
	private void handleProgressSwitchDo(HttpServletRequest request, HttpServletResponse response) throws IOException {
		// 1. 파라미터 받기
		String strPostId = request.getParameter("postId");
		String progress = request.getParameter("postStat");
		String adminReply = request.getParameter("adminReply");
		
		logger.info("글번호 : {} 변경할 신고상태 : {} 관리자 답변 : {}", strPostId, progress, adminReply);
		
		response.setContentType("application/json; charset=UTF-8");
		
		try {
			service.switchProgressReqeust(strPostId, progress, adminReply);
			response.getWriter().write(gson.toJson(비동기응답.성공.맵()));
		} catch(관리자예외 e) {
			e.printStackTrace();
			response.getWriter().write(gson.toJson(비동기응답.실패.맵()));
		}
	}
	
	/**
	 * 관리자가 사이트 내 신고 상세내용 열람 요청 시 응답하는 메서드
	 * @param request
	 * @param response
	 * @throws IOException
	 * @author 송태호
	 */	
	private void handleReportDetail(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	    String strReportId = request.getParameter("report_id");
	    
	    System.err.println("핸들리포트디테일실행중");
	    
	    try {
	    	AdminReportDetailDTO dto = service.setReportDetailPage(strReportId);
	    	
	    	System.err.println("신고디테일페이지에 보여줄것중 신고자 부분 : " + dto.getReportDetailDTO().toString());
	    	System.err.println("신고디테일페이지에 보여줄것중 신고자 부분 : " + dto.getReportDetailDTO().toString());
	    	
	    	if(dto.getType().equals(DB코드.회원.get())) {
	    		// 회원 프로필 페이지따라한 페이지 넣어주기
	    	} else {
	    		request.setAttribute(어트리븉.관리자가볼신고대상과신고내용.get(), dto);
			    request.getRequestDispatcher("/WEB-INF/views/admin/adminReportDetail.jsp").forward(request, response);
	    	}
	    } catch (Exception e) {
	    	e.printStackTrace();
	    }
	}
}