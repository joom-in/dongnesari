package com.dongnesari.comm.boardGeneral.dao;


import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;

import com.dongnesari.comm.boardGeneral.dto.ReplyDetailDTO;
import com.dongnesari.comm.boardGeneral.vo.ReplyVO;
import com.dongnesari.comm.util.MybatisUtil;

public class ReplyDAO {
	private SqlSessionFactory ssf; // SqlSessionFactory는 생성자에서 초기화
	private SqlSession ss;         // SqlSession은 메서드 실행 시점에 생성

	private static ReplyDAO instance;
	private ReplyDAO() {ssf= MybatisUtil.getSqlSessionFactory();}
	public static ReplyDAO getInstance() {
		if (instance == null) instance = new ReplyDAO();
		return instance;
	}
	
	/**
	 * 댓글 작성 요청
	 * @param 
	 * @return boolean 
	 * @author 윤현준, 송태호
	 */
	public boolean insertReply(ReplyVO vo) {
		ss = ssf.openSession(true);
		try {
			int result = ss.insert("reply.insertReply", vo);
			return result == 1;
		} finally { ss.close(); }
	}
	
	/**
	 * 댓글 작성/삭제 시 댓글 수 증감시키기
	 */
	public int handleReplyCnt(int postId, boolean plus) {
	    try (SqlSession session = ssf.openSession()) {
	        Map<String, Object> param = new HashMap<>();
	        param.put("postId", postId);
	        param.put("plus", plus);

	        int res = session.update("reply.handleReplyCnt", param);

	        if (res == 0) {
	            session.insert("post.insertPostStat", postId);
	            res = session.update("reply.handleReplyCnt", param);
	        }

	        session.commit();
	        return res;
	    }
	}
	
	/**
	 * 댓글 고유번호로 댓글 정보 요청
	 * @param replyId 댓글 고유번호
	 * @return ReplyVO 찾았으면 댓글 정보, 없었으면 null 
	 * @author 송태호
	 */
	public ReplyVO getReplyById(int replyId) {
		ss = ssf.openSession(true);
		try {
			return ss.selectOne("reply.getReplyById", replyId); 
		} finally { ss.close(); }
	}
	
	/**
	 * 게시글 고유번호로 특정 게시글에 달린 댓글 리스트 요청
	 * @param postId 댓글을 확인하고 싶은 게시글 번호
	 * @return List 게시글에 달린 댓글 리스트(DTO)  
	 * @author 송태호
	 */
	public List<ReplyDetailDTO> getReplyListByPostId(int postId) {
		ss = ssf.openSession(true);
		try {
			return ss.selectList("reply.getReplyListByPostId", postId);
		} finally { ss.close(); }
	}
	
	public int deleteReplyByIdSoftly(int replyId) {
		ss = ssf.openSession(true);
		try {
			return ss.update("reply.deleteReplyByIdSoftly", replyId);
		} finally { ss.close(); }
	}
}