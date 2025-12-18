package com.dongnesari.comm.file.service;

import java.util.List;

import com.dongnesari.comm.file.dto.PicBundleDTO;
import com.dongnesari.comm.file.dto.PictureDTO;

import jakarta.servlet.http.HttpServletRequest;

public interface IFileService {
	
	 
	
	 /**
     * 사진 묶음 정보(pic_bundle 테이블) 저장
     * - 하나의 게시글에 여러 장의 사진을 올릴 때, 사진들을 하나의 묶음으로 관리하기 위한 용도
     * - 보통 게시글 작성 전에 시퀀스를 미리 뽑고 이 메서드로 묶음을 생성함
     *
     * @param bundleDTO 사진 묶음 정보 (pic_bundle_id)
     * @return insert 성공 시 1
     */
	public Integer insertPicBundle(PicBundleDTO bundleDTO);
	
	 /**
     * 단일 사진 정보 저장 (picture 테이블)
     * - 실제 업로드된 파일의 경로 및 묶음 ID를 DB에 저장
     *
     * @param pictureDTO 개별 사진의 경로 및 묶음 정보
     * @return insert 성공 시 1
     */
	public Integer insertPicture(PictureDTO pictureDTO);

	 /**
     * pic_bundle_id 시퀀스의 다음 값을 가져옴
     * - 새로운 사진 묶음을 만들기 위해 먼저 시퀀스를 미리 발급받을 때 사용
     *
     * @return 시퀀스 번호 (pic_bundle_id 값)
     */
	public Integer getNextPicBundleId();

	 /**
     * 요청에 포함된 이미지 파일들을 서버에 저장하고,
     * 각 파일 정보를 picture 테이블에 insert함
     *
     * @param request HttpServletRequest (multipart/form-data 포함)
     * @param bundleId 이 파일들이 속할 pic_bundle_id
     * @return 저장된 파일명 리스트 (UUID가 붙은 파일명들)
     * @throws Exception 파일 저장 실패 시 예외 발생
     */
	List<String> uploadFiles(HttpServletRequest request, int bundleId) throws Exception;
	
	// IFileService.java
	List<String> getImageUrlsByBundle(int picBundleId);

    /**
     * 단일 파일을 서버에 저장하고, 저장된 사진의 정보를 담은 DTO를 반환합니다.
     * @param filePart 저장할 파일의 Part 객체
     * @return pic_order가 포함된 PictureDTO 객체
     * @throws Exception 파일 처리 중 오류 발생 시
     */
	 public PictureDTO uploadSingleFile(jakarta.servlet.http.Part filePart, String uploadDirPath) throws Exception;
	 
	 public byte[] getImageDataByPicOrder(int picOrder) throws Exception;
	 
}