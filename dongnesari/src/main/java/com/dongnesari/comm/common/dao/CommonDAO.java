package com.dongnesari.comm.common.dao;


import java.util.List;

import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;

import com.dongnesari.comm.common.vo.AddressVO;
import com.dongnesari.comm.common.vo.CoordinateVO;
import com.dongnesari.comm.member.vo.NeighborVO;
import com.dongnesari.comm.pic.vo.PictureVO;
import com.dongnesari.comm.util.MybatisUtil;

public class CommonDAO {
	private SqlSessionFactory ssf; // SqlSessionFactory는 생성자에서 초기화
	private SqlSession ss;         // SqlSession은 메서드 실행 시점에 생성

	private static CommonDAO instance;
	private CommonDAO() {ssf= MybatisUtil.getSqlSessionFactory();}
	public static CommonDAO getInstance() {
		if (instance == null) instance = new CommonDAO();
		return instance;
	}
	
	// 주소 입력 성공하면 주소 저장된 기본키 반환
	// 아니면 0 반환
	public int insertAddress(AddressVO vo) {
		ss = ssf.openSession(true);
		try {
			int result = ss.insert("common.insertAddress", vo);
			if(result > 0) return vo.getAddrId();
			else return result;
		} finally { ss.close(); }
	}
	
	/**
	 * 좌표 생성 요청
	 * @param vo 위도, 경도 들어있는 vo
	 * @return Integer 생성 시 기본키 반환, 실패 시 0 반환
	 * @author 송태호
	 */
	public Integer insertCoordi(CoordinateVO vo) {
		ss = ssf.openSession(true);
		try {
			int result = ss.insert("common.insertCoordi", vo);
			if(result == 1) return vo.getCoordId();
			else return 0;
		} finally { ss.close(); }
	}
	
	/**
	 * 주소 ID로 주소 정보 요청
	 * @param addrId 좌표가 저장된 고유번호
	 * @return AddressVO 해당되는 좌표 테이블의 모든 데이터
	 * @author 송태호
	 */
	public AddressVO getAddrById(int addrId) {
		ss = ssf.openSession(true);
		try {
			return ss.selectOne("common.getAddrById", addrId);
		} finally { ss.close(); }
	}
	
	/**
	 * 좌표 ID로 좌표 정보 요청
	 * @param coordId 좌표가 저장된 고유번호
	 * @return CoordinateVO 해당되는 좌표 테이블의 모든 데이터
	 * @author 송태호
	 */
	public CoordinateVO getCoordiById(int coordId) {
		ss = ssf.openSession(true);
		try {
			return ss.selectOne("common.getCoordiById", coordId);
		} finally { ss.close(); }
	}
	
	// vo에서 addrId 꺼내다가 같은행 district 수정해주는 메서드
	public int updateDistrict(AddressVO vo) {
		ss = ssf.openSession(true);
		try {
			return ss.update("common.updateDistrict", vo);
		} finally { ss.close(); }
	}
	
	public NeighborVO getNeighbor(String memId) {
		ss = ssf.openSession(true);
		try {
			return ss.selectOne("common.getNeighbor", memId);
		} finally { ss.close(); }
	}
	
	public int insertNeighbor(NeighborVO neighbor) {
		ss = ssf.openSession(true);
		try {
			return ss.insert("common.insertNeighbor", neighbor);
		} finally { ss.close(); }
	}
	
	public List<PictureVO> getPictureListByPicBundleId(int picBundleId) {
		ss = ssf.openSession(true);
		try {
			return ss.selectList("common.getPictureListByPicBundleId", picBundleId);
		} finally { ss.close(); }
	}
	
}