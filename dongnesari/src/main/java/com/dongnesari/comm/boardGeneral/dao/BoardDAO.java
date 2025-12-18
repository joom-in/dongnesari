package com.dongnesari.comm.boardGeneral.dao;

import java.util.List;

import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;

import com.dongnesari.comm.boardGeneral.dto.GeneralBoardDTO;
import com.dongnesari.comm.boardGeneral.dto.PostSearchDTO;
import com.dongnesari.comm.boardGeneral.dto.ReportCategoryDTO;
import com.dongnesari.comm.boardGeneral.dto.response.PostLabelDTO;
import com.dongnesari.comm.boardGeneral.dto.spaghetti.ReportPostLabelDTO;
import com.dongnesari.comm.boardGeneral.vo.GenCategoryVO;
import com.dongnesari.comm.boardGeneral.vo.ReportPostVO;
import com.dongnesari.comm.util.MybatisUtil;

public class BoardDAO {
	private SqlSessionFactory ssf; // SqlSessionFactory는 생성자에서 초기화
	private SqlSession ss;         // SqlSession은 메서드 실행 시점에 생성

	private static BoardDAO instance;
	private BoardDAO() {ssf= MybatisUtil.getSqlSessionFactory();}
	public static BoardDAO getInstance() {
		if (instance == null) instance = new BoardDAO();
		return instance;
	}
	
	/** 
	 * General_Board 테이블에서 게시판 고유번호로 이름을 가져오는 메서드.
	 * @author 송태호
	 * @param boardId 게시판 고유번호
	 * @return GeneralBoardDTO 게시판 고유번호, 이름
	 */
	public GeneralBoardDTO getBoardInfoById(int boardId) {
		ss = ssf.openSession(true);
		try {
			return ss.selectOne("board.getBoardInfoById", boardId);
		} finally { ss.close(); }
	}
	
	public GeneralBoardDTO getBoardInfoByCategoryId(int categoryId) {
		ss = ssf.openSession(true);
		try {
			return ss.selectOne("board.getBoardInfoByCategoryId", categoryId);
		} finally { ss.close(); }
	}
	
	/** 
	 * General_Board 테이블에서 게시판 이름과 맞는 게시판 고유번호, 이름을 가져오는 메서드.
	 * @author 송태호
	 * @param boardName 게시판 이름
	 * @return GeneralBoardDTO 기본키와 게시판 이름이 들어있음 
	 * @throws DB 연결이 안되어있으면 에러 던질듯?
	 */
	public GeneralBoardDTO getBoardInfoByName(String boardName) {
		ss = ssf.openSession(true);
		try {
			return ss.selectOne("board.getBoardInfoByName", boardName);
		} finally { ss.close(); }
	}
	
	/**
	 * Gen_Category 테이블에서 게시판 고유번호에 속하는 카테고리들을 가져오는 메서드.
	 * @author 송태호
	 * @param boardId 게시판 고유번호
	 * @return List<GenCategoryVO> 카테고리 고유번호, 이름과 부모게시판 고유번호가 들어있는 VO들의 리스트. 
	 * @throws DB 연결이 안되어있으면 에러 던질듯?
	 */
	public List<GenCategoryVO> getCategoriesByBoardId(int boardId) {
		ss = ssf.openSession(true);
		try {
			return ss.selectList("board.getCategoriesByBoardId", boardId);
		} finally { ss.close(); }
	}
	
	public List<PostLabelDTO> getPostListBySearchDTO(PostSearchDTO searchDTO) {
		ss = ssf.openSession(true);
		try {
			System.out.println("type: " + searchDTO.getType());
			System.out.println("keyword: " + searchDTO.getKeyword());
			return ss.selectList("board.getPostListBySearchDTO", searchDTO);
		} finally { ss.close(); }
	}
	
	public int countPostBySearchDTO(PostSearchDTO searchDTO) {
		try(SqlSession ss = ssf.openSession(true)) {
			return ss.selectOne("board.countPostBySearchDTO", searchDTO);
		}
	}
	
	// 리팩토링 : 스파게티 파스타 라면
	public List<ReportPostLabelDTO> getReportPostListBySearchDTO(PostSearchDTO searchDTO) {
		ss = ssf.openSession(true);
		try {
			return ss.selectList("board.getReportPostListBySearchDTO", searchDTO);
		} finally { ss.close(); }
	}
	
	// 신고 카테고리들 가져오는거
	public List<ReportCategoryDTO> selectAllCategories() {
		ss = ssf.openSession(true);
		try {
			return ss.selectList("board_report.selectAllCategories");
		} finally { ss.close(); }
	}
	
	// 게시글 따까리인 게시글_신고 테이블 가져오괴
	public ReportPostVO getReportPostByPostId(int postId) {
		ss = ssf.openSession(true);
		try {
			return ss.selectOne("board_report.getReportPostByPostId", postId);
		} finally { ss.close(); }
	}
	
}