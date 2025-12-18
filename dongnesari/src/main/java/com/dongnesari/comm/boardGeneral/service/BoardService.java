package com.dongnesari.comm.boardGeneral.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.dongnesari.comm.admin.dto.NoticeWriteRequestDTO;
import com.dongnesari.comm.admin.vo.NoticeVO;
import com.dongnesari.comm.boardGeneral.dao.BoardDAO;
import com.dongnesari.comm.boardGeneral.dao.PostDAO;
import com.dongnesari.comm.boardGeneral.dao.ReplyDAO;
import com.dongnesari.comm.boardGeneral.dto.GeneralBoardDTO;
import com.dongnesari.comm.boardGeneral.dto.PostDetailDTO;
import com.dongnesari.comm.boardGeneral.dto.PostReWriteFormDTO;
import com.dongnesari.comm.boardGeneral.dto.PostReWriteRequestDTO;
import com.dongnesari.comm.boardGeneral.dto.PostSearchDTO;
import com.dongnesari.comm.boardGeneral.dto.ReplyDetailDTO;
import com.dongnesari.comm.boardGeneral.dto.ReportCategoryDTO;
import com.dongnesari.comm.boardGeneral.dto.ScrapDTO;
import com.dongnesari.comm.boardGeneral.dto.request.BoardPageReqDTO;
import com.dongnesari.comm.boardGeneral.dto.response.BoardPageDTO;
import com.dongnesari.comm.boardGeneral.dto.response.PaginationDTO;
import com.dongnesari.comm.boardGeneral.dto.response.PostLabelDTO;
import com.dongnesari.comm.boardGeneral.dto.spaghetti.ReportBoardPageDTO;
import com.dongnesari.comm.boardGeneral.dto.spaghetti.ReportPostLabelDTO;
import com.dongnesari.comm.boardGeneral.vo.GenCategoryVO;
import com.dongnesari.comm.boardGeneral.vo.LikeVO;
import com.dongnesari.comm.boardGeneral.vo.PostVO;
import com.dongnesari.comm.boardGeneral.vo.ReportPostVO;
import com.dongnesari.comm.common.dao.CommonDAO;
import com.dongnesari.comm.common.exception.게시판예외;
import com.dongnesari.comm.common.exception.게시판예외.원인;
import com.dongnesari.comm.common.exception.회원예외;
import com.dongnesari.comm.common.vo.CoordinateVO;
import com.dongnesari.comm.file.dao.FileDAOImpl;
import com.dongnesari.comm.file.dao.IFileDAO;
import com.dongnesari.comm.member.dto.SessionDTO;
import com.dongnesari.comm.member.service.MemberService;
import com.dongnesari.comm.pic.vo.PictureVO;
import com.dongnesari.comm.util.PrettyLDTGson;
import com.dongnesari.comm.util.하드코딩방지.DB코드;

public class BoardService {
	private static BoardService instance;
	public static BoardService getInstance() {
		if(instance == null) {
			instance = new BoardService();
			logger.info("BoardService 생성됨.");
		}
		return instance;
	}
	
	private static final Logger logger = LogManager.getLogger(BoardService.class);
	private BoardDAO boardDAO = BoardDAO.getInstance();
	private PostDAO postDAO = PostDAO.getInstance();
	private ReplyDAO replyDAO = ReplyDAO.getInstance();
	private IFileDAO fileDAO = FileDAOImpl.getInstance();
	private CommonDAO commonDAO = CommonDAO.getInstance();
	
	// 한 페이지에 글 몇개?
	private static final int PAGE_SIZE = 8;
	
	/**
	 * 게시판이름 유효성 검사를 통과한 게시판 정보를 반환하는 메서드. 
	 * @param boardName 클라이언트가 요청한 게시판 이름
	 * @throws 게시판예외 boardName==null 혹은 요청한 게시판 이름이 DB에 없을 때.
	 */
	public GeneralBoardDTO getValidateBoard(String boardName) throws 게시판예외 {
		if(boardName == null || boardName.isBlank()) throw new 게시판예외(원인.게시판아이디입력안함);
		GeneralBoardDTO boardDTO = boardDAO.getBoardInfoByName(boardName);
		if(boardDTO == null) throw new 게시판예외(원인.게시판없음);
		return boardDTO;
	}
	
	/**
	 * 게시판이름 유효성 검사를 통과한 게시판의 카테고리 정보 리스트를 반환하는 메서드. 
	 * @param boardName 클라이언트가 요청한 게시판 이름
	 * @throws 게시판예외 boardName==null 혹은 요청한 게시판 이름이 DB에 없을 때.
	 */
	public List<GenCategoryVO> getValidateCategories(String boardName) throws 게시판예외 {
		GeneralBoardDTO boardDTO = getValidateBoard(boardName);
		List<GenCategoryVO> list = boardDAO.getCategoriesByBoardId(boardDTO.getBoardId());
		if(list.size() == 0) throw new 게시판예외(원인.준비중인게시판);
		return list;
	}
	
	public int getValidatePage(String strPage) throws 게시판예외 {
		int page = 1;
		try {page = Integer.parseInt(strPage);}
		catch(NumberFormatException e) {page = 1;}
		if(page < 1) throw new 게시판예외(원인.게시판페이지가0이하임);
		return page;
	}
	
	
	/**
	 * 글쓰기 폼을 요청받은 게시판 이름, 로그인 데이터를 받아<br>
	 * 게시판이 존재하는지, 작성 권한 있는지 확인하고<br>
	 * 글쓰기 폼에 필요한 게시판 정보 + 하위 카테고리 데이터 넘겨주는 메서드
	 * @param boardName 클라이언트가 글쓰기 폼 요청한 게시판 이름
	 * @param loginData 클라이언트의 세션에 들어있던 로그인데이터 
	 * @throws 게시판예외 글 작성 실패 시 예외 던짐  
	 * @throws 회원예외 비로그인 상태로 글 작성 요청 시 예외 던짐  
	 * @author 송태호
	 */
	public GeneralBoardDTO setWriteForm(String boardName, SessionDTO loginData) throws 게시판예외, 회원예외 {
		// 1. 받아온 게시판 이름이 사이트에 있는지 확인
		GeneralBoardDTO boardDTO = getValidateBoard(boardName);
		
		// 2. 로그인하여 글 쓸 수 있는 상태인지 확인
		MemberService memService = MemberService.getInstance();
		memService.isLogined(loginData);
		
		// 3. 전부 통과하면 DTO에 하위 카테고리 정보까지 넣어서 반환 
		int boardId = boardDTO.getBoardId();
		List<GenCategoryVO> list = boardDAO.getCategoriesByBoardId(boardId);
		boardDTO.setCategories(list);
		return boardDTO;
	}
	
	/** 리팩토링필요(받는 vo를 writerequestDTO로)
	 * 작성한 게시글 내용과 로그인데이터로 글 작성하는 메서드.<br>
	 * 글 작성 성공 시 초기화된 글 수치 데이터도 작성함.
	 * @param vo 클라이언트가 작성한 글 내용
	 * @param cdVO 클라이언트가 지정한 좌표 
	 * @param loginData 클라이언트의 세션에 들어있던 로그인데이터 
	 * @throws 게시판예외 글 작성 실패 시 예외 던짐
	 * @throws 회원예외 비로그인 상태로 글 작성 요청 시 예외 던짐  
	 * @author 송태호
	 */
	public void handleWriteRequest(PostVO vo, CoordinateVO cdVO, SessionDTO loginData) throws 게시판예외, 회원예외 {
		// 1. 세션에 로그인 데이터 있는지 확인.
		MemberService memService = MemberService.getInstance();
		memService.isLogined(loginData);
		
		// 2. 게시글 정보에 로그인데이터의 회원고유번호 추가
		vo.setMemId(loginData.getMemId());
		
		// 3. 위/경도 데이터 들어있으면 그걸로 지도 데이터 만들고, 그 번호 넣어주기
		if(cdVO.getLati() != null && cdVO.getLongi() != null) {
			CommonDAO commonDAO = CommonDAO.getInstance();
			Integer coordId = commonDAO.insertCoordi(cdVO);
			vo.setCoordId(coordId);
		}
		
		// 3.5 글쓴이의 동네를 글 정보에 삽입
		String district = loginData.getAddressVO().getDistrict();
		vo.setDistrict(district);
		
		// 4. 글 작성하고 됐는지 확인.
		int postId = postDAO.insertPost(vo);
		if(postId == 0) throw new 게시판예외(원인.게시글작성실패);
		
		postDAO.insertPostStat(postId);
	}
	
	public void handleWriteARequest(PostVO vo, CoordinateVO cdVO, String rptCategoryId, SessionDTO loginData) throws 게시판예외, 회원예외 {
		// 1. 세션에 로그인 데이터 있는지 확인.
		MemberService memService = MemberService.getInstance();
		memService.isLogined(loginData);
		
		// 2. 게시글 정보에 로그인데이터의 회원고유번호 추가
		vo.setMemId(loginData.getMemId());
		
		// 3. 위/경도 데이터 들어있으면 그걸로 지도 데이터 만들고, 그 번호 넣어주기
		if(cdVO.getLati() != null && cdVO.getLongi() != null) {
			CommonDAO commonDAO = CommonDAO.getInstance();
			Integer coordId = commonDAO.insertCoordi(cdVO);
			vo.setCoordId(coordId);
		}
		
		// 3.5 글쓴이의 동네를 글 정보에 삽입
		String district = loginData.getAddressVO().getDistrict();
		vo.setDistrict(district);
		
		// 4. 글 작성하고 됐는지 확인.
		int postId = postDAO.insertPost(vo);
		if(postId == 0) throw new 게시판예외(원인.게시글작성실패);
		
		postDAO.insertPostStat(postId);
		
		postDAO.insertReportData(postId, rptCategoryId);
	}
		
	/** 리팩토링 필요 : 스파게티화 경고!!!
	 * 클라이언트가 요청한 게시판 페이지 요청 정보를 받아 각각 유효성 검사한 후<br>
	 * 게시판의 하위 카테고리를 추출해 게시판 목록 구성에 필요한 정보 리스트를 반환하는 메서드.
	 * @param boardName 클라이언트가 요청한 게시판 이름
	 * @param pageStr 클라이언트가 요청한 게시판 페이지 번호, 숫자 변환 필요 
	 * @throws 게시판예외 게시판이 없거나, 하위 카테고리가 없을 때   
	 * @author 송태호
	 */
	public BoardPageDTO getBoardPage(BoardPageReqDTO requestDTO, SessionDTO loginData) throws 게시판예외 {
		// 0. DAO 요청용 DTO, Controller 응답용 DTO 각각 생성.
		PostSearchDTO requestToDAO = new PostSearchDTO(PAGE_SIZE);
		BoardPageDTO responseToCntl = new BoardPageDTO();
		
		// 1. 게시판 이름으로 유효성 검사 통과한 게시판 정보 가져오기.
		String boardName = requestDTO.getBoardName();
		GeneralBoardDTO boardDTO = getValidateBoard(boardName);
		responseToCntl.setGeneralBoardDTO(boardDTO);
		
		// 2. 요청한 page 숫자로 변환, 숫자가 아니면 1페이지로 강제 변환 
		String pageStr = requestDTO.getPageStr();
		int page = getValidatePage(pageStr);
		requestToDAO.setPageNo(page);
		
		// 3. 게시판 고유번호로 하위 카테고리 정보들 가져오기
		int boardId = boardDTO.getBoardId();
		List<GenCategoryVO> categories = boardDAO.getCategoriesByBoardId(boardId);
		if(categories.size() == 0) throw new 게시판예외(원인.준비중인게시판);
		boardDTO.setCategories(categories);
		
		// 4. 필터링 조건으로 특정 카테고리를 요청했으면 실제로 있는 카테고리인지 확인.
		String categoryName = requestDTO.getCategoryName();
		if(categoryName != null && !categoryName.isBlank()) {
			boolean isSubCategory = false;
			List<Integer> categoryId = new ArrayList<Integer>();
			for(GenCategoryVO vo : categories) { // 모든 카테고리에 대해 요청한 카테고리이름이 있는지 확인하고
				if(vo.getCategoryName().equals(categoryName)) {
					isSubCategory = true;
					String currentCategoryName = vo.getCategoryName();
					responseToCntl.setCurrentCategoryName(currentCategoryName);
					categoryId.add(vo.getCategoryId());
				}
			}
			if(!isSubCategory) throw new 게시판예외(원인.자식카테고리가아님);
			else requestToDAO.setCategoryIds(categoryId);
		} else { // 특정 카테고리 요청한 게 아니면 자식 카테고리 전부
			List<Integer> categoryIds = new ArrayList<Integer>();
			for(int i=0; i<categories.size(); i++) categoryIds.add(categories.get(i).getCategoryId());
			requestToDAO.setCategoryIds(categoryIds);
		}
		
		// 5. 검색어 파라미터를 요청했으면 넣어주기, 타입도 같이.
		String keyword = requestDTO.getKeyword();
		if(keyword != null && !keyword.isBlank()) {
			requestToDAO.setKeyword(keyword);
			String type = requestDTO.getType();
			if(type != null && !type.isBlank()) {
				requestToDAO.setType(type);
			}	
		}

		// 5-1. 로그인 한 상태면 주변 동네에서 작성된 게시글만 보여주기
		if(loginData != null) {
			Set<String> neighbor = loginData.getNeighborSet();
			neighbor.add(loginData.getAddressVO().getDistrict());
			requestToDAO.setNeighbor(neighbor);
			/* requestToDAO.setNeighborOnly(true); */
			
			/*
			 * String 저거 = "대전시 중구 유천동";
			 * 
			 * String 스트링배열[] = 저거.trim().split(" ");
			 * 
			 * String 동 = 스트링배열[2]; System.out.println(동);
			 */
	    	
			
			// 🔥 소식 게시판과 다른 게시판의 기본값을 다르게 처리 -- 김주민이 살짝 수정함..ㅈㅅ
		    String onlyNeighbor = requestDTO.getOnlyNeighbor();
		    
		    if(onlyNeighbor == null) {
		        // 파라미터가 없는 경우 (처음 접속)
		        if("소식".equals(boardName)) {
		            requestToDAO.setNeighborOnly(false); // 소식 게시판: 기본값 전체 보기
		        } else {
		            requestToDAO.setNeighborOnly(true);  // 다른 게시판: 기본값 주변 동네만
		        }
		    } else {
		        // 파라미터가 있는 경우 (사용자가 체크박스 조작함)
		        requestToDAO.setNeighborOnly(Boolean.parseBoolean(onlyNeighbor));
		    }
		} else {
		    // 로그인하지 않은 경우 전체 게시글 보기
		    requestToDAO.setNeighborOnly(false);
			
		}
		
		// 5-2. 근데 로그인한사람도 게시글 다 보고 싶다고 하면
		String onlyNeighbor = requestDTO.getOnlyNeighbor();
		if(onlyNeighbor != null && Boolean.parseBoolean(onlyNeighbor) == false) {
			requestToDAO.setNeighborOnly(false);
		}
		
		// 6. 하드코딩된, 페이지당 게시글 8개만큼 요청 후 반환. 리팩토링 필요.
		List<PostLabelDTO> postList = boardDAO.getPostListBySearchDTO(requestToDAO);
		
		// 김주민이 추가.. -소식 게시판 썸네일 때문에 - 이미지 URL 추가하는 부분
		for(PostLabelDTO post : postList) {
		    System.out.println("DEBUG: post.getPicBundleId() = " + post.getPicBundleId());
		    if(post.getPicBundleId() != 0) {
		        try {
		            List<PictureVO> pictures = fileDAO.selectImagesByBundle(post.getPicBundleId());
		            System.out.println("DEBUG: pictures size = " + (pictures != null ? pictures.size() : "null"));
		            if(pictures != null && pictures.size() > 0) {
		                // 기존 상세보기와 동일한 URL 사용
		                int picOrder = pictures.get(0).getPicOrder();
		                post.setImageUrl("/image/view?picOrder=" + picOrder);  // /dongnesari 빼고!
		                System.out.println("DEBUG: post.getImageUrl() = " + post.getImageUrl());
		            }
		        } catch(Exception e) {
		            System.out.println("DEBUG: Exception = " + e.getMessage());
		            post.setImageUrl(null);
		        }
		    }
		}
		
		responseToCntl.setPostList(postList);
		
		// 7. 페이지네이션 정보
		int totalPostCount = boardDAO.countPostBySearchDTO(requestToDAO);
		PaginationDTO paginationDTO = new PaginationDTO(totalPostCount, page, PAGE_SIZE);
		responseToCntl.setPaginationDTO(paginationDTO);
		System.err.println("총 " + totalPostCount + "개의 글을 찾았습니다.");
		
		// 이 게시판에 해당하는 공지사항이 있으면
		// List<NoticeVO> notice에 셋 해주기
		List<NoticeVO> notice = postDAO.getNoticesByBoardId(boardId);
		responseToCntl.setNotice(notice);
		
		return responseToCntl;
	}
	
	// 리팩토링 : 하드코딩으로 범벅한 스파게티코드.... 스파게티처럼 먹어서 없애고싶다
	public ReportBoardPageDTO getRptBoardPage(BoardPageReqDTO requestDTO) throws 게시판예외 {
		// 0. DAO 요청용 DTO, Controller 응답용 DTO 각각 생성.
		PostSearchDTO requestToDAO = new PostSearchDTO(PAGE_SIZE);
		ReportBoardPageDTO responseToCntl = new ReportBoardPageDTO();
		
		// 1. 게시판 이름으로 유효성 검사 통과한 게시판 정보 가져오기.
		String boardName = requestDTO.getBoardName();
		GeneralBoardDTO boardDTO = getValidateBoard(boardName);
		responseToCntl.setGeneralBoardDTO(boardDTO);
		
		// 2. 요청한 page 숫자로 변환, 숫자가 아니면 1페이지로 강제 변환 
		String pageStr = requestDTO.getPageStr();
		int page = getValidatePage(pageStr);
		requestToDAO.setPageNo(page);
		
		// 3. 게시판 고유번호로 하위 카테고리 정보들 가져오기
		int boardId = boardDTO.getBoardId();
		List<GenCategoryVO> categories = boardDAO.getCategoriesByBoardId(boardId);
		if(categories.size() == 0) throw new 게시판예외(원인.준비중인게시판);
		boardDTO.setCategories(categories);
		
		// 4. 필터링 조건으로 특정 카테고리를 요청했으면 실제로 있는 카테고리인지 확인.
		String categoryName = requestDTO.getCategoryName();
		if(categoryName != null && !categoryName.isBlank()) {
			boolean isSubCategory = false;
			List<Integer> categoryId = new ArrayList<Integer>();
			for(GenCategoryVO vo : categories) { // 모든 카테고리에 대해 요청한 카테고리이름이 있는지 확인하고
				if(vo.getCategoryName().equals(categoryName)) {
					isSubCategory = true;
					String currentCategoryName = vo.getCategoryName();
					responseToCntl.setCurrentCategoryName(currentCategoryName);
					categoryId.add(vo.getCategoryId());
				}
			}
			if(!isSubCategory) throw new 게시판예외(원인.자식카테고리가아님);
			else requestToDAO.setCategoryIds(categoryId);
		} else { // 특정 카테고리 요청한 게 아니면 자식 카테고리 전부
			List<Integer> categoryIds = new ArrayList<Integer>();
			for(int i=0; i<categories.size(); i++) categoryIds.add(categories.get(i).getCategoryId());
			requestToDAO.setCategoryIds(categoryIds);
		}
		
		// 5. 검색어 파라미터를 요청했으면 넣어주기, 타입도 같이.
		String keyword = requestDTO.getKeyword();
		if(keyword != null && !keyword.isBlank()) {
			requestToDAO.setKeyword(keyword);
			String type = requestDTO.getType();
			if(type != null && !type.isBlank()) {
				requestToDAO.setType(type);
			}	
		}
		
		// 6. 하드코딩된, 페이지당 게시글 8개만큼 요청 후 반환. 리팩토링 필요.
		List<ReportPostLabelDTO> postList = boardDAO.getReportPostListBySearchDTO(requestToDAO);
		responseToCntl.setPostList(postList);
		
		// 7. 페이지네이션 정보
		int totalPostCount = boardDAO.countPostBySearchDTO(requestToDAO);
		System.err.println("총 " + totalPostCount + "개의 글을 찾았습니다.");
		
		PaginationDTO paginationDTO = new PaginationDTO(totalPostCount, page, PAGE_SIZE);
		responseToCntl.setPaginationDTO(paginationDTO);
		
		return responseToCntl;
	}
	
	/**
	 * 읽을 수 있는 게시글인지 확인하고, 가능한 경우 상세보기에 필요한 데이터를 구성하는 메서드.
	 * @param strPostId 클라이언트가 쿼리스트링으로 요청한 String 형 post_id.
	 * @return PostDetailDTO 사용자의 좋아요 눌렀는지, 작성자 본인인지, 좋댓조스 수치와 첨부한 사진 주소&좌표
	 * @throws isReadablePost가 던진 예외 그대로 전달
	 * @author 송태호 
	 */
	public PostDetailDTO setDetailPage(String strPostId, SessionDTO loginData) throws 게시판예외 {
		// 1. 받은 게시글번호 유효성검사. 게시판예외 2종 던짐
		int postId = isValidPostId(strPostId);
		
		// 2. 데이터 가져온 후, 추가 데이터 구성. 게시판예외 2종 던짐
		PostDetailDTO dto = postDAO.getPostDetailById(postId);
		if(dto == null) throw new 게시판예외(원인.게시글없음);
		
		if(!dto.getPostStat().equals(DB코드.게시글_활성.get())) { // 활성이 아닐때
			if(dto.getPostStat().equals(DB코드.게시글_비공개.get())) { // 비공개 상태면
				if(loginData == null || !loginData.getMemId().equals(dto.getMemId())) { // 자기가 쓴글이 아닐때
					throw new 게시판예외(원인.비공개); // 못보게
				}
			} else { // 활성이 아니면서 비공개도 아니면
				throw new 게시판예외(원인.삭제또는숨김);
			}
		}
		
		// 2-1. 게시글에 좋아요 눌렀는지, 요청자가 작성자 자신인지 확인
		if(loginData != null) {
			boolean isAuthor = loginData.getMemId().equals(dto.getMemId());
			boolean likeToPost = postDAO.checkLike(new LikeVO(loginData.getMemId(), postId));
			
			// 스크랩 상태 확인
		    ScrapDTO scrapDto = new ScrapDTO();
		    scrapDto.setPostId(postId);
		    scrapDto.setMemId(loginData.getMemId());
		    boolean isScrapped = ScrapService.getInstance().isScrapped(scrapDto);
			
			dto.setIsAuthor(isAuthor);
			dto.setIsLike(likeToPost);
			dto.setIsScrapped(isScrapped);
		} else {
			dto.setIsAuthor(false);
			dto.setIsLike(false);
			dto.setIsScrapped(false);
		}
		
		// 2-2. 게시글에 첨부한 사진이 있으면 사진주소 리스트 추가
		Integer picBunId = dto.getPicBundleId();
		if(picBunId != null) {
//			List<String> imgDirs = fileDAO.selectImageUrlsByBundle(picBunId);
//			dto.setImgDirs(imgDirs);
			List<PictureVO> imgInfos = fileDAO.selectImagesByBundle(picBunId);
		    dto.setImgInfos(imgInfos);
		}
		
		// 2-3. 게시글에 첨부한 좌표가 있으면 좌표 VO 추가
		Integer coordId = dto.getCoordId();
		if(coordId != null) {
			CoordinateVO coord = commonDAO.getCoordiById(coordId);
			// 리팩토링 필요 : 만약 만약 DB의 coordId가 삭제되어서 못불러오면 예외처리
			// 아마도 if (coord == null) throw new 게시판예외(원인.좌표삭제됨)
			dto.setCoord(coord);
			logger.info("확실히 좌표 넣었다 ! 넣은 좌표 : {}", coord.toString());
		}
		
		// 2-4. 달릴 댓글 목록 가져와서 추가.
		List<ReplyDetailDTO> replyList = replyDAO.getReplyListByPostId(postId);
		
		// 댓글 개수 설정 추가 -- 김주민이 슬쩍 추가하고 감.. 댓글수카운트가 안돼서... 오류나면 삭제함....
		dto.setReplyCnt(replyList.size());
		
		// 로그인 상태인 경우, 자신이 작성한 댓글에 삭제 버튼 표시하기 위해 boolean 설정
		if(loginData != null) {
			for(int i=0; i<replyList.size(); i++) {
				ReplyDetailDTO currentDTO = replyList.get(i);
				if( loginData.getMemId().equals( currentDTO.getMemId() )) {
					currentDTO.setIsMyReply(true);
				}
			}
		}
		dto.setReplyList(replyList);
		
		// 2-5. 신고 게시물일 수도 있으니까 추가 데이터 넣어주기
		ReportPostVO reportPost = boardDAO.getReportPostByPostId(postId);
		dto.setReportPost(reportPost);
		logger.info("보드서비스에서 알립니다.");
		logger.info("이 게시물 번호는 {}, 이 번호로 가져온 신고글 나머지는 {}", postId, reportPost);
		
		// 2-6. 조회수 증가시키기
		postDAO.increaseViewCnt(postId);
		
		return dto;
	}
	
	public NoticeWriteRequestDTO setNoticePage(String strNoticeId) {
		
		int noticeId = 0;
		
		try {
			noticeId = Integer.parseInt(strNoticeId);
		} catch (NumberFormatException e) {
			throw new 게시판예외(원인.게시글번호가숫자가아님);
		}
		
		NoticeWriteRequestDTO dto = postDAO.getNoticeByNoticeId(noticeId);
		
		System.err.println(dto.toString());
		
		dto.setAdmName("동네살이 관리자");
		
		if(dto.getPicBundleId() != null) {
			List<PictureVO> pictures = commonDAO.getPictureListByPicBundleId(dto.getPicBundleId());
			dto.setPictures(pictures);
		}
		
		return dto;
	}
	
	/**
	 * 요청한 게시글번호 유효하며 삭제되지 않았는지 확인하고,<br>
	 * 동봉한 로그인데이터로 게시글 수정 권한을 확인한 후<br>
	 * 수정 폼에 필요한 데이터를 반환하는 메서드.
	 * @param strPostId 클라이언트가 쿼리스트링으로 요청한 String 형 post_id.
	 * @param loginData 클라이언트가 제공한 로그인데이터.
	 * @return PostReWriteDTO 수정 가능하면 "해당 게시글 & 속한 게시판" 정보를 반환.
	 * @throws 게시판예외 없는 게시글이거나, 읽을 수 없거나, 수정 권한이 없을 경우
	 * @author 송태호
	 */
	public PostReWriteFormDTO setReWriteForm(String strPostId, SessionDTO loginData) throws 게시판예외 {
		// 1. 숫자인지 확인. 게시판오류 2종 던짐.
		int postId = isValidPostId(strPostId);
		
		// 2. 가져와본다음 있는지 확인. 게시판오류 1종 던짐.
		PostDetailDTO dto = postDAO.getPostDetailById(postId);
		if(dto == null) throw new 게시판예외(원인.게시글없음);
		
		System.err.println("이게 가져온 postDetailDTO");
		System.out.println(PrettyLDTGson.create().toJson(dto));
		System.err.println("이게 가져온 postDetailDTO");
		
		// 3. 이미 삭제된건지 확인. 관리자 숨김 상태이거나 활성 상태이면 수정 가능.
		if(dto.getPostStat().equals(DB코드.게시글_삭제.get())) {
			throw new 게시판예외(원인.이미삭제됨);
		}
		
		// 4. 수정권한 확인. 게시판오류 1종.
		if(loginData == null || !loginData.getMemId().equals(dto.getMemId())) {
			throw new 게시판예외(원인.수정삭제권한없음);
		}
		
		// 5. 게시판ID로 형제 카테고리 목록 저장
		int boardId = dto.getBoardId();
		List<GenCategoryVO> list = boardDAO.getCategoriesByBoardId(boardId);
		
		// 6. 수정에 필요한 게시글 상세정보 + 카테고리 변경에 필요한 게시판 정보 저장 
		PostReWriteFormDTO prwfDTO = new PostReWriteFormDTO();
		prwfDTO.setPost(dto);
		prwfDTO.setCategoryList(list);
		
		// 7. 게시글에 첨부한 사진들 가져와 저장 후 반환
		Integer picBunId = dto.getPicBundleId();
		if(picBunId != null) {
			List<PictureVO> imgs = commonDAO.getPictureListByPicBundleId(picBunId);
			prwfDTO.setImgs(imgs);
		}
		
		// 8. 주소가 첨부되어있었으면
		if(dto.getCoordId() != null) {
			CoordinateVO coordinateVO = commonDAO.getCoordiById(dto.getCoordId());
			prwfDTO.setCoordinateVO(coordinateVO);
		}
		
		return prwfDTO;
	}
	
	/**
	 * 요청한 게시글번호가 숫자인지 & 읽을 수 있는지 확인하고,<br>
	 * 동봉한 로그인데이터로 게시글 수정 권한을 확인하여 수정하는 메서드.
	 * @param dto 수정 폼에서 입력한 데이터들
	 * @param loginData 클라이언트가 제공한 로그인데이터.
	 * @throws 게시판예외 없는 게시글이거나, 읽을 수 없거나, 필수 데이터가 없거나,<br>
	 * 게시판을 변경하는 수정 요청이거나, 수정 권한이 없을 경우
	 * @author 송태호
	 */
	public boolean handleReWriteRequest(PostReWriteRequestDTO dto, CoordinateVO cdVO, SessionDTO loginData) throws 게시판예외 {
		String strPostId = dto.getPostId();
		int postId = isValidPostId(strPostId);
		
		PostDetailDTO post = postDAO.getPostDetailById(postId);
		// 0. 존재하는 게시글 번호인지.
		if(post == null) throw new 게시판예외(원인.게시글없음);
		
		// 1. 진짜 수정할수있는지. (수정요청한 글번호의 작성자 == 세션 로그인데이터)
		if(!post.getMemId().equals(loginData.getMemId())) throw new 게시판예외(원인.수정삭제권한없음);
		
		// 2. 필수 데이터가 누락되었는지. (제목, 내용, 카테고리 고유번호.)
		if(dto.getPostTitle() == null) throw new 게시판예외(원인.제목안씀);
		if(dto.getContent() == null) throw new 게시판예외(원인.내용안씀);
		if(dto.getCategoryId() == null) throw new 게시판예외(원인.카테고리지정안함);
		  
		// 3. 수정 요청한 글번호의 기존 카테고리가, 새로 입력한 카테고리와 같은 게시판 소속인지.
		int prevBoardId = post.getBoardId();
		int nowBoardId = boardDAO.getBoardInfoByCategoryId(dto.getCategoryId()).getBoardId();
		if(prevBoardId != nowBoardId) throw new 게시판예외(원인.잘못된요청);
		// (게시판 자체를 바꾸는 수정요청은 이상함)
		
		// 4. 좌표가 변경되든 말든 좌표 넣고 그거 심어줌... 이거 리팩토링...
		if(cdVO.getLati() != null && cdVO.getLongi() != null) {
			CommonDAO commonDAO = CommonDAO.getInstance();
			Integer coordId = commonDAO.insertCoordi(cdVO);
			dto.setCoordId(coordId);
		}
		
		// 4. 다 통과 시, 글 히스토리에 글 옮기고, 게시글 수정하며 버전 + 1,
		postDAO.insertPostHistory(postId);
		
		// 5. 결과에 따른 응답 전송.
		return  postDAO.updatePost(dto) > 0;
	}

	/**
	 * 요청한 게시글번호가 숫자인지 & 읽을 수 있는지 확인하고,<br>
	 * 동봉한 로그인데이터로 게시글 삭제 권한을 확인하여 삭제하는 메서드.
	 * @param strPostId 클라이언트가 쿼리스트링으로 요청한 String 형 post_id.
	 * @param loginData 클라이언트가 제공한 로그인데이터.
	 * @throws 게시판예외 없는 게시글이거나, 읽을 수 없거나, 삭제 권한이 없을 경우
	 * @author 송태호
	 */
	public void handleDeleteRequest(String strPostId, SessionDTO loginData) throws 게시판예외 {
		// 1. 유효한 게시글번호인지 확인.
		int postId = isValidPostId(strPostId);
		
		// 2. 게시글 번호가 존재하는지.
		PostDetailDTO post = postDAO.getPostDetailById(postId);
		if(post == null) throw new 게시판예외(원인.게시글없음);
		
		// 3. 게시글이 이미 삭제되진 않았는지.
		if(post.getPostStat().equals(DB코드.게시글_삭제.get())) throw new 게시판예외(원인.이미삭제됨);
		
		// 4. 삭제 권한이 있는지. (삭제요청한 글번호의 작성자 == 세션 로그인데이터)
		if(!post.getMemId().equals(loginData.getMemId())) throw new 게시판예외(원인.수정삭제권한없음);
		
		// 5. 다 통과하면 삭제하고, 삭제 못했으면 원인불명 예외 던지기.
		if(postDAO.deletePost(postId) == 0) throw new 게시판예외(원인.몰루);
	}
	
	/**
	 * 클라이언트가 GET 방식으로 주소창에 입력하거나, POST 방식으로 전달한 게시글번호를<br>
	 * 유효성 검사하고 게시판예외를 던지는 공통 메서드.
	 * @param strPostId 요청받은 String형 게시글번호
	 * @return postId 숫자로 변환한 게시글번호
	 * @throws 게시판예외 요청값이 없거나 숫자로 변환 불가능할 경우
	 * @author 송태호
	 */
	public int isValidPostId(String strPostId) throws 게시판예외 {
		if(strPostId == null || strPostId.isBlank()) {
			throw new 게시판예외(원인.게시글번호입력안함);
		}
		
		try {
			return Integer.parseInt(strPostId);
		} catch(NumberFormatException e) {
			throw new 게시판예외(원인.게시글번호가숫자가아님);
		}
	}
	
	/** 리팩토링필요
	 * @param postId 조회수 증가 요청받은 S게시글번호
	 * @return postId 숫자로 변환한 게시글번호
	 * @throws 게시판예외 요청값이 없거나 숫자로 변환 불가능할 경우
	 * @author 송태호
	 */
	public Integer increaseViewCnt(Integer postId) {
		return postDAO.increaseViewCnt(postId);
	}
	
	/** 리팩토링필요
	 * 좋아요 토글 요청받아 처리하는 메서드.
	 * 
	 * @param strPostId 조회수 증가 요청받은 게시글번호
	 * @param loginData 세션의 로그인데이터	 * 
	 * @return 결과를 String으로 반환 
	 * @throws 게시판예외 요청값이 없거나 숫자로 변환 불가능할 경우
	 * @author 송태호
	 */
	public String toggleLike(String strPostId, SessionDTO loginData) throws 회원예외 {
		int postId = Integer.parseInt(strPostId);
		if(loginData == null) throw new 회원예외(회원예외.회원예외원인.로그인필요);
		String memId = loginData.getMemId();
		
		LikeVO likeVO = new LikeVO(memId, postId);
		boolean liked = postDAO.checkLike(likeVO); // 좋아요버튼 누르기 전의 좋아요 상태
		if(liked) {
			postDAO.deleteLike(likeVO);
			postDAO.toggleLikeCnt(postId, false);
		} else { 
			postDAO.insertLike(likeVO);
			postDAO.toggleLikeCnt(postId, true);
		}
		
		return liked ? "no-like" : "now-like";
	}
	
	public List<ReportCategoryDTO> getAllCategories() {
		return boardDAO.selectAllCategories();
	}

//	/**
//	 * 소식 게시판용 이미지 포함 메서드...
//	 * 
//	 * @param requestDTO
//	 * @return
//	 * @throws 게시판예외
//	 * @author 김주민
//	 */
//	public BoardPageDTO getBoardPageWithImages(BoardPageReqDTO requestDTO) throws 게시판예외 {
//		// 0. DAO 요청용 DTO, Controller 응답용 DTO 각각 생성.
//		PostSearchDTO requestToDAO = new PostSearchDTO(PAGE_SIZE);
//		BoardPageDTO responseToCntl = new BoardPageDTO();
//		
//		// 1. 게시판 이름으로 유효성 검사 통과한 게시판 정보 가져오기.
//		String boardName = requestDTO.getBoardName();
//		GeneralBoardDTO boardDTO = getValidateBoard(boardName);
//		responseToCntl.setGeneralBoardDTO(boardDTO);
//		
//		// 2. 요청한 page 숫자로 변환, 숫자가 아니면 1페이지로 강제 변환 
//		String pageStr = requestDTO.getPageStr();
//		int page = getValidatePage(pageStr);
//		requestToDAO.setPageNo(page);
//		
//		// 3. 게시판 고유번호로 하위 카테고리 정보들 가져오기
//		int boardId = boardDTO.getBoardId();
//		List<GenCategoryVO> categories = boardDAO.getCategoriesByBoardId(boardId);
//		if(categories.size() == 0) throw new 게시판예외(원인.준비중인게시판);
//		boardDTO.setCategories(categories);
//		
//		// 4. 필터링 조건으로 특정 카테고리를 요청했으면 실제로 있는 카테고리인지 확인.
//		String categoryName = requestDTO.getCategoryName();
//		if(categoryName != null && !categoryName.isBlank()) {
//			boolean isSubCategory = false;
//			List<Integer> categoryId = new ArrayList<Integer>();
//			for(GenCategoryVO vo : categories) { // 모든 카테고리에 대해 요청한 카테고리이름이 있는지 확인하고
//				if(vo.getCategoryName().equals(categoryName)) {
//					isSubCategory = true;
//					String currentCategoryName = vo.getCategoryName();
//					responseToCntl.setCurrentCategoryName(currentCategoryName);
//					categoryId.add(vo.getCategoryId());
//				}
//			}
//			if(!isSubCategory) throw new 게시판예외(원인.자식카테고리가아님);
//			else requestToDAO.setCategoryIds(categoryId);
//		} else { // 특정 카테고리 요청한 게 아니면 자식 카테고리 전부
//			List<Integer> categoryIds = new ArrayList<Integer>();
//			for(int i=0; i<categories.size(); i++) categoryIds.add(categories.get(i).getCategoryId());
//			requestToDAO.setCategoryIds(categoryIds);
//		}
//		
//		// 5. 검색어 파라미터를 요청했으면 넣어주기, 타입도 같이.
//		String keyword = requestDTO.getKeyword();
//		if(keyword != null && !keyword.isBlank()) {
//			requestToDAO.setKeyword(keyword);
//			String type = requestDTO.getType();
//			if(type != null && !type.isBlank()) {
//				requestToDAO.setType(type);
//			}	
//		}
//		
//		// 6. 하드코딩된, 페이지당 게시글 8개만큼 요청 후 반환. 리팩토링 필요.
//		List<PostLabelDTO> postList = boardDAO.getPostListBySearchDTO(requestToDAO);
//		
//		// 김주민이 추가.. -소식 게시판 썸네일 때문에 - 이미지 URL 추가하는 부분
//		for(PostLabelDTO post : postList) {
//		    System.out.println("DEBUG: post.getPicBundleId() = " + post.getPicBundleId());
//		    if(post.getPicBundleId() != 0) {
//		        try {
//		            List<PictureVO> pictures = fileDAO.selectImagesByBundle(post.getPicBundleId());
//		            System.out.println("DEBUG: pictures size = " + (pictures != null ? pictures.size() : "null"));
//		            if(pictures != null && pictures.size() > 0) {
//		                // 기존 상세보기와 동일한 URL 사용
//		                int picOrder = pictures.get(0).getPicOrder();
//		                post.setImageUrl("/image/view?picOrder=" + picOrder);  // /dongnesari 빼고!
//		                System.out.println("DEBUG: post.getImageUrl() = " + post.getImageUrl());
//		            }
//		        } catch(Exception e) {
//		            System.out.println("DEBUG: Exception = " + e.getMessage());
//		            post.setImageUrl(null);
//		        }
//		    }
//		}
//		
//		responseToCntl.setPostList(postList);
//		
//		// 7. 페이지네이션 정보
//		int totalPostCount = boardDAO.countPostBySearchDTO(requestToDAO);
//		PaginationDTO paginationDTO = new PaginationDTO(totalPostCount, page, PAGE_SIZE);
//		responseToCntl.setPaginationDTO(paginationDTO);
//		System.err.println("총 " + totalPostCount + "개의 글을 찾았습니다.");
//		
//		return responseToCntl;
//	}
	
}