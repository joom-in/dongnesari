package com.dongnesari.comm.boardSpecific.dao;

import java.util.List;

import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;

import com.dongnesari.comm.admin.dto.ReportAnswerDTO;
import com.dongnesari.comm.boardSpecific.dto.ReportDetailDTO;
import com.dongnesari.comm.boardSpecific.dto.ReportLabelResponseDTO;
import com.dongnesari.comm.boardSpecific.vo.QueryVO;
import com.dongnesari.comm.boardSpecific.vo.ReportVO;
import com.dongnesari.comm.util.MybatisUtil;

public class QueryDAO {
	
	private static QueryDAO dao;
	private SqlSessionFactory factory; //db접속을 위한 세션공장을 미리 세팅
	
	public static QueryDAO getInstance() {
		if(dao == null) dao = new QueryDAO();
		return dao;
	}
	
	//생성자
	public QueryDAO() {
		factory = MybatisUtil.getSqlSessionFactory();
	}
	
	/**
	 * 질의글 기반 작성. (신고, 문의)<br>
	 * @return int 셀렉트키로 만든 기본키
	 */
	public int insertQuery(QueryVO vo) {
		try(SqlSession session = factory.openSession()){
			int res = session.insert("query.insertQuery", vo);
			session.commit(); // insert는 commit 필요
			if(res > 0) return vo.getQueryId();
			return res;
		}
	}
	
	/**
	 * 질의글 기반 작성(insertQuery) 후 신고글 작성.
	 */
	public int insertReport(ReportVO vo) {
		try(SqlSession session = factory.openSession()){
			int res = session.insert("query.insertReport", vo);
			session.commit(); // insert는 commit 필요
			return res;
		}
	}
	
	/**
	 * 신고글 목록에 띄울 리스트를 주어진 조건에 따라
	 * 페이지네이션을 적용하여 가져오게 될 메서드
	 */
	public List<ReportLabelResponseDTO> getReportRabelList() {
		try(SqlSession session = factory.openSession()){
			return session.selectList("query.getReportRabelList");
		}
	}
	
	
	/**
	 * 모든 신고글 최신순으로 조회
	 */
	public List<ReportDetailDTO> getReportListAll() {
		try(SqlSession session = factory.openSession()){
			return session.selectList("query.getReportListAll");
		}
	}
	
	/**
	 * 회원 고유번호로 그 회원이 작성한 모든 신고글 기본정보 조회
	 */
	public List<ReportDetailDTO> getReportListById(String memId) {
		try(SqlSession session = factory.openSession()){
			return session.selectList("query.getReportListById", memId);
		}
	}
	
	/**
	 * 질의ID로 해당 질의 상세내역 조회
	 */
	public ReportDetailDTO getReportDetailByQueryId(int queryId) {
		try(SqlSession session = factory.openSession()){
			return session.selectOne("query.getReportDetailByQueryId", queryId);
		}
	}
	
	/**
	 * 질의(신고)글 삭제(종속 테이블인 신고부터)
	 */
	public int deleteReportById(int queryId) {
		try(SqlSession session = factory.openSession()){
			int result = session.delete("query.deleteReportById", queryId);
			session.commit(); // delete는 commit 필요
			return result;
		}
	}
	
	/**
	 * 질의글 삭제(종속 테이블 삭제한 후에 실행해야 함)
	 */
	public int deleteQueryById(int queryId) {
		try(SqlSession session = factory.openSession()){
			int result = session.delete("query.deleteQueryById", queryId);
			session.commit(); // delete는 commit 필요
			return result;
		}
	}
	
	public int replyToReport(ReportAnswerDTO dto) {
		try(SqlSession session = factory.openSession()){
			int result = session.update("query.replyToReport", dto);
			session.commit(); // delete는 commit 필요
			return result;
		}
	}
}