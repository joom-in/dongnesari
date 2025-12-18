package com.dongnesari.comm.admin.service;

import java.util.List;
import java.util.Map;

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
import com.dongnesari.comm.boardGeneral.dto.PostDetailDTO;
import com.dongnesari.comm.boardGeneral.vo.PostVO;
import com.dongnesari.comm.common.exception.게시판예외;
import com.dongnesari.comm.common.exception.관리자예외;

public interface IAdminService {

	// 전체 관리자 조회
	public List<AdminVO> getAllAdmins();

	// 관리자 상세 조회 (ID로)
	public AdminVO getAdminByLoginId(String admLoginId);

	/**
	 * 관리자 로그인 처리
	 * 
	 * @param dto 로그인 정보
	 * @return 관리자 정보 (성공 시), null (실패 시)
	 */
	public AdminVO adminLogin(AdminLoginDTO dto);

	// 관리자 등록
	public int insertAdmin(AdminVO vo);

	// 관리자 ID 중복 체크
	public String checkLoginId(String loginId);

	// 관리자 삭제
	public int deleteAdmin(String admId);

	// 페이지 네이션 (구현 실패)
	List<AdminVO> getAdminsByPage(Map<String, Integer> map);

	int getAdminCount();

	// 관리자수정
	public int updateAdmin(AdminVO vo);

	// 관리자가 회원 게시글 목록 조회
	List<PostManageDTO> getAllPostsForAdmin();

	// 관리자가 회원 게시글 상세 조회
	PostVO getPostDetail(Integer postId);

	// 관리자가 회원 게시글 상세 조회 안에서 하단부분 미니 글 목록 조회 메서드
	List<PostManageDTO> getMiniPostList(Integer postId);

	/**
	 * 조건에 따른 전체 게시글 수 조회
	 */
	public int getTotalPostCount(Map<String, Object> paramMap);

	/**
	 * 조건 + 페이징 범위에 따른 게시글 목록 조회
	 */
	public List<PostManageDTO> getPagedPostList(Map<String, Object> paramMap);

	// 위 두 메서드의 신고글 버전
	public int getTotalReportPostCount(Map<String, Object> paramMap);

	public List<PostManageDTO> getPagedReportPostList(Map<String, Object> paramMap);

	// 관리자용 게시글 삭제/숨김
	public int adminDeletePost(int postId, String postStat);

	// 회원 조회
	public List<AdminMemberVO> searchMembers(MemberSearchDTO dto);

	// 회원 상세조회
	public AdminMemberVO getMemberDetail(String loginId);

	// 글상세조회 사진용
	List<PictureAdminDTO> selectPictureAdminList(int picBundleId);

	// 공지사항 전체조회
	// List<NoticeVO> getAllNotices();

	/**
	 * 공지사항 전체 조회 (카테고리명, 관리자 이름 포함)
	 * 
	 * @return NoticeDetailDTO 목록
	 */
	List<NoticeListDTO> getAllNotices();

	/**
	 * 공지사항 글 작성
	 * 
	 * @param vo
	 * @return
	 */
	public int insertNotice(NoticeVO vo);

	/**
	 * 공지사항 카테고리 조회
	 * 
	 * @return
	 */
	List<CategoryVO> getNoticeCategories();

	/**
	 * 공지사항 ID로 상세 정보를 조회
	 * 
	 * @param noticeId 조회할 공지사항 ID
	 * @return 조회된 공지사항 DTO
	 */
	NoticeDetailDTO getNoticeDetail(int noticeId);

	/**
	 * 공지사항 ID로 첨부 이미지 목록 조회
	 * 
	 * @param noticeId 조회할 공지 ID
	 * @return PictureAdminDTO 리스트
	 */
	List<PictureAdminDTO> getPicturesByNoticeId(int noticeId);

	/**
	 * 이미지 정보 1건을 picture 테이블에 저장한다.
	 * 
	 * @param vo PictureVO 객체
	 * @return 등록된 행 수
	 */
	public int insertPicture(PictureAdminDTO dto);

	/**
	 * pic_bundle_id로 사용할 시퀀스 번호를 가져온다.
	 * 
	 * @return 새로운 pic_bundle_id
	 */
	public int getNewPicBundleId();

	/**
	 * 공지사항 상태(사용 여부) 변경
	 * 
	 * @param noticeId - 변경할 공지사항 ID
	 * @param isUsing  - 변경할 상태 값 ("Y" 또는 "N")
	 * @return 업데이트된 행 수 (성공: 1, 실패: 0)
	 */
	public int updateNoticeStatus(int noticeId, String isUsing);

	/**
	 * 공지사항 글 수정
	 * 
	 * @param vo
	 * @return
	 */
	int updateNotice(NoticeVO vo);

	/**
	 * 공지사항 글 묶음 삭제
	 * 
	 * @param noticeIds
	 * @return
	 */
	int deleteNotices(List<Integer> noticeIds);

	/**
	 * 공지사항 조건 검색 메서드 추가
	 * 
	 * @param dto
	 * @return
	 */
	List<NoticeListDTO> searchNotices(NoticeSearchDTO dto);

	/**
	 * 조건에 따른 전체 게시글 수 조회
	 */
	public int getTotalNoticeCount(Map<String, Object> paramMap);

	/**
	 * 조건 + 페이징 범위에 따른 게시글 목록 조회
	 */
	public List<NoticeListDTO> getPagedNoticeList(Map<String, Object> paramMap);

	/**
	 * 홈화면 게시글 카테고리별 차트
	 * 
	 * @return
	 */
	public List<Map<String, Object>> getPostCountByCategory();

	/**
	 * 홈화면 새로 가입한 회원 조회
	 * 
	 * @return
	 */
	int getTodayNewMembers();

	/**
	 * 홈 화면 총 회원 수
	 * 
	 * @return
	 */
	int getTotalMembers();

	/**
	 * 홈 화면 새로운 게시글 수
	 * 
	 * @return
	 */
	int getTodayNewPosts();

	/**
	 * 홈 화면 총 게시글 수
	 */
	int getTotalPosts();

	public void switchProgressReqeust(String strPostId, String postStat, String adminReply) throws 관리자예외;

	/**
	 * 홈 화면 오늘의 인기 게시글 탑5
	 * 
	 * @return
	 */
	List<PostSummaryDTO> getTodayTopPosts();

	/**
	 * 홈 화면 관리자 공지 출력
	 * 
	 * @return
	 */

	List<NoticeListDTO> getAdminNotices();
	
	public AdminReportDetailDTO setReportDetailPage(String strReportId) throws 관리자예외;
	
	public PostDetailDTO setDetailPageForAdminReport(int postId) throws 게시판예외;

    // 페이징 회원 목록
    List<AdminMemberVO> getPagedMemberList(MemberSearchDTO vo);

    // 검색된 전체 회원 수
    int getMemberTotalCount(MemberSearchDTO vo);

    /**
     * 미처리 신고 게시글 목록 조회 
     * @return
     */
    List<PostVO> getUnreadReportedPosts();

    
    /**
     * 홈화면 카테고리별 차트
     * @return
     */
    List<Map<String, Object>> getCategoryStats();
    
    
    /**
     * 홈화면 월별가입자 차트
     * @return
     */
    List<Map<String, Object>> getMonthlyJoinStats();
    
    /**
     * 홈 화면 동네별 회원수
     * @return
     */
    List<Map<String, Object>> getMemberDongStats();
}
