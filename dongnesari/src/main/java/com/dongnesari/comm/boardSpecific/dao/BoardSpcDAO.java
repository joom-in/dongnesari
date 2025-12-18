package com.dongnesari.comm.boardSpecific.dao;

import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;

import com.dongnesari.comm.util.MybatisUtil;

public class BoardSpcDAO {
	
	private static BoardSpcDAO dao;
	private SqlSessionFactory factory; //db접속을 위한 세션공장을 미리 세팅
	
	public static BoardSpcDAO getInstance() {
		if(dao == null) dao = new BoardSpcDAO();
		return dao;
	}
	
	//생성자
	public BoardSpcDAO() {
		factory = MybatisUtil.getSqlSessionFactory();
	}
	
	
	public int getCategoryIdByName(String categoryName) {
		try(SqlSession session = factory.openSession()){
			return session.selectOne("board_spc.getCategoryIdByName", categoryName);
		}
	}
}