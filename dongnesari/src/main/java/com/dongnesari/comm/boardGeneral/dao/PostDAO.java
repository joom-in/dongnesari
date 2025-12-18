package com.dongnesari.comm.boardGeneral.dao;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;

import com.dongnesari.comm.admin.dto.NoticeWriteRequestDTO;
import com.dongnesari.comm.admin.vo.NoticeVO;
import com.dongnesari.comm.boardGeneral.dto.PostDetailDTO;
import com.dongnesari.comm.boardGeneral.dto.PostReWriteRequestDTO;
import com.dongnesari.comm.boardGeneral.vo.LikeVO;
import com.dongnesari.comm.boardGeneral.vo.PostStatVO;
import com.dongnesari.comm.boardGeneral.vo.PostVO;
import com.dongnesari.comm.util.MybatisUtil;

public class PostDAO {
	
	private static PostDAO dao;
	private SqlSessionFactory factory; //db접속을 위한 세션공장을 미리 세팅
	
	public static PostDAO getInstance() {
		if(dao == null) dao = new PostDAO();
		return dao;
	}
	
	//생성자
	public PostDAO() {
		factory = MybatisUtil.getSqlSessionFactory();
	}
	
	/**
	 * 글 작성하고 성공하면 글 번호 반환, 실패하면 0 반환
	 */
	public Integer insertPost(PostVO vo) {
		try(SqlSession session = factory.openSession()){
			int res = session.insert("post.insertPost", vo);
			session.commit(); // insert는 commit 필요
			if(res>0) return vo.getPostId();
			else return res;
		} catch(Exception ex) {
			ex.printStackTrace();
			return 0;
		}
	}
	
	/**
	 * 어떤 게시글에 대해 관련된 모든 데이터를 가져오는 메서드<br>
	 * 글 상세보기에 필요한 "사용자가 작성자인지", "사용자가 좋아요 눌렀는지",<br>
	 * "사용자가 스크랩 했는지", 여러개 있을 수 있는 "이미지 경로들"은<br>
	 * 직접 넣어주어야 함.
	 * @param postId 원하는 게시글의 번호
	 * @return PostDetailDTO 참조한 외래키의 컬럼까지 최대한 다 가져와서 넣음
	 * @author 송태호
	 */
	public PostDetailDTO getPostDetailById(Integer postId) {
		try(SqlSession session = factory.openSession()){
			return session.selectOne("post.getPostDetailById", postId);
		}
	}
	
	public NoticeWriteRequestDTO getNoticeByNoticeId(int noticeId) {
		try(SqlSession session = factory.openSession()){
			return session.selectOne("post.getNoticeByNoticeId", noticeId);
		}
	}
	
	public List<NoticeVO> getNoticesByBoardId(int boardId) {
		try(SqlSession session = factory.openSession()){
			return session.selectList("post.getNoticesByBoardId", boardId);
		}
	}
	
	
	public PostStatVO getPostStatByPostId(Integer postId) {
		try(SqlSession session = factory.openSession()){
			return session.selectOne("post.getPostStatByPostId", postId);
		} catch(Exception ex) {
			ex.printStackTrace();
			return null;
		}
	}
	
	/**
	 * 글 리스트 조회
	 */
	public List<PostVO> getAllPosts() {
		try(SqlSession session = factory.openSession()){
			return session.selectList("post.getAllPosts");
		} catch(Exception ex) {
			ex.printStackTrace();
			return new ArrayList<>(); // 예외 발생시 빈 리스트 반환
		}
	}

	/**
	 * 글 삭제
	 */
	public Integer deletePost(Integer postId) {
		try(SqlSession session = factory.openSession()){
			int res = session.delete("post.deletePost",postId);
			session.commit();
			return res;
		}catch(Exception ex) {
			ex.printStackTrace();
		}
		return 0;
	}
	
	/**
	 * 글 상태 변경
	 */
	public Integer changePostStat(PostVO vo) {
		try(SqlSession session = factory.openSession()) {
			int res = session.update("post.changePostStat", vo);
			session.commit();
			return res;
		}
	}

	/**
	 * 글 수정
	 */
	public Integer updatePost(PostReWriteRequestDTO dto) {
		try(SqlSession session = factory.openSession()) {
			int res = session.update("post.updatePost", dto);
			session.commit();
			return res;
		}catch(Exception ex) {
			ex.printStackTrace();
		}
		return 0;
	}

	/**
	 * 수정 시 이전 데이터 백업
	 */
	public void insertPostHistory(Integer postId) {
		try(SqlSession session = factory.openSession()) {
			session.update("post.insertPostHistory", postId);
			session.commit();
		}catch(Exception ex) {
			ex.printStackTrace();
		}
	}

	/**
	 * 조회수 수 카운트
	 */
	public Integer increaseViewCnt(Integer postId) {
		try (SqlSession session = factory.openSession()){
			//조회수 증가
			Integer res = session.update("post.increaseViewCnt", postId);
			
			//post_stat값이 없다는 뜻
			if(res == 0) {
				//post_stat생성
				session.insert("post.insertPostStat", postId);
				//다시 조회수 증가
				res = session.update("post.increaseViewCnt", postId);
			}
			session.commit(); //insert,update,delete등은 꼭 commit해주기..
			return res;
			
		}catch(Exception ex) {
			ex.printStackTrace();
		}
		return 0;
	}

	/**
	 * post_stat초기값 넣기
	 */
	public void insertPostStat(Integer postId) {
		try (SqlSession session = factory.openSession()){
			session.insert("post.insertPostStat", postId);
			session.commit();
		}catch(Exception ex) {
			ex.printStackTrace();
		}
	}
	
	public void insertReportData(int postId, String rptCategoryId) {
	    try (SqlSession session = factory.openSession()) {
	        Map<String, Object> paramMap = new HashMap<>();
	        paramMap.put("postId", postId);
	        paramMap.put("rptCategoryId", rptCategoryId);

	        session.insert("post.insertReportData", paramMap);
	        session.commit();
	    } catch (Exception ex) {
	        ex.printStackTrace();
	    }
	}
	
    // --- 좋아요 관련 메서드 추가 START ---
    
    public boolean checkLike(LikeVO likeVO) {
        try (SqlSession session = factory.openSession()) {
            Integer count = session.selectOne("postLike.checkLike", likeVO);
            return count != null && count > 0;
        } catch (Exception ex) {
            ex.printStackTrace();
            return false;
        }
    }

    public int insertLike(LikeVO likeVO) {
        try (SqlSession session = factory.openSession()) {
            int res = session.insert("postLike.insertLike", likeVO);
            session.commit();
            return res;
        } catch (Exception ex) {
            ex.printStackTrace();
            return 0;
        }
    }

    public int deleteLike(LikeVO likeVO) {
        try (SqlSession session = factory.openSession()) {
            int res = session.delete("postLike.deleteLike", likeVO);
            session.commit();
            return res;
        } catch (Exception ex) {
            ex.printStackTrace();
            return 0;
        }
    }
    
    public boolean toggleLikeCnt(int postId, boolean isPlus) {
    	try (SqlSession session = factory.openSession()) {
    		Map<String, Object> paramMap = new HashMap<>();
            paramMap.put("postId", postId);
            paramMap.put("delta", isPlus ? 1 : -1);  // 증감량
            
            int res = session.update("postLike.toggleLikeCnt", paramMap);
            session.commit();
            return res > 0;
        } catch (Exception ex) {
            ex.printStackTrace();
            return false;
        }
    }
    
    // --- 게시글 수 카운트 (특정 회원의 게시물 수) ---
    /**
     * 특정 회원의 게시물 총 개수를 조회합니다.
     * @author 윤현준
     * @param memId 회원 고유 ID
     * @return 해당 회원의 게시물 총 개수
     */
    public int getPostCountByMemId(String memId) { // <<< 새로 추가되는 메서드
        try (SqlSession session = factory.openSession()) {
            Integer count = session.selectOne("post.countPostsByMemId", memId);
            return count != null ? count : 0;
        } catch (Exception ex) {
            ex.printStackTrace();
            return 0;
        }
    }

    // --- 특정 회원의 게시글 목록 조회 (썸네일 정보 포함) ---
    /**
     * 특정 회원의 게시글 목록과 썸네일 정보(picBundleId)를 조회합니다.
     * @author 윤현준
     * @param memId 회원 고유 ID
     * @return 해당 회원의 PostVO 리스트
     */
    public List<PostVO> getPostsByMemId(String memId) { // <<< 새로 추가되는 메서드
        try (SqlSession session = factory.openSession()) {
            return session.selectList("post.selectPostsByMemId", memId);
        } catch (Exception ex) {
            ex.printStackTrace();
            return new ArrayList<>();
        }
    }
}