package com.dongnesari.comm.admin.service;

import java.util.List;
import java.util.Map;
import java.util.Set;

import com.dongnesari.comm.admin.dao.AdminDaoImpl;
import com.dongnesari.comm.admin.dao.IAdminDao;
import com.dongnesari.comm.admin.dto.AdminLoginDTO;
import com.dongnesari.comm.admin.dto.AdminReportDetailDTO;
import com.dongnesari.comm.admin.dto.MemberSearchDTO;
import com.dongnesari.comm.admin.dto.NoticeDetailDTO;
import com.dongnesari.comm.admin.dto.NoticeListDTO;
import com.dongnesari.comm.admin.dto.NoticeSearchDTO;
import com.dongnesari.comm.admin.dto.PictureAdminDTO;
import com.dongnesari.comm.admin.dto.PostManageDTO;
import com.dongnesari.comm.admin.dto.PostSummaryDTO;
import com.dongnesari.comm.admin.vo.AdminMemberVO;
import com.dongnesari.comm.admin.vo.AdminVO;
import com.dongnesari.comm.admin.vo.CategoryVO;
import com.dongnesari.comm.admin.vo.NoticeVO;
import com.dongnesari.comm.boardGeneral.dao.PostDAO;
import com.dongnesari.comm.boardGeneral.dao.ReplyDAO;
import com.dongnesari.comm.boardGeneral.dto.PostDetailDTO;
import com.dongnesari.comm.boardGeneral.dto.ReplyDetailDTO;
import com.dongnesari.comm.boardGeneral.vo.PostVO;
import com.dongnesari.comm.boardSpecific.dao.QueryDAO;
import com.dongnesari.comm.boardSpecific.dto.ReportDetailDTO;
import com.dongnesari.comm.common.dao.CommonDAO;
import com.dongnesari.comm.common.exception.게시판예외;
import com.dongnesari.comm.common.exception.게시판예외.원인;
import com.dongnesari.comm.common.exception.관리자예외;
import com.dongnesari.comm.common.exception.관리자예외.관리예외원인;
import com.dongnesari.comm.common.exception.댓글예외;
import com.dongnesari.comm.common.vo.CoordinateVO;
import com.dongnesari.comm.file.dao.FileDAOImpl;
import com.dongnesari.comm.file.dao.IFileDAO;
import com.dongnesari.comm.member.dao.MemberDAO;
import com.dongnesari.comm.member.dto.UserProfileDTO;
import com.dongnesari.comm.member.vo.MemberVO;
import com.dongnesari.comm.pic.vo.PictureVO;
import com.dongnesari.comm.util.하드코딩방지.DB코드;

public class AdminServiceImpl implements IAdminService{
	
	//싱글톤패턴 -자기자신의 객체 -  controller에서 공유 하여 사용
	private static IAdminService  service;
	
	public static IAdminService  getService() {
		
		if(service == null)  service = new AdminServiceImpl();
		return service;
	}
	
	//dao객체가 필요 
	private IAdminDao  dao;
	private QueryDAO queryDAO = QueryDAO.getInstance();
	private PostDAO postDAO = PostDAO.getInstance();
	private ReplyDAO replyDAO = ReplyDAO.getInstance();
	private CommonDAO commonDAO = CommonDAO.getInstance();
	private IFileDAO fileDAO = FileDAOImpl.getInstance(); 
	
	
	//생성자 
	public AdminServiceImpl() {
		dao = AdminDaoImpl.getDao();
	}
	
	
	/**
	 * 전체 관리자 목록 조회
	 */
	@Override
	public List<AdminVO> getAllAdmins() {
		return dao.getAllAdmins();
	}

	/**
	 * 로그인 ID로 관리자 정보 조회
	 */
	@Override
	public AdminVO getAdminByLoginId(String admLoginId) {
		return dao.getAdminById(admLoginId);
	}

	/**
	 * 관리자 로그인 처리 (ID/PW 확인)
	 */
	@Override
	public AdminVO adminLogin(AdminLoginDTO dto) {
		return dao.adminLogin(dto);
	}

	/**
	 * 새로운 관리자 등록
	 */
	@Override
	public int insertAdmin(AdminVO vo) {
		return dao.insertAdmin(vo);
	}

	/**
	 * 로그인 ID 중복 여부 확인
	 */
	@Override
	public String checkLoginId(String loginId) {
		return dao.checkLoginId(loginId);
	}

	/**
	 * 관리자 삭제 (PK 기준 삭제)
	 */
	@Override
	public int deleteAdmin(String admId) {
		return dao.deleteAdmin(admId);
	}

	/**
	 * 관리자 목록 페이지네이션 처리 (현재 미사용)
	 */
	@Override
	public List<AdminVO> getAdminsByPage(Map<String, Integer> map) {
		return dao.getAdminsByPage(map);
	}

	/**
	 * 관리자 총 인원 수 조회 (페이징에 사용 구현실패)
	 */
	@Override
	public int getAdminCount() {
		return dao.getAdminCount();
	}

	/**
	 * 관리자 정보 수정 (현재 비밀번호만 가능)
	 */
	@Override
	public int updateAdmin(AdminVO vo) {
		return dao.updateAdmin(vo);
	}

	/**
	 * 관리자 전용 - 전체 회원 게시글 목록 조회
	 */
	@Override
	public List<PostManageDTO> getAllPostsForAdmin() {
		return dao.getAllPostsForAdmin();
	}

	/**
	 * 관리자 전용 - 게시글 상세 조회 (postId 기준)
	 */
	@Override
	public PostVO getPostDetail(Integer postId) {
		return dao.getPostDetail(postId);
	}

	/**
	 * 관리자 전용 - 현재 게시글 기준 위/아래 인접 2개씩 미니 게시글 목록 조회
	 */
	@Override
	public List<PostManageDTO> getMiniPostList(Integer postId) {
		return dao.getMiniPostList(postId);
	}
	
	// 페이지네이션을 위한 총 글 수 조회
	@Override
	public int getTotalPostCount(Map<String, Object> paramMap) {
		// 전체 게시글 수 조회
		return dao.getTotalPostCount(paramMap);
	}
	
	// 페이지네이션 된 게시글만 조회
	@Override
	public List<PostManageDTO> getPagedPostList(Map<String, Object> paramMap) {
		// startRow, endRow 포함된 게시글 목록 조회
		return dao.getPagedPostList(paramMap);
	}
	
	// 페이지네이션을 위한 총 신고글글 수 조회
	@Override
	public int getTotalReportPostCount(Map<String, Object> paramMap) {
		// 전체 게시글 수 조회
		return dao.getTotalReportPostCount(paramMap);
	}
	
	// 페이지네이션 된 게시글만 조회
	@Override
	public List<PostManageDTO> getPagedReportPostList(Map<String, Object> paramMap) {
		// startRow, endRow 포함된 게시글 목록 조회
		return dao.getPagedReportPostList(paramMap);
	}
	
	
	


	@Override
	public int adminDeletePost(int postId , String postStat) {
		
		return dao.adminDeletePost(postId, postStat);
	}


	@Override
	public List<AdminMemberVO> searchMembers(MemberSearchDTO dto) {
	
		return dao.searchMembers(dto);
	}


	@Override
	public AdminMemberVO getMemberDetail(String loginId) {
		return dao.getMemberDetail(loginId);
	}


	@Override
	public List<PictureAdminDTO> selectPictureAdminList(int picBundleId) {
		
		return dao.selectPictureAdminList(picBundleId);
	}


	@Override
	public List<NoticeListDTO> getAllNotices() {
		return dao.getAllNotices();
	}




	/*
	@Override
	public List<NoticeVO> getAllNotices() {
		
		return dao.getAllNotices();
	}
	*/
	
	
	// 공지사항 글쓰기
	@Override
	public int insertNotice(NoticeVO vo) {
	        return dao.insertNotice(vo);
	}


	@Override
	public List<CategoryVO> getNoticeCategories() {
		
		return dao.getNoticeCategories();
	}

    /**
     * 공지사항 ID로 상세 정보 조회 요청 처리
     * 
     * @param noticeId 조회할 공지사항 ID
     * @return 상세 정보 DTO
     */
    @Override
    public NoticeDetailDTO getNoticeDetail(int noticeId) {
        return dao.getNoticeDetailById(noticeId);
    }
    
    /**
     * 공지사항 ID로 첨부 이미지 목록 조회
     * @param noticeId 공지사항 ID
     * @return 이미지 목록
     */
	@Override
	public List<PictureAdminDTO> getPicturesByNoticeId(int noticeId) {
		return dao.getPicturesByNoticeId(noticeId);
	}

    /**
     * 이미지 정보를 picture 테이블에 저장한다.
     */
	@Override
	public int insertPicture(PictureAdminDTO dto) {
		return dao.insertPicture(dto);
	}

	 /**
     * 새로운 pic_bundle_id 번호를 시퀀스로부터 조회한다.
     */
	@Override
	public int getNewPicBundleId() {
		return dao.getNewPicBundleId();
	}


	/**
	 * 공지사항 공지 여부
	 */
	@Override
	public int updateNoticeStatus(int noticeId, String isUsing) {
		return dao.updateNoticeStatus(noticeId, isUsing);
	}

	/**
	 * 공지사항 수정
	 */
	@Override
	public int updateNotice(NoticeVO vo) {
		return dao.updateNotice(vo);
	}


	/**
	 * 공지사항 묶음 삭제
	 */
	@Override
	public int deleteNotices(List<Integer> noticeIds) {
		return dao.deleteNotices(noticeIds);
	}


	/**
	 * 공지사항 리스트 검색
	 */
	@Override
	public List<NoticeListDTO> searchNotices(NoticeSearchDTO dto) {
		return dao.searchNotices(dto);
	}


	@Override
	public int getTotalNoticeCount(Map<String, Object> paramMap) {
		return dao.getTotalNoticeCount(paramMap);
	}


	@Override
	public List<NoticeListDTO> getPagedNoticeList(Map<String, Object> paramMap) {
		return dao.getPagedNoticeList(paramMap);
	}


	@Override
	public List<Map<String, Object>> getPostCountByCategory() {
		// TODO Auto-generated method stub
		return dao.getPostCountByCategory();
	}


	@Override
	public int getTodayNewMembers() {
		// TODO Auto-generated method stub
		return dao.getTodayNewMembers();
	}


	@Override
	public int getTotalMembers() {
		// TODO Auto-generated method stub
		return dao.getTotalMembers();
	}


	@Override
	public int getTotalPosts() {
		// TODO Auto-generated method stub
		return dao.getTotalPosts();
	}


	@Override
	public int getTodayNewPosts() {
		// TODO Auto-generated method stub
		return dao.getTodayNewPosts();
	}


	@Override
	public List<PostSummaryDTO> getTodayTopPosts() {
		// TODO Auto-generated method stub
		return dao.getTodayTopPosts();
	}


	@Override
	public List<NoticeListDTO> getAdminNotices() {
		// TODO Auto-generated method stub
		return dao.getAdminNotices();
	}
	
	
    @Override
    public List<AdminMemberVO> getPagedMemberList(MemberSearchDTO vo) {
        return dao.getPagedMemberList(vo);
    }

    @Override
    public int getMemberTotalCount(MemberSearchDTO vo) {
        return dao.getMemberTotalCount(vo);
    }
    
	@Override
	public void switchProgressReqeust(String strPostId, String progress, String adminReply) throws 관리자예외 {
		int postId = 0;
		try {
			postId = Integer.parseInt(strPostId);
		} catch(NumberFormatException e) {
			throw new 관리자예외(관리예외원인.글번호숫자아님);
		}
		
		Set<String> VALID_STATUSES = Set.of("UNREAD", "TRANSFER", "DONE", "REJECT");
		if(!VALID_STATUSES.contains(progress)) {
			throw new 관리자예외(관리예외원인.신고상태코드불명);
		}

		int result = dao.switchReportProgress(postId, progress, adminReply);
		if(result < 1) {
			throw new 관리자예외(관리예외원인.몰루);
		}
		
	}


    /**
     * 미처리 신고 게시글 목록 조회 
     * @return
     */
	@Override
	public List<PostVO> getUnreadReportedPosts() {
		// TODO Auto-generated method stub
		return dao.getUnreadReportedPosts();
	}

	/**
     * 홈화면 카테고리별 차트
     * @return
     */
	@Override
	public List<Map<String, Object>> getCategoryStats() {
		// TODO Auto-generated method stub
		return dao.getCategoryStats();
	}


	@Override
	public List<Map<String, Object>> getMonthlyJoinStats() {
		// TODO Auto-generated method stub
		return dao.getMonthlyJoinStats();
	}


	@Override
	public List<Map<String, Object>> getMemberDongStats() {
		// TODO Auto-generated method stub
		return dao.getMemberDongStats();
	}
	
	
	public AdminReportDetailDTO setReportDetailPage(String strReportId) throws 관리자예외, 게시판예외, 댓글예외 {
		AdminReportDetailDTO result = new AdminReportDetailDTO();
		
		Integer queryId = null;
	    try {
	    	queryId = Integer.parseInt(strReportId);
	    } catch (NumberFormatException e) {
	        throw new 관리자예외(관리예외원인.글번호숫자아님);
	    }

	    ReportDetailDTO report = queryDAO.getReportDetailByQueryId(queryId); // 결과에 넣을 거 1
	    result.setReportDetailDTO(report);
	    
	    if(report == null) throw new 관리자예외(관리예외원인.신고글찾을수없음);
	    
	    String type = report.getTargetType(); // 결과에 넣을거 2
	    String info = report.getTargetInfo();
	    result.setType(type);
	    
	    if(type.equals(DB코드.게시글.get())) { // 결과에 넣을거 3
	    	try {
	    		int postId = Integer.parseInt(info);
	    		PostDetailDTO postDetail = setDetailPageForAdminReport(postId);
	    		result.setPostDetailDTO(postDetail);;
	    	} catch(NumberFormatException e) {
	    		throw new 관리자예외(관리예외원인.글번호숫자아님);
	    	}
	    } else if(type.equals(DB코드.게시글.get())) {
	    	try {
	    		int replyId = Integer.parseInt(info);
	    		int postId = replyDAO.getReplyById(replyId).getPostId();
	    		PostDetailDTO postDetail = setDetailPageForAdminReport(postId);
	    		result.setPostDetailDTO(postDetail);
	    	} catch(NumberFormatException e) {
	    		throw new 관리자예외(관리예외원인.글번호숫자아님);
	    	}
	    } else if(type.equals(DB코드.게시글.get())) {
	    	MemberDAO memberDAO = MemberDAO.getInstance();
    		MemberVO member = memberDAO.getMemByNickname(info);
    		UserProfileDTO userProfile = memberDAO.getUserProfileById(member.getMemId());
	    	result.setUserProfileDTO(userProfile);
	    } else {
	    	throw new 관리자예외(관리예외원인.신고상태코드불명);
	    }
	    
		return result;
	}
	
	public PostDetailDTO setDetailPageForAdminReport(int postId) throws 게시판예외 {
		// 2. 데이터 가져온 후, 추가 데이터 구성. 게시판예외 2종 던짐
		PostDetailDTO dto = postDAO.getPostDetailById(postId);
		if(dto == null) throw new 게시판예외(원인.게시글없음);
		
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
		}
		
		// 2-4. 달릴 댓글 목록 가져와서 추가.
		List<ReplyDetailDTO> replyList = replyDAO.getReplyListByPostId(postId);
		
		dto.setReplyList(replyList);
		
		return dto;
	}
	
}
