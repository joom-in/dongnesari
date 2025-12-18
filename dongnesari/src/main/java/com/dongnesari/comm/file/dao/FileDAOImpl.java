package com.dongnesari.comm.file.dao;

import java.util.List;
import java.util.stream.Collectors;

import org.apache.ibatis.session.SqlSession;

import com.dongnesari.comm.file.dto.PicBundleDTO;
import com.dongnesari.comm.file.dto.PictureDTO;
import com.dongnesari.comm.file.dto.PicturePrivateDTO;
import com.dongnesari.comm.pic.vo.PictureVO;
import com.dongnesari.comm.util.MybatisUtil;

public class FileDAOImpl implements IFileDAO{
	
	private static IFileDAO instance;
	
	public static IFileDAO getInstance() {
		if(instance == null) instance = new FileDAOImpl();
		return instance;
	}
	
	public FileDAOImpl() {}

	/**
	 * 사진 묶음(PicBundle) 메서드
	 * 
	 * @return insert된 행 수 (성공 시 1, 실패 0)
	 */
	@Override
	public Integer insertPicBundle(PicBundleDTO bundleDTO) {
		SqlSession session = MybatisUtil.getSqlSessionFactory().openSession();
		int cnt = 0;
		try {
			cnt = session.insert("file.insertPicBundle", bundleDTO); //실제 insert 실행
			session.commit(); //성공 시 커밋
		}catch(Exception e) {
			e.printStackTrace();
			session.rollback(); //실패 시 롤백
		}finally {
			session.close(); //무조건 닫기
		}
		return cnt; //성공 여부(건수) 반환
	}

	/**
	 * 단일 사진 메서드
	 */
	@Override
	public Integer insertPicture(PictureDTO pictureDTO) {
		SqlSession session = MybatisUtil.getSqlSessionFactory().openSession();
		int cnt = 0;
		try {
			cnt = session.insert("file.insertPicture", pictureDTO);
			session.commit(); //성공 시 커밋
		}catch(Exception e) {
			e.printStackTrace();
			session.rollback(); //실패 시 롤백
		}finally {
			session.close();
		}
		return cnt;
	}


	/**
	 * 다음 pic_bundle_id 시퀀스 번호를 받아오는 역할
	 */
	@Override
	public Integer getNextPicBundleId() {
		SqlSession session = MybatisUtil.getInstance();
	    int id = 0; //시퀀스 값을 저장할 변수선언
	    try {
	        id = session.selectOne("file.selectPicBundleSeqNextval");
	    } finally {
	        session.close();
	    }
	    return id;
	}
	
	@Override
	public List<PictureVO> selectImagesByBundle(int picBundleId) {
		try (SqlSession session = MybatisUtil.getInstance()) {
			return session.selectList("pic.selectImagesByBundle", picBundleId);
		}
	}
	
	
	// FileDAO.java (혹은 MyBatis Mapper 등)
	public List<String> selectImageUrlsByBundle(int picBundleId) {
		SqlSession session = MybatisUtil.getInstance();
	    try {
	    	// DB에서 select로 가져옴
		    List<String> fileNames = session.selectList("file.selectPicturesByBundleId", picBundleId); 

		    // 저장된 파일명을 URL로 변환
		    return fileNames.stream()
		        .map(name -> "/dongnesari" + name)  // 실제 서버 경로에 맞게 수정
		        .collect(Collectors.toList());
	    } finally {
	        session.close();
	    }
	}
	
	// FileDAOImpl.java 에 추가
	@Override
	public Integer insertPictureAndGetOrder(PictureDTO pictureDTO) {
	    SqlSession session = MybatisUtil.getSqlSessionFactory().openSession(); // 세션 열기
	    Integer picOrder = null; // 반환할 picOrder 값을 저장할 변수
	    try {
	        // 이전에 논의했던 'pic' 네임스페이스를 사용합니다.
	        // insert 메소드는 성공한 레코드 수를 반환하지만,
	        // useGeneratedKeys와 keyProperty 설정을 통해 pictureDTO 객체에 picOrder 값이 채워질 것입니다.
	        session.insert("pic.insertPictureAndGetOrder", pictureDTO);
	        session.commit(); // 성공 시 커밋

	        // picOrder는 insert 호출 후 pictureDTO 객체에 설정된 값을 가져옵니다.
	        picOrder = pictureDTO.getPicOrder();
	    } catch (Exception e) {
	        e.printStackTrace();
	        session.rollback(); // 실패 시 롤백
	    } finally {
	        session.close(); // 세션 닫기
	    }
	    return picOrder; // picOrder 반환
	}
	
	@Override
	public void insertPrivatePicture(PicturePrivateDTO dto) {
	    try (SqlSession session = MybatisUtil.getSqlSessionFactory().openSession()) {
	        session.insert("pic.insertPrivatePicture", dto);
	        session.commit();
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
	
	@Override
	public byte[] selectPicturePrivateBlob(int picOrder) throws Exception {
	    try (SqlSession session = MybatisUtil.getSqlSessionFactory().openSession()) {
	        Object result = session.selectOne("pic.selectPicturePrivateBlob", picOrder);
	        
	        if (result instanceof byte[]) {
	            return (byte[]) result;
	        } else if (result instanceof Byte[]) {
	            Byte[] wrapperArray = (Byte[]) result;
	            byte[] primitiveArray = new byte[wrapperArray.length];
	            for (int i = 0; i < wrapperArray.length; i++) {
	                primitiveArray[i] = wrapperArray[i]; // null check 필요 시 추가
	            }
	            return primitiveArray;
	        } else {
	            throw new IllegalStateException("Unknown BLOB type returned: " + result.getClass());
	        }
	    }
	}

	@Override
	public List<Integer> selectBundleIdsByOwner(String ownerId) {
		// TODO Auto-generated method stub
		return null;
	}
	
	
}