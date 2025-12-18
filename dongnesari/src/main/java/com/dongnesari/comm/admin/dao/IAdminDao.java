package com.dongnesari.comm.admin.dao;

import java.util.List;
import java.util.Map;

import com.dongnesari.comm.admin.dto.AdminLoginDTO;
import com.dongnesari.comm.admin.dto.MemberSearchDTO;
import com.dongnesari.comm.admin.dto.NoticeDetailDTO;
import com.dongnesari.comm.admin.dto.NoticeListDTO;
import com.dongnesari.comm.admin.dto.NoticeSearchDTO;
import com.dongnesari.comm.admin.dto.NoticeWriteRequestDTO;
import com.dongnesari.comm.admin.dto.PictureAdminDTO;
import com.dongnesari.comm.admin.dto.PostManageDTO;
import com.dongnesari.comm.admin.dto.PostSummaryDTO;
import com.dongnesari.comm.admin.vo.AdminMemberVO;
import com.dongnesari.comm.admin.vo.AdminVO;
import com.dongnesari.comm.admin.vo.CategoryVO;
import com.dongnesari.comm.admin.vo.NoticeVO;
import com.dongnesari.comm.boardGeneral.vo.PostVO;

public interface IAdminDao {

	/**
	 * 전체 관리자 목록을 조회한다.
	 * 
	 * @return 관리자 목록(List<AdminVO>)
	 */
	public List<AdminVO> getAllAdmins();

	/**
	 * 관리자 상세 정보를 조회한다.
	 * 
	 * @param admId 조회할 관리자 ID (PK)
	 * @return 해당 관리자 정보(AdminVO), 없으면 null
	 */
	public AdminVO getAdminById(String admId);

	/**
	 * 관리자 로그인 정보 조회
	 * 
	 * @param dto 로그인용 ID/PW가 담긴 DTO
	 * @return 로그인 성공 시 관리자 정보, 실패 시 null
	 */
	public AdminVO adminLogin(AdminLoginDTO dto);

	/**
	 * 새로운 관리자를 등록한다.
	 * 
	 * @param vo 등록할 관리자 정보
	 * @return 등록 성공 시 1, 실패 시 0
	 */
	public int insertAdmin(AdminVO vo);

	/**
	 * 로그인 ID 중복 여부를 확인한다.
	 * 
	 * @param loginId 확인할 로그인 ID
	 * @return 중복된 ID이면 해당 ID 반환, 없으면 null
	 */
	public String checkLoginId(String loginId);

	/**
	 * 관리자를 삭제한다.
	 * 
	 * @param admId 삭제할 관리자 ID (PK)
	 * @return 삭제 성공 시 1, 실패 시 0
	 */
	public int deleteAdmin(String admId);

	/**
	 * 관리자 정보를 수정한다. (주로 비밀번호)
	 * 
	 * @param vo 수정할 관리자 정보 (admId 필수)
	 * @return 수정 성공 시 1, 실패 시 0
	 */
	public int updateAdmin(AdminVO vo);

	// -----------------(아직못함 하다 어려워서 멈춤)-------------------

	/**
	 * 관리자 목록을 페이지 단위로 조회한다. (페이징 처리)
	 * 
	 * @param map 페이징 정보(start, end)
	 * @return 해당 페이지에 해당하는 관리자 목록
	 */
	public List<AdminVO> getAdminsByPage(Map<String, Integer> map);

	/**
	 * 전체 관리자 수를 조회한다. (페이징 계산용)
	 * 
	 * @return 관리자 총 인원 수
	 */
	public int getAdminCount();

	/**
	 * 관리자 DAO 인터페이스 내부에 추가할 메서드
	 */

	// 관리자 게시글 목록 조회
	List<PostManageDTO> getAllPostsForAdmin();

	/**
	 * 게시글 상세 조회 (postId로 단건 조회)
	 * 
	 * @param postId 조회할 게시글 ID
	 * @return 게시글 정보가 담긴 PostManageDTO
	 */
	PostVO getPostDetail(Integer postId);

	/**
	 * 현재 게시글 ID를 기준으로 인접한 게시글 5개 조회 (위 2개 + 현재글 + 아래 2개) 사용 예: 게시글 상세 페이지 하단의 미니
	 * 게시글 리스트 출력용
	 * 
	 * @param postId 현재 보고 있는 게시글의 ID
	 * @return 현재 글을 중심으로 한 주변 게시글(PostManageDTO) 리스트
	 */
	List<PostManageDTO> getMiniPostList(Integer postId);

	/**
	 * 조건에 맞는 전체 게시글 수 조회 (페이지네이션용)
	 * 
	 * @param paramMap 검색 조건들(keyword, categoryId, postStat 등)
	 * @return 전체 게시글 수
	 */
	public int getTotalPostCount(Map<String, Object> paramMap);

	/**
	 * 조건과 범위에 맞는 게시글 목록 조회 (페이지네이션용)
	 * 
	 * @param paramMap 검색 조건 + startRow, endRow 포함
	 * @return 게시글 목록
	 */
	public List<PostManageDTO> getPagedPostList(Map<String, Object> paramMap);

	public int getTotalReportPostCount(Map<String, Object> paramMap);

	public List<PostManageDTO> getPagedReportPostList(Map<String, Object> paramMap);

	/**
	 * 게시글 상태를 'ADMDEL'로 변경하여 관리자 삭제 처리함 실제로 삭제하지 않고 상태만 변경함 (소프트 딜리트)
	 * 
	 * @param postId 삭제할 게시글의 ID
	 * @return 업데이트된 행 수 (성공 시 1, 실패 시 0)
	 */
	public int adminDeletePost(int postId, String postStat);

	/*
	 * 회원 검색 기능 검색 조건을 담은 paramMap을 이용해 조건에 맞는 회원 리스트를 반환하는 메서드. member.xml의
	 * searchMemberList 쿼리를 사용함.
	 *
	 * @author 윤성한
	 * 
	 * @param paramMap keyword, searchField, memberType, startDate, endDate가 포함된 Map
	 * 
	 * @return List<AdminMemberVO> 검색 조건을 만족하는 회원 리스트
	 */
	public List<AdminMemberVO> searchMembers(MemberSearchDTO dto);

	public AdminMemberVO getMemberDetail(String loginId);

	/**
	 * 관리자 상세용 사진 목록 조회
	 * 
	 * @param picBundleId 사진묶음 ID
	 * @return PictureAdminDTO 리스트
	 */
	List<PictureAdminDTO> selectPictureAdminList(int picBundleId);

	/**
	 * 공지사항 전체 목록 조회
	 * 
	 * @return 공지사항 리스트
	 */
	// List<NoticeVO> getAllNotices();

	/**
	 * 공지사항 전체 목록 조회 (조건 포함 가능)
	 */
	List<NoticeListDTO> getAllNotices();

	/**
	 * 공지사항 글쓰기
	 * 
	 * @param vo
	 * @return
	 */
	int insertNotice(NoticeVO vo);
	
	// 공지사항 글쓰기 위에껀 구버전임
	public int insertNotice2(NoticeWriteRequestDTO dto);
	

	/**
	 * 공지사항 카테고리 조회
	 * 
	 * @return
	 */
	List<CategoryVO> getNoticeCategories();

	public String sphagetti1(int postId);

	/**
	 * 공지사항 ID로 상세 정보를 조회하는 메서드
	 * 
	 * @param noticeId 조회할 공지사항 ID
	 * @return 해당 ID의 공지사항 상세 정보 DTO
	 */
	NoticeDetailDTO getNoticeDetailById(int noticeId);

	/**
	 * 공지사항 ID로 첨부 이미지 목록 조회
	 * 
	 * @param noticeId 조회할 공지사항 ID
	 * @return 첨부 이미지 목록 (PictureAdminDTO 리스트)
	 */
	List<PictureAdminDTO> getPicturesByNoticeId(int noticeId);

	/**
	 * 새로운 이미지 파일 1건을 picture 테이블에 등록한다.
	 * 
	 * @param vo PictureVO 객체 (파일 경로, 순서, 번들 ID 등)
	 * @return 등록된 행 수
	 */
	int insertPicture(PictureAdminDTO dto);

	/**
	 * 새로운 pic_bundle_id를 위한 시퀀스 번호를 가져온다.
	 * 
	 * @return 새로운 PIC_BUNDLE_ID
	 */
	int getNewPicBundleId();

	/**
	 * 공지사항 상태(사용 여부) 변경
	 * 
	 * @param noticeId - 변경할 공지사항 ID
	 * @param isUsing  - 변경할 상태 값 ("Y" 또는 "N")
	 * @return 업데이트된 행 수 (성공: 1, 실패: 0)
	 */
	int updateNoticeStatus(int noticeId, String isUsing);

	/**
	 * 공지사항 글수정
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

	public int switchReportProgress(int postId, String progress, String adminReply);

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
