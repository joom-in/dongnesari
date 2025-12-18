package com.dongnesari.comm.boardGeneral.dao;

import java.util.List;

import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;

import com.dongnesari.comm.boardGeneral.dto.ScrapDTO;
import com.dongnesari.comm.util.MybatisUtil;

public class ScrapDAO {
	
	private static ScrapDAO dao;
	private SqlSessionFactory factory; //db접속을 위한 세션 공장 미리 세팅
	
	public static ScrapDAO getInstance() {
		if (dao == null) dao = new ScrapDAO();
		return dao;
	}
	
	//생성자
	public ScrapDAO() {
		factory =  MybatisUtil.getSqlSessionFactory();
		
	}
	
	/**
	 * 스크랩 추가
	 * @param dto 스크랩 정보를 담은 DTO 객체
	 * @return Integer - 1: 스크랩 추가 성공(1개 행이 삽입됨)
	 *                   0: 스크랩 추가 실패 또는 DB 오류 발생
	 */
	public Integer insertScrap(ScrapDTO dto) {
		try(SqlSession session = factory.openSession()) {
			int res = session.insert("scrap.insertScrap", dto);
			session.commit();
			return res;
		}catch(Exception e) {
			e.printStackTrace();
			return 0;
		}
	}
	
	/**
	 * 게시물 스크랩 취소하는 메서드
	 * @param dto 스크랩 정보를 담은 DTO 객체
	 * @return Integer - 1: 스크랩 취소 성공(1개 행이 삭제됨)
	 *                   0: 스크랩 취소 실패, 삭제할 데이터 없음 또는 DB 오류 발생
	 */
	public Integer deleteScrap(ScrapDTO dto) {
		try(SqlSession session = factory.openSession()) {
			int res = session.delete("scrap.deleteScrap", dto);
			session.commit();
			return res;
		}catch(Exception e) {
			e.printStackTrace();
			return 0;
		}
	}
	
	/**
	 * 스크랩한 모든 게시물의 목록을 조회하는 메서드
	 * 
	 * @param memId 조회하고자 하는 회원 ID
	 * @return List<String> - 해당 회원의 스크랩 목록
	 *                        스크랩한 게시물이 없는 경우 빈 리스트 반환
	 *                        DB 조회 실패시 null 반환
	 */
	public List<ScrapDTO> getMyScrapList(String memId){
		try(SqlSession session = factory.openSession()) {
			return session.selectList("scrap.getMyScrapList", memId);
		}catch(Exception e) {
			e.printStackTrace();
			return null;
		}
	}
	
	/**
	 * 특정 사용자가 특정 게시물을 스크랩했는지 여부를 확인
	 * @param dto 스크랩 정보를 담은 dto 객체
	 * @return boolean - true : 해당 사용자가 스크랩한 상태
	 *                   false : 해당 사용자가 스크랩하지 않은 상태 또는 db조회실패
	 */
	public boolean isScrapped(ScrapDTO dto) {
		try (SqlSession session = factory.openSession()){
			Integer count = session.selectOne("scrap.isScrapped", dto);
			return count != null && count > 0; 
		}catch(Exception e) {
			e.printStackTrace();
			return false;
		}
	}
}
