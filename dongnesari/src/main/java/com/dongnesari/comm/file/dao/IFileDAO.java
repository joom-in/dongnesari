package com.dongnesari.comm.file.dao;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.dongnesari.comm.file.dto.PicBundleDTO;
import com.dongnesari.comm.file.dto.PictureDTO;
import com.dongnesari.comm.file.dto.PicturePrivateDTO;
import com.dongnesari.comm.pic.vo.PictureVO;

public interface IFileDAO {
	
	//사진 묶음
	public Integer insertPicBundle(PicBundleDTO bundleDTO);
	
	//사진 등록
	public Integer insertPicture(PictureDTO pictureDTO);
	
	public Integer getNextPicBundleId();
	
	public List<PictureVO> selectImagesByBundle(int picBundleId);
	
	// FileDAO.java (혹은 MyBatis Mapper 등)
	public List<String> selectImageUrlsByBundle(int picBundleId);

	// IFileDAO.java 에 추가
	/**
	 * 사진 정보를 DB에 저장하고, 생성된 PK(pic_order)를 원본 DTO에 다시 담아줍니다.
	 * @param pictureDTO 저장할 사진 정보
	 * @return 성공 시 1
	 */
	public Integer insertPictureAndGetOrder(PictureDTO pictureDTO);
	
	// 파일 이진 데이터 (blob) 을 DB에 직접 저장.
	public void insertPrivatePicture(PicturePrivateDTO dto);
	
	/** pic_order에 해당하는 BLOB 데이터를 조회 */
    byte[] selectPicturePrivateBlob(@Param("picOrder") int picOrder) throws Exception;
	
	List<Integer> selectBundleIdsByOwner(@Param("ownerId") String ownerId);
}