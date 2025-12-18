package com.dongnesari.comm.boardGeneral.service;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.dongnesari.comm.boardGeneral.dao.ReplyDAO;
import com.dongnesari.comm.boardGeneral.vo.ReplyVO;
import com.dongnesari.comm.common.exception.게시판예외;
import com.dongnesari.comm.common.exception.댓글예외;
import com.dongnesari.comm.common.exception.댓글예외.댓글예외원인;
import com.dongnesari.comm.common.exception.회원예외;
import com.dongnesari.comm.member.dto.SessionDTO;
import com.dongnesari.comm.util.하드코딩방지.DB코드;

public class ReplyService {
	private static ReplyService instance;
	public static ReplyService getInstance() {
		if(instance == null) {
			instance = new ReplyService();
			logger.info("ReplyService 생성됨.");
		}
		return instance;
	}
	
	private static final Logger logger = LogManager.getLogger(ReplyService.class);
	
	private ReplyDAO replyDAO = ReplyDAO.getInstance();
	
	/**
	 * 요청받은 댓글 내용과 로그인데이터로 댓글 작성하는 메서드.
	 * @param vo 댓글이 달릴 게시글 고유번호, 댓글 내용이 들어있음.
	 * @param loginData 클라이언트의 세션에 들어있던 로그인데이터 
	 * @throws 댓글예외 댓글 작성 실패 시 예외 던짐
	 * @throws 회원예외 비로그인 상태로 댓글 작성 요청 시 예외 던짐  
	 * @author 송태호
	 */
	public void handleInsertRequest(ReplyVO vo, SessionDTO loginData) throws 댓글예외, 회원예외 {
		// 1. 로그인 안 한 상태에서 댓글 작성 요청 시 예외 던짐
		if(loginData == null ) throw new 회원예외(회원예외.회원예외원인.로그인필요);
		
		// 2. 댓글 작성자 정보 삽입
		vo.setMemId(loginData.getMemId());
		
		// 3. dao에 의뢰 후 작성실패시 예외.
		boolean result = replyDAO.insertReply(vo);
		if(!result) throw new 댓글예외(댓글예외원인.댓글작성실패);
		
		boolean handleReplyCount = replyDAO.handleReplyCnt(vo.getPostId(), true) > 0;
		if(handleReplyCount) System.err.println("댓글 수 증가 실패했음...");
	}
	
	/**
	 * 삭제 요청받은 댓글 고유번호와 로그인 데이터로 댓글 삭제요청 처리하는 메서드.
	 * @param strReplyId 클라이언트가 삭제 요청한 댓글(String형)
	 * @param loginData 클라이언트의 세션에 들어있던 로그인데이터 
	 * @throws 댓글예외 댓글이 이미 삭제됐거나, 삭제 권한이 없으면 예외 던짐  
	 * @author 송태호
	 */
	public void handleDeleteRequest(String strReplyId, SessionDTO loginData) throws 댓글예외 {
		// 1. 제대로 요청한 댓글번호인지 확인.
		int replyId = isValidReplyId(strReplyId);
		
		// 2. 삭제 대상인 댓글 가져와보기
		ReplyVO targetReply = replyDAO.getReplyById(replyId);
		if(targetReply == null) {
			throw new 댓글예외(댓글예외원인.댓글없음);
		} else if(targetReply.getIsDelete().equals(DB코드.플래그Y.get())) {
			throw new 댓글예외(댓글예외원인.이미삭제됨);
		}
		
		// 3. 작성자가 삭제할 권한 있는지 확인.
		if(loginData == null || !loginData.getMemId().equals(targetReply.getMemId()))  {
			throw new 댓글예외(댓글예외원인.삭제권한없음); 
		}
		
		// 4. dao에 의뢰 후 삭제상태 변경 실패시 예외.
		boolean result = replyDAO.deleteReplyByIdSoftly(replyId) > 0;
		if(!result) throw new 댓글예외(댓글예외원인.몰루);
		
		// 5. 댓글 수 1 감소시키기. 근데 0보다 낮아지진 않음.
		boolean handleReplyCount = replyDAO.handleReplyCnt(targetReply.getPostId(), false) > 0;
		if(handleReplyCount) System.err.println("댓글 수 증가 실패했음...");
	}
	
	/**
	 * 클라이언트가 전달한 게시글번호를 유효성 검사하고 댓글예외를 던지는 공통 메서드.
	 * @param strReplyId 요청받은 String형 게시글번호
	 * @return postId 숫자로 변환한 게시글번호
	 * @throws 게시판예외 요청값이 없거나 숫자로 변환 불가능할 경우
	 * @author 송태호
	 */
	public int isValidReplyId(String strReplyId) throws 댓글예외 {
		if(strReplyId == null || strReplyId.isBlank()) {
			throw new 댓글예외(댓글예외원인.댓글번호입력안함);
		}
		
		try {
			return Integer.parseInt(strReplyId);
		} catch(NumberFormatException e) {
			throw new 댓글예외(댓글예외원인.댓글번호가숫자가아님);
		}
	}
	
}