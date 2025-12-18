package com.dongnesari.comm.boardSpecific.service;

import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.dongnesari.comm.admin.dto.ReportAnswerDTO;
import com.dongnesari.comm.boardGeneral.dao.PostDAO;
import com.dongnesari.comm.boardGeneral.dao.ReplyDAO;
import com.dongnesari.comm.boardGeneral.dto.PostDetailDTO;
import com.dongnesari.comm.boardGeneral.vo.PostVO;
import com.dongnesari.comm.boardGeneral.vo.ReplyVO;
import com.dongnesari.comm.boardSpecific.dao.BoardSpcDAO;
import com.dongnesari.comm.boardSpecific.dao.QueryDAO;
import com.dongnesari.comm.boardSpecific.dto.ReportDetailDTO;
import com.dongnesari.comm.boardSpecific.dto.ReportLabelResponseDTO;
import com.dongnesari.comm.boardSpecific.vo.QueryVO;
import com.dongnesari.comm.boardSpecific.vo.ReportVO;
import com.dongnesari.comm.common.exception.게시판예외;
import com.dongnesari.comm.common.exception.게시판예외.원인;
import com.dongnesari.comm.common.exception.관리자예외;
import com.dongnesari.comm.common.exception.관리자예외.관리예외원인;
import com.dongnesari.comm.common.exception.댓글예외;
import com.dongnesari.comm.common.exception.댓글예외.댓글예외원인;
import com.dongnesari.comm.common.exception.신고예외;
import com.dongnesari.comm.common.exception.신고예외.신고예외원인;
import com.dongnesari.comm.common.exception.회원예외;
import com.dongnesari.comm.common.exception.회원예외.회원예외원인;
import com.dongnesari.comm.file.dao.FileDAOImpl;
import com.dongnesari.comm.file.dao.IFileDAO;
import com.dongnesari.comm.member.dao.MemberDAO;
import com.dongnesari.comm.member.dto.SessionDTO;
import com.dongnesari.comm.member.vo.MemberVO;
import com.dongnesari.comm.util.하드코딩방지.DB코드;

public class QueryService {
	private static QueryService instance;
	public static QueryService getInstance() {
		if(instance == null) { instance = new QueryService(); }
		logger.info("QueryService 생성됨.");
		return instance;
	}
	
	private static final Logger logger = LogManager.getLogger(QueryService.class);
	private MemberDAO memberDAO = MemberDAO.getInstance();
	private PostDAO postDAO = PostDAO.getInstance();
	private ReplyDAO replyDAO = ReplyDAO.getInstance();
	private QueryDAO queryDAO = QueryDAO.getInstance();
	private IFileDAO fileDAO = FileDAOImpl.getInstance();
	private BoardSpcDAO boardSpcDAO = BoardSpcDAO.getInstance();
	
	/**
	 * 신고하길 원하는 대상에 대한 정보(글/댓글/회원 & 식별번호)를 받아서<br>
	 * 신고 권한이 있는지(로그인했는지), 대상이 존재하는지 확인하고<br>
	 * 오류가 있을 경우 예외로 알려주는 메서드
	 * @throws 회원예외 로그인하지 않았을 때    
	 * @throws 게시판예외 타입이 게시글인데 유효하지 않을 때
	 * @throws 댓글예외 타입이 댓글인데 유효하지 않을 때
	 * @throws 신고예외 타입이 회원인데 유효하지 않을 때, 타입이 unknown일 때
	 * @author 송태호
	 */
	public void isValidReport(ReportVO reportVO, SessionDTO loginData)
			throws 회원예외, 게시판예외, 댓글예외, 신고예외 {
		String targetType = reportVO.getTargetType();
		String targetInfo = reportVO.getTargetInfo();
		
		// 1. 신고 권한이 있는지 확인.
		if (loginData == null) { 
		    throw new 회원예외(회원예외.회원예외원인.로그인필요);
		}
		
		// 2. 신고 대상이 있는지 확인
		// 2-1. 신고 대상이 회원이면 (닉네임 기준임)
		if( targetType.equals(DB코드.회원.get()) ) {
			// 2-1-1. 타겟 정보인 닉네임이 존재하는지 확인.
			MemberVO member = memberDAO.getMemByNickname(targetInfo);
			if(member == null) throw new 신고예외(신고예외원인.신고대상없음);
		// 2-2. 신고 대상이 게시글이면
		} else if( targetType.equals(DB코드.게시글.get()) ) {
			try {
				// 2-2-1. 먼저 String형 targetInfo를 숫자형 게시글 고유번호로 바꿀수있는지 확인하고
				int postId = Integer.parseInt(targetInfo);
				// 2-2-2. 찾아봐서 없거나 이미 삭제되었으면 오류
				PostDetailDTO postDetail = postDAO.getPostDetailById(postId);
				if(postDetail==null) {
					throw new 게시판예외(원인.게시글없음);
				}
				if(postDetail.getPostStat().equals(DB코드.게시글_삭제.get())) {
					throw new 게시판예외(원인.이미삭제됨);
				}
			} catch(NumberFormatException e) {
				throw new 게시판예외(원인.게시글번호가숫자가아님);
			}
		// 2-3. 신고 대상이 댓글이면
		} else if( targetType.equals(DB코드.댓글.get()) ) {
			// 2-3-1. 먼저 String형 targetInfo를 숫자형 댓글 고유번호로 바꿀수있는지 확인하고
			try {
				int replyId = Integer.parseInt(targetInfo);
				// 2-3-2. 찾아봐서 없거나 이미 삭제되었으면 오류
				ReplyVO reply = replyDAO.getReplyById(replyId);
				if(reply == null) {
					throw new 댓글예외(댓글예외원인.댓글없음);
				}
				if(reply.getIsDelete().equals(DB코드.플래그Y.get())) {
					throw new 댓글예외(댓글예외원인.이미삭제됨);
				}
				logger.info(reply.debugString());
			} catch(NumberFormatException e) {
				throw new 댓글예외(댓글예외원인.댓글번호가숫자가아님);
			}
		} else {
			throw new 신고예외(신고예외원인.몰루);
		}
	}
	
	/**
	 * 신고 요청에 대한 유효성검사 후<br>
	 * 클라이언트가 신고 대상을 식별할 값 1가지를 반환하는 메서드  
	 * 
	 * @throws 회원예외 isvalid로 검사한 예외를 던짐     
	 * @author 송태호
	 */
	public String setReportFrom(ReportVO reportVO, SessionDTO loginData)
			throws 회원예외, 게시판예외, 댓글예외, 신고예외 {
		// 1. 신고 대상이 유효한지 확인.
		isValidReport(reportVO, loginData);
		
		String memberCode = DB코드.회원.get();
		String postCode = DB코드.게시글.get();
		String replyCode = DB코드.댓글.get();
		
		// 2. 신고 타입 (회원, 글, 댓글) 을 꺼내서
		String targetType = reportVO.getTargetType();
		
		// 2-1. 회원을 신고하는 경우엔 닉네임 반환
		if (memberCode.equals(targetType)) {
		    return reportVO.getTargetInfo(); // 닉네임
		}
		
		// 2-2. 글을 신고하는 경우엔 글 제목을 반환
		else if (postCode.equals(targetType)) {
		    String strPostId = reportVO.getTargetInfo();
		    int postId = Integer.parseInt(strPostId);
		    PostDetailDTO post = postDAO.getPostDetailById(postId);
		    return post.getPostTitle();
		}
		
		// 2-3. 댓글을 신고하는 경우엔 댓글 내용을 반환
		else if (replyCode.equals(targetType)) {
		    String strReplyId = reportVO.getTargetInfo();
		    int replyId = Integer.parseInt(strReplyId);
		    ReplyVO reply = replyDAO.getReplyById(replyId);
		    return reply.getReplyContent();
		}
		
		// 2-4. 회원, 글, 댓글에 대한 신고가 아니면 예외 처리.
		else {
		    throw new 신고예외(신고예외원인.신고타입불명);
		}
	}
	
	/**
	 * 신고 요청에 대한 유효성검사 후 신고 타입의 질의글을 작성하고<br>
	 * 신고 타입, 신고 정보, 신고 사유를 추가로 기록하는 메서드  
	 * 
	 * @throws 회원예외 isvalid로 검사한 예외를 던짐
	 * @author 송태호
	 */
	public void handleReportRequest(QueryVO queryVO, ReportVO reportVO, SessionDTO loginData) 
			throws 회원예외, 게시판예외, 댓글예외, 신고예외 {
		
		// 1. 먼저 제대로된 신고인지부터 확인하고
		isValidReport(reportVO, loginData);
		
		// 2. 로그인 했는지 확인.
		if(loginData == null) {
			throw new 회원예외(회원예외원인.로그인필요);
		}
		
		// 3. 세션DTO에서 회원고유번호 빼서 넣고 작성.
		queryVO.setMemId(loginData.getMemId());
		
		String targetType = reportVO.getTargetType();
		System.err.println("신고 타입은 " + targetType);
		if(targetType.equals(DB코드.회원.get())) {
			int category_id = boardSpcDAO.getCategoryIdByName("회원");
			queryVO.setCategoryId(category_id);
			System.err.println("찾아낸 카테고리아이디는 " + category_id);
		} else if(targetType.equals(DB코드.게시글.get())) {
			int category_id = boardSpcDAO.getCategoryIdByName("글");
			queryVO.setCategoryId(category_id);
			System.err.println("찾아낸 카테고리아이디는 " + category_id);
		} else if(targetType.equals(DB코드.댓글.get())) {
			int category_id = boardSpcDAO.getCategoryIdByName("댓글");
			queryVO.setCategoryId(category_id);
			System.err.println("찾아낸 카테고리아이디는 " + category_id);
		} else {
			throw new 신고예외(신고예외원인.신고타입불명);
		}
		
		// 4. 기본이 되는 쿼리 테이블에 넣고 기본키를 가져와서
		queryDAO.insertQuery(queryVO);
		int queryId = queryVO.getQueryId(); // 셀렉트키로 만들어낸 키
		
		// 5. 쿼리에 종속된 신고 테이블에도 넣어주면 끝.
		reportVO.setQueryId(queryId);
		queryDAO.insertReport(reportVO);
	}
	
	/**
	 * 로그인 후 내 신고내역 목록 요청  
	 * 
	 * @throws 회원예외 비로그인 시
	 * @author 송태호
	 */
	public List<ReportDetailDTO> handleMyReportRequest(SessionDTO loginData) throws 회원예외 {
		// 1. 로그인했는지 확인
		if (loginData == null) { 
		    throw new 회원예외(회원예외.회원예외원인.로그인필요);
		}
		
		// 2. 로그인 했으면 자신의 신고내역 기본정보 갖고와서
		List<ReportDetailDTO> dtoList = queryDAO.getReportListById(loginData.getMemId());
		
		for(int i=0; i<dtoList.size(); i++) {
			ReportDetailDTO dto = dtoList.get(i);
			
			if(dto.getTargetType().equals("post")) {
				int postId = Integer.parseInt(dto.getTargetInfo());
				PostDetailDTO post = postDAO.getPostDetailById(postId);
				dto.setPostData(post);
			} else if(dto.getTargetType().equals("reply")) {
				int replyId = Integer.parseInt(dto.getTargetInfo());
				ReplyVO reply = replyDAO.getReplyById(replyId);
				dto.setReplyData(reply);
			} else if(dto.getTargetType().equals("member")) {
				String nickname = dto.getTargetInfo();
				MemberVO member = memberDAO.getMemByNickname(nickname);
				dto.setMemberData(member);
			}
		}
		
		return dtoList;
	}
	
	/**
	 * 로그인 후 내 신고 상세내역 요청  
	 * 
	 * @throws 회원예외 비로그인 상태에서 요청할 때
	 * @throws 신고예외 신고번호가 숫자가 아닐 때, 권한 없는 신고상세내역 요청할 떄
	 * @author 송태호
	 */
	public ReportDetailDTO setDetailPage(String strQueryId, SessionDTO loginData) throws 회원예외, 신고예외 {
		// 1. 로그인했는지 확인
		if (loginData == null) { 
			throw new 회원예외(회원예외.회원예외원인.로그인필요);
		}
		
		// 2. QueryId가 숫자로 바뀌는지
		Integer queryId = null;
		try { 
			queryId = Integer.parseInt(strQueryId);
		} catch(NumberFormatException e) {
			throw new 신고예외(신고예외원인.신고번호가숫자가아님);
		}
		
		ReportDetailDTO dto = queryDAO.getReportDetailByQueryId(queryId);
		
		// 3. 본인이 작성한 신고인지 확인
		if( !dto.getMemId().equals( loginData.getMemId() ) ) { 
			throw new 신고예외(신고예외원인.권한없음);
		}
		
		// 4. 내가 작성한 신고였으면 필요한거 넣어주기
		if(dto.getTargetType().equals("post")) {
			int postId = Integer.parseInt(dto.getTargetInfo());
			PostDetailDTO post = postDAO.getPostDetailById(postId);
			dto.setPostData(post);
		} else if(dto.getTargetType().equals("reply")) {
			int replyId = Integer.parseInt(dto.getTargetInfo());
			ReplyVO reply = replyDAO.getReplyById(replyId);
			dto.setReplyData(reply);
		} else if(dto.getTargetType().equals("member")) {
			String nickname = dto.getTargetInfo();
			MemberVO member = memberDAO.getMemByNickname(nickname);
			dto.setMemberData(member);
		}
		
		// 5. 사진파일 넣어주기
		Integer picBunId = dto.getPicBundleId();
		if(picBunId != null) {
			List<String> imgDirs = fileDAO.selectImageUrlsByBundle(picBunId);
			// 리팩토링 필요 : 만약 DB의 picBunId가 삭제되어서 못불러오면 예외처리
			// 아마도 if (imgDirs.size() == 0) throw new 게시판예외(원인.사진삭제됨)
			dto.setImgDirs(imgDirs);
		}
		
		return dto;
	}
	
	/**
	 * 로그인 후 내 신고 삭제 요청  
	 * 
	 * @throws 회원예외 비로그인 시
	 * @throws 신고예외 신고번호가 숫자가 아니거나 삭제 권한이 없을 때
	 * @author 송태호
	 */
	public void handleDeleteRequest(String strQueryId, SessionDTO loginData)
			throws 회원예외, 신고예외 {
		// 1. 로그인했는지 확인
		if (loginData == null) { 
		    throw new 회원예외(회원예외.회원예외원인.로그인필요);
		}
		
		System.err.println(strQueryId);
		
		// 2. QueryId가 숫자로 바뀌는지
		Integer queryId = null;
		try { 
			queryId = Integer.parseInt(strQueryId);
		} catch(NumberFormatException e) {
			throw new 신고예외(신고예외원인.신고번호가숫자가아님);
		}
		
		// 2. 자신의 신고내역 기본정보 갖고와서
		ReportDetailDTO dto = queryDAO.getReportDetailByQueryId(queryId);

		// 3. 본인이 작성한 신고인지 확인
		if( !dto.getMemId().equals( loginData.getMemId() ) ) { 
			throw new 신고예외(신고예외원인.권한없음);
		}
		
		// 4. 다 확인했으면 삭제. 신고-쿼리 순으로 삭제해야 무결성 오류 안 남.
		// 리팩토링 : delete on Cascade로 편하게 할 수도 있을 듯? 
		int result = queryDAO.deleteReportById(queryId);
		if(result == 0) throw new 신고예외(신고예외원인.몰루);
		else {
			result = queryDAO.deleteQueryById(queryId);
			if(result == 0) throw new 신고예외(신고예외원인.몰루);
		}
	}
	
	/**
	 * 관리자의 사이트 전체 신고 목록 요청, 이후 조건 추가
	 * 
	 * @author 송태호
	 */
	public List<ReportLabelResponseDTO> setAdminReportListPage() {
		// 2. 로그인 했으면 자신의 신고내역 기본정보 갖고와서
		List<ReportLabelResponseDTO> labelList = queryDAO.getReportRabelList();
//		logger.info("일단 가져온 리스트는");
//		System.err.println(labelList);
		
		for(int i=0; i<labelList.size(); i++) {
			ReportLabelResponseDTO report = labelList.get(i);
			System.err.println(report.toString());
			if(report.getTargetType().equals(DB코드.게시글.get())) {
				int postId = Integer.parseInt(report.getTargetInfo());
				PostDetailDTO post = postDAO.getPostDetailById(postId);
				report.setReportedMemId(post.getMemId());
				report.setReportedNickname(post.getNickname());
				MemberVO member = memberDAO.getMemByMemId(post.getMemId());
				report.setReportedLoginId(member.getLoginId());
				report.setTargetSummary(post.getPostTitle());
			} else if(report.getTargetType().equals(DB코드.댓글.get())) {
				int replyId = Integer.parseInt(report.getTargetInfo());
				ReplyVO reply = replyDAO.getReplyById(replyId);
				report.setReportedMemId(reply.getMemId());
				MemberVO member = memberDAO.getMemByMemId(reply.getMemId());
				report.setReportedLoginId(member.getLoginId());
				report.setReportedNickname(member.getNickname());
				report.setTargetSummary(reply.getReplyContent());
			} else if(report.getTargetType().equals(DB코드.회원.get())) {
				String nickname = report.getTargetInfo();
				MemberVO member = memberDAO.getMemByNickname(nickname);
				report.setReportedMemId(member.getMemId());
				report.setReportedLoginId(member.getLoginId());
				report.setReportedNickname(nickname);
				report.setTargetSummary(nickname);
			}
		}
		
		return labelList;
	}
	
	
	public void handleReportAnswer(ReportAnswerDTO dto) {
		queryDAO.replyToReport(dto);
		
		if(DB코드.신고반려.get().equals(dto.getAction())) {
			return;
		} else if(DB코드.신고수락.get().equals(dto.getAction())) {
			String type = dto.getTargetType();
			
			if(type.equals(DB코드.게시글.get())) {
				PostVO vo = new PostVO();
				vo.setPostId(Integer.parseInt(dto.getTargetInfo()));
				vo.setPostStat(DB코드.게시글_관리자삭제.get());
				postDAO.changePostStat(vo);
			} else if(type.equals(DB코드.댓글.get())) {
				replyDAO.deleteReplyByIdSoftly(Integer.parseInt(dto.getTargetInfo()));
			} else if(type.equals(DB코드.회원.get())) {
				throw new 관리자예외(관리예외원인.개발중인기능);
			}
		} else {
			throw new 관리자예외(관리예외원인.신고답변행동코드불명);
		}	
	}
}