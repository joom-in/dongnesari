package com.dongnesari.comm.admin.dao;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.ibatis.exceptions.PersistenceException;
import org.apache.ibatis.session.SqlSession;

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
import com.dongnesari.comm.util.MybatisUtil;

public class AdminDaoImpl implements IAdminDao {
	// 싱글톤패턴 - 자기 자신의 객체 - service에서 공유 해서 사용
	// 싱글톤 패턴 적용: dao 객체를 static으로 하나만 생성
	private static IAdminDao dao;

	// 외부에서 객체를 얻기 위한 정적 메서드 (싱글톤 getter)
	public static IAdminDao getDao() {

		if (dao == null)
			dao = new AdminDaoImpl(); // 최초 1회만 생성

		return dao;
	}

	// 생성자 private으로 막아서 외부에서 new 못하게 함 (싱글톤)
	private AdminDaoImpl() {
	}

	/**
	 * 전체 관리자 조회
	 */
	@Override
	public List<AdminVO> getAllAdmins() {
		SqlSession session = MybatisUtil.getInstance(); // MyBatis 세션 열기
		List<AdminVO> list = null;

		try {

			list = session.selectList("admin.getAllAdmins"); // Mapper의 SQL 실행

		} catch (Exception e) {
			e.printStackTrace();// TODO: handle exception
		} finally {
			if (session != null) {

				session.close();
			}
		}

		return list;
	}

	/**
	 * 관리자 상세 조회 (ID)로
	 */
	@Override
	public AdminVO getAdminById(String admId) {
		AdminVO mv = null;

		try (SqlSession session = MybatisUtil.getInstance();) {

			mv = session.selectOne("admin.getAdminById", admId);

		} catch (PersistenceException ex) {
			ex.printStackTrace();
		}

		return mv;
	}

	/**
	 * 로그인 ID와 PW를 이용해 관리자 정보 조회
	 */
	@Override
	public AdminVO adminLogin(AdminLoginDTO dto) {
		SqlSession session = MybatisUtil.getInstance();

		AdminVO mvo = null;

		try {

			mvo = session.selectOne("admin.adminLogin", dto); // 로그인 쿼리 실행

		} catch (Exception e) {
			e.printStackTrace();// TODO: handle exception
		} finally {
			if (session != null) {

				session.close();
			}
		}

		return mvo;
	}

	/**
	 * 관리자 등록
	 */
	@Override
	public int insertAdmin(AdminVO vo) {
		SqlSession session = MybatisUtil.getInstance();

		int res = 0;

		try {

			res = session.insert("admin.insertAdmin", vo);

		} catch (Exception e) {
			e.printStackTrace();// TODO: handle exception
		} finally {
			if (session != null) {

				session.commit();
				session.close();
			}
		}

		return res;
	}

	/**
	 * 관리자 ID 중복 체크
	 */
	@Override
	public String checkLoginId(String loginId) {
		SqlSession session = MybatisUtil.getInstance();

		String res = null;

		try {

			res = session.selectOne("admin.checkLoginId", loginId); // 해당 ID 존재 여부 확인

		} catch (Exception e) {
			e.printStackTrace();// TODO: handle exception
		} finally {
			if (session != null) {

				session.close();
			}
		}

		return res;
	}

	/**
	 * 관리자 삭제
	 */
	@Override
	public int deleteAdmin(String admId) {
		SqlSession session = MybatisUtil.getInstance();

		int res = 0;

		try {

			res = session.delete("admin.deleteAdmin", admId);

		} catch (Exception e) {
			e.printStackTrace();// TODO: handle exception
		} finally {
			if (session != null) {

				session.commit();
				session.close();
			}
		}

		return res;
	}

	/**
	 * 페이지네이션 (구현실패함)
	 */
	@Override
	public List<AdminVO> getAdminsByPage(Map<String, Integer> map) {
		SqlSession session = MybatisUtil.getInstance();
		List<AdminVO> list = null;
		try {
			list = session.selectList("admin.getAdminsByPage", map);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			session.close();
		}
		return list;
	}

	@Override
	public int getAdminCount() {
		SqlSession session = MybatisUtil.getInstance();
		int cnt = 0;
		try {
			cnt = session.selectOne("admin.getAdminCount");
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			session.close();
		}
		return cnt;
	}

	/**
	 * 관리자 수정(현재는 비밀번호만)
	 */
	@Override
	public int updateAdmin(AdminVO vo) {
		SqlSession session = MybatisUtil.getInstance();
		int res = 0;
		try {
			res = session.update("admin.updateAdmin", vo);
			session.commit();
		} finally {
			session.close();
		}
		return res;
	}

	/**
	 * 관리자가 회원 게시글 조회
	 */
	@Override
	public List<PostManageDTO> getAllPostsForAdmin() {
		SqlSession session = MybatisUtil.getInstance(); // MyBatis 세션 열기
		List<PostManageDTO> list = null;

		try {

			list = session.selectList("postmanage.getAllPostsForAdmin"); // Mapper의 SQL 실행 (namespace="여기 있는거", xml쿼리에서
																			// 실행할 ID)

		} catch (Exception e) {
			e.printStackTrace();// TODO: handle exception
		} finally {
			if (session != null) {

				session.close();
			}
		}

		return list;
	}

	/**
	 * 관리자 전용: 회원 게시글 상세 조회
	 */
	@Override
	public PostVO getPostDetail(Integer postId) {
		PostVO mv = null;

		try (SqlSession session = MybatisUtil.getInstance();) {

			mv = session.selectOne("postmanage.getPostDetail", postId);

		} catch (PersistenceException ex) {
			ex.printStackTrace();
		}

		return mv;
	}

	/**
	 * 관리자 전용: 현재 게시글 기준 위/아래로 2개씩 인접 게시글 목록 조회
	 */
	@Override
	public List<PostManageDTO> getMiniPostList(Integer postId) {
		SqlSession session = MybatisUtil.getInstance();
		List<PostManageDTO> list = null;

		try {

			list = session.selectList("postmanage.getMiniPostList", postId); // Mapper의 SQL 실행 (namespace="여기 있는거",
																				// xml쿼리에서 실행할 ID)

		} catch (Exception e) {
			e.printStackTrace();// TODO: handle exception
		} finally {
			if (session != null) {

				session.close();
			}
		}

		return list;
	}

	// 페이지 네이션
	@Override
	public int getTotalPostCount(Map<String, Object> paramMap) {
		SqlSession session = MybatisUtil.getInstance();
		try {
			return session.selectOne("postmanage.getTotalPostCount", paramMap);
		} finally {
			session.close();
		}
	}

	// 페이지 네이션
	@Override
	public List<PostManageDTO> getPagedPostList(Map<String, Object> paramMap) {
		SqlSession session = MybatisUtil.getInstance();
		try {
			return session.selectList("postmanage.getPagedPostList", paramMap);
		} finally {
			session.close();
		}
	}

	// 페이지 네이션용 글수조회
	@Override
	public int getTotalReportPostCount(Map<String, Object> paramMap) {
		SqlSession session = MybatisUtil.getInstance();
		try {
			return session.selectOne("postmanage.getTotalReportPostCount", paramMap);
		} finally {
			session.close();
		}
	}

	// 페이지 네이션된 신고글 조회
	@Override
	public List<PostManageDTO> getPagedReportPostList(Map<String, Object> paramMap) {
		try (SqlSession session = MybatisUtil.getInstance();) {
			return session.selectList("postmanage.getPagedReportPostList", paramMap);
		}
	}

	// 게시글 삭제
	@Override
	public int adminDeletePost(int postId, String postStat) {
		SqlSession session = MybatisUtil.getInstance();
		int res = 0;
		try {
			Map<String, Object> param = new HashMap<>();
			param.put("postId", postId);
			param.put("postStat", postStat);

			res = session.update("postmanage.adminDeletePost", param);
			session.commit();
		} finally {
			session.close();
		}
		return res;
	}

	// 회원조회
	@Override
	public List<AdminMemberVO> searchMembers(MemberSearchDTO dto) {

		SqlSession session = MybatisUtil.getInstance(); // MyBatis 세션 열기
		List<AdminMemberVO> list = null;

		try {

			list = session.selectList("adminmember.searchMemberList", dto); // Mapper의 SQL 실행

		} catch (Exception e) {
			e.printStackTrace();// TODO: handle exception
		} finally {
			if (session != null) {

				session.close();
			}
		}

		return list;
	}

	// 회원상세조회
	@Override
	public AdminMemberVO getMemberDetail(String loginId) {

		AdminMemberVO mv = null;

		try (SqlSession session = MybatisUtil.getInstance();) {

			mv = session.selectOne("adminmember.getMemberByLoginId", loginId);

		} catch (PersistenceException ex) {
			ex.printStackTrace();
		}

		return mv;
	}

	// 글상세조회용 사진조회
	@Override
	public List<PictureAdminDTO> selectPictureAdminList(int picBundleId) {

		List<PictureAdminDTO> list = null;

		try (SqlSession session = MybatisUtil.getInstance()) {
			list = session.selectList("postmanage.selectPictureAdminList", picBundleId);
		} catch (PersistenceException e) {
			e.printStackTrace();
		}

		return list;
	}

	/**
	 * 공지사항 전체 목록 조회 MyBatis 매퍼 파일의 selectNoticeList 쿼리를 호출한다.
	 */

	/*
	 * @Override public List<NoticeVO> getAllNotices() { SqlSession session =
	 * MybatisUtil.getInstance(); // MyBatis 세션 열기 List<NoticeVO> list = null;
	 * 
	 * try {
	 * 
	 * list = session.selectList("postmanage.getAllNotices"); // Mapper의 SQL 실행
	 * 
	 * } catch (Exception e) { e.printStackTrace();// TODO: handle exception
	 * }finally { if(session != null) {
	 * 
	 * session.close(); } }
	 * 
	 * return list; }
	 */

	/**
	 * 공지사항 전체리스트 조회
	 */
	@Override
	public List<NoticeListDTO> getAllNotices() {
		SqlSession session = MybatisUtil.getInstance();
		List<NoticeListDTO> list = null;

		try {
			list = session.selectList("notice.getAllNotices");
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			if (session != null)

				session.close();
		}

		return list;
	}

	/**
	 * 공지사항 글쓰기 작성
	 */
	@Override
	public int insertNotice(NoticeVO vo) {
		SqlSession session = MybatisUtil.getInstance();
		int result = 0;

		try {
			result = session.insert("notice.insertNotice", vo);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			session.commit();
			session.close();
		}
		return result;
	}
	
	/**
	 * 공지사항 글쓰기 작성 2 이게 진짜임 위에껀 안씀
	 */
	@Override
	public int insertNotice2(NoticeWriteRequestDTO dto) {
		SqlSession session = MybatisUtil.getInstance();
		int result = 0;
		
		try {
			result = session.insert("notice.insertNotice2", dto);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			session.commit();
			session.close();
		}
		return result;
	}

	/**
	 * 카테고리 목록 불러오는 매서드
	 */
	@Override
	public List<CategoryVO> getNoticeCategories() {
		SqlSession session = MybatisUtil.getInstance();
		List<CategoryVO> list = session.selectList("admincategory.getNoticeCategories");
		session.close();
		return list;
	}

	/**
	 * 공지사항 ID로 상세 정보를 조회
	 * 
	 * @param noticeId 조회할 공지사항 ID
	 * @return 조회된 공지사항 DTO
	 */
	@Override
	public NoticeDetailDTO getNoticeDetailById(int noticeId) {
		NoticeDetailDTO mv = null;

		try (SqlSession session = MybatisUtil.getInstance();) {

			mv = session.selectOne("notice.getNoticeDetailById", noticeId);

		} catch (PersistenceException ex) {
			ex.printStackTrace();
		}

		return mv;
	}

	public String sphagetti1(int postId) {
		SqlSession session = MybatisUtil.getInstance();
		String str = session.selectOne("postmanage.sphagetti1", postId);
		session.close();
		return str;
	}

	/**
	 * 공지사항 첨부파일인데 구현못함
	 */
	@Override
	public List<PictureAdminDTO> getPicturesByNoticeId(int noticeId) {
		// MyBatis 세션 객체 얻기
		SqlSession session = MybatisUtil.getInstance();

		List<PictureAdminDTO> pictureList = null;

		try {
			// Mapper 네임스페이스가 "notice"일 경우, 정확히 일치해야 함
			pictureList = session.selectList("notice.getPicturesByNoticeId", noticeId);
		} catch (Exception e) {
			System.err.println("❌ 공지사항 이미지 조회 중 오류 발생:");
			e.printStackTrace();
		} finally {
			// 세션 자원 반납
			if (session != null)
				session.close();
		}

		return pictureList;
	}

	/**
	 * 공지사항 첨부파일인데 구현못함
	 */
	@Override
	public int insertPicture(PictureAdminDTO dto) {
		SqlSession session = MybatisUtil.getInstance();
		int result = 0;

		try {
			result = session.insert("notice.insertPicture", dto);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			session.commit();
			session.close();
		}
		return result;
	}

	/**
	 * 공지사항 첨부파일인데 구현못함
	 */
	@Override
	public int getNewPicBundleId() {
		SqlSession session = MybatisUtil.getInstance();
		int newId = 0;
		try {
			newId = session.selectOne("notice.getNewPicBundleId"); // MyBatis XML에서 정의된 SQL ID
		} finally {
			session.close();
		}
		return newId;
	}

	/**
	 * 공지사항 상태변경
	 */
	@Override
	public int updateNoticeStatus(int noticeId, String isUsing) {

		SqlSession session = MybatisUtil.getInstance();
		int res = 0;
		try {
			Map<String, Object> param = new HashMap<>();
			param.put("noticeId", noticeId);
			param.put("isUsing", isUsing);

			res = session.update("notice.updateNoticeStatus", param);
			session.commit();
		} finally {
			session.close();
		}
		return res;
	}

	/**
	 * 공지사항 수정
	 */
	@Override
	public int updateNotice(NoticeVO vo) {
		SqlSession session = MybatisUtil.getInstance();
		int res = 0;
		try {
			res = session.update("notice.updateNotice", vo);
			session.commit();
		} finally {
			session.close();
		}
		return res;
	}

	/**
	 * 공지사항 묶음 삭제
	 */
	@Override
	public int deleteNotices(List<Integer> noticeIds) {
		SqlSession session = MybatisUtil.getInstance();

		int res = 0;

		try {

			res = session.delete("notice.deleteNotices", noticeIds);

		} catch (Exception e) {
			e.printStackTrace();// TODO: handle exception
		} finally {
			if (session != null) {

				session.commit();
				session.close();
			}
		}

		return res;
	}

	/**
	 * 공지사항 리스트에서 검색
	 */
	@Override
	public List<NoticeListDTO> searchNotices(NoticeSearchDTO dto) {
		SqlSession session = MybatisUtil.getInstance(); // MyBatis 세션 열기
		List<NoticeListDTO> list = null;

		try {

			list = session.selectList("notice.searchNotices", dto); // Mapper의 SQL 실행

		} catch (Exception e) {
			e.printStackTrace();// TODO: handle exception
		} finally {
			if (session != null) {

				session.close();
			}
		}

		return list;
	}

	@Override
	public int getTotalNoticeCount(Map<String, Object> paramMap) {
		SqlSession session = MybatisUtil.getInstance();
		try {
			return session.selectOne("notice.getTotalNoticeCount", paramMap);
		} finally {
			session.close();
		}
	}

	@Override
	public List<NoticeListDTO> getPagedNoticeList(Map<String, Object> paramMap) {
		SqlSession session = MybatisUtil.getInstance();
		try {
			return session.selectList("notice.getPagedNoticeList", paramMap);
		} finally {
			session.close();
		}
	}

	/**
	 * 홈화면 게시글 카테고리별로 차트
	 */
	@Override
	public List<Map<String, Object>> getPostCountByCategory() {
		SqlSession session = MybatisUtil.getInstance();
		try {
			return session.selectList("home.getPostCountByCategory");
		} finally {
			session.close();
		}
	}

	@Override
	public int getTodayNewMembers() {
		SqlSession session = MybatisUtil.getInstance();
		Integer cnt = 0;
		try {
			cnt = session.selectOne("home.getTodayNewMembers");
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			session.close();
		}
		return cnt != null ? cnt : 0;
	}

	@Override
	public int getTotalMembers() {
		SqlSession session = MybatisUtil.getInstance();
		Integer cnt = 0;
		try {
			cnt = session.selectOne("home.getTotalMembers");
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			session.close();
		}
		return cnt != null ? cnt : 0;
	}

	@Override
	public int getTotalPosts() {
		SqlSession session = MybatisUtil.getInstance();
		Integer cnt = 0;
		try {
			cnt = session.selectOne("home.getTotalPosts");
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			session.close();
		}
		return cnt != null ? cnt : 0;
	}

	@Override
	public int getTodayNewPosts() {
		SqlSession session = MybatisUtil.getInstance();
		Integer cnt = 0;
		try {
			cnt = session.selectOne("home.getTodayNewPosts");
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			session.close();
		}
		return cnt != null ? cnt : 0;
	}

	@Override
	public int switchReportProgress(int postId, String progress, String adminReply) {
		try (SqlSession session = MybatisUtil.getSqlSession(true)) {
			Map<String, Object> paramMap = new HashMap<>();
			paramMap.put("postId", postId);
			paramMap.put("progress", progress);
			paramMap.put("adminReply", adminReply);
			return session.update("adminreport.switchReportProgress", paramMap);
		}
	}

	/**
	 * 오늘의 인기 게시글 5개
	 */
	@Override
	public List<PostSummaryDTO> getTodayTopPosts() {
		SqlSession session = MybatisUtil.getInstance(); // MyBatis 세션 열기
		List<PostSummaryDTO> list = null;
		try {
			list = session.selectList("home.getTodayTopPosts"); // Mapper의 SQL 실행
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			if (session != null) {
				session.close();
			}
		}
		return list;
	}

	@Override
	public List<NoticeListDTO> getAdminNotices() {
		SqlSession session = MybatisUtil.getInstance(); // MyBatis 세션 열기
		List<NoticeListDTO> list = null;

		try {

			list = session.selectList("home.getAdminNotices"); // Mapper의 SQL 실행

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			if (session != null) {

				session.close();
			}
		}

		return list;
	}
	 /**
     * 홈 화면 미처리 신고 게시글수
     */
	@Override
	public List<PostVO> getUnreadReportedPosts() {
		SqlSession session = MybatisUtil.getInstance(); // MyBatis 세션 열기
		List<PostVO> list = null;
		try {
			list = session.selectList("home.getUnreadReportedPosts"); // Mapper의 SQL 실행
		} catch (Exception e) {
			e.printStackTrace();// TODO: handle exception
		} finally {
			if (session != null) {
				session.close();
			}
		}
		return list;
	}
	
	
	
	/**
	 * 회원 페이지네이션
	 */
	 @Override
	    public List<AdminMemberVO> getPagedMemberList(MemberSearchDTO vo) {
	        try (SqlSession session = MybatisUtil.getInstance()) {
	            return session.selectList("adminmember.getPagedMemberList", vo);
	        }
	    }

	    @Override
	    public int getMemberTotalCount(MemberSearchDTO vo) {
	        try (SqlSession session = MybatisUtil.getInstance()) {
	            return session.selectOne("adminmember.getMemberTotalCount", vo);
	        }
	    }

	    
	    /**
	     * 카테고리별 게시글 수 차트
	     */
	    @Override
	    public List<Map<String, Object>> getCategoryStats() {
	        try (SqlSession session = MybatisUtil.getInstance()) {
	            return session.selectList("home.getCategoryStats");
	        }
	    }
	    
	    /**
	     * 월별 가입자 수 차트
	     */
	    @Override
	    public List<Map<String, Object>> getMonthlyJoinStats() {
	        try (SqlSession session = MybatisUtil.getInstance()) {
	            return session.selectList("home.getMonthlyJoinStats");
	        }
	    }

		@Override
		public List<Map<String, Object>> getMemberDongStats() {
			try (SqlSession session = MybatisUtil.getInstance()) {
	            return session.selectList("home.getMemberDongStats");
			}
		}
	    
	   
}