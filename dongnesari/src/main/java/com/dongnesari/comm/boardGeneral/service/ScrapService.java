package com.dongnesari.comm.boardGeneral.service;

import java.util.List;

import com.dongnesari.comm.boardGeneral.dao.ScrapDAO;
import com.dongnesari.comm.boardGeneral.dto.ScrapDTO;
import com.dongnesari.comm.common.exception.회원예외;
import com.dongnesari.comm.member.dto.SessionDTO;

public class ScrapService {
	private static ScrapService instance;
	public static ScrapService getInstance() {
		if(instance == null) {
			instance = new ScrapService();
		}
		return instance;
	}
	
	private ScrapDAO dao = ScrapDAO.getInstance();
	
	/**
	 * 스크랩 요청 처리
	 * @param dto 게시글 번호 포함된 ScrapDTO
	 * @param loginData 세션에서 가져온 로그인 정보
	 * @return 성공하면 true, 실패하면 false
	 */
	public boolean handleAddScrap(ScrapDTO dto, SessionDTO loginData) {
		if(loginData == null) return false;
		dto.setMemId(loginData.getMemId());
		
		if(dao.isScrapped(dto)) return false;
		return dao.insertScrap(dto) > 0;
	}
	
	/**
	 * 스크랩 취소 처리
	 * @param dto 게시글 번호가 포함된 ScrapDTO
	 * @param loginData 로그인 세션
	 * @return 성공하면 true
	 */
	public boolean handleRemoveScrap(ScrapDTO dto, SessionDTO loginData) {
		if(loginData == null) return false;
		dto.setMemId(loginData.getMemId());
		
		return dao.deleteScrap(dto) > 0;
	}
	
	/**
	 * 내가 스크랩한 글 목록 조회
	 * @param memId 현재 로그인한 회원 아이디
	 * @return 스크랩 목록
	 */
	public List<ScrapDTO> getMyScrapList(String memId){
		return dao.getMyScrapList(memId);
	}
	
	/**
	 * 특정 게시글글 스크랩 여부
	 * @param dto postId,memId 포함된 ScrapDTO
	 * @return true면 이미 스크랩함
	 */
	public boolean isScrapped(ScrapDTO dto) {
		return dao.isScrapped(dto);
	}
	
	/**
	 * 게시글 스트랩 토글 처리
	 * - 이미 스크랩한 상태면 -> 취소
	 * - 아직 안 했으면 -> 등록
	 * @param dto
	 * @return
	 */
	public boolean toggleScrap(ScrapDTO dto) {
		if(dto.getMemId() == null || dto.getPostId() == null) return false;
		
		if(dao.isScrapped(dto)) {
			dao.deleteScrap(dto);
			return false; // 스크랩 취소
		}else {
			dao.insertScrap(dto);
			return true; //스크랩 성공
		}
	}
}
