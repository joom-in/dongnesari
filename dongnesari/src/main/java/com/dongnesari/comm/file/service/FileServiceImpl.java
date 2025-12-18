package com.dongnesari.comm.file.service;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import com.dongnesari.comm.file.dao.FileDAOImpl;
import com.dongnesari.comm.file.dao.IFileDAO;
import com.dongnesari.comm.file.dto.PicBundleDTO;
import com.dongnesari.comm.file.dto.PictureDTO;
import com.dongnesari.comm.file.dto.PicturePrivateDTO;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.Part;

public class FileServiceImpl implements IFileService{
	
	
	private static IFileService instance;
	
	public static IFileService getInstance() {
		if(instance == null) instance = new FileServiceImpl();
		return instance;
	}
	
	private IFileDAO fileDao;
	
	// 외부에서 객체 못 만들게 생성자 private
	private FileServiceImpl() {
		fileDao = FileDAOImpl.getInstance();
	}

	/**
	 * 사진 묶음 정보(pic_bundle 테이블) 저장
	 * - 하나의 게시글에 여러 장의 사진을 올릴 때, 사진들을 하나의 묶음으로 관리하기 위한 용도
	 * - 보통 게시글 작성 전에 시퀀스를 미리 뽑고 이 메서드로 묶음을 생성함
	 *
	 * @param bundleDTO 사진 묶음 정보 (pic_bundle_id)
	 * @return insert 성공 시 1
	 */
	@Override
	public Integer insertPicBundle(PicBundleDTO bundleDTO) {
		
		return fileDao.insertPicBundle(bundleDTO);
	}

	/**
	 * 단일 사진 정보 저장 (picture 테이블)
	 * - 실제 업로드된 파일의 경로 및 묶음 ID를 DB에 저장
	 *
	 * @param pictureDTO 개별 사진의 경로 및 묶음 정보
	 * @return insert 성공 시 1
	 */
	@Override
	public Integer insertPicture(PictureDTO pictureDTO) {
		
		return fileDao.insertPicture(pictureDTO);
	}
	

	/**
     * 다음 사진 묶음 ID 시퀀스 값을 가져옴
     * → 새로운 사진 묶음을 만들기 전에 미리 발급받는 용도
     */
	@Override
	public Integer getNextPicBundleId() {
		
		return fileDao.getNextPicBundleId(); // 시퀀스 미리 가져오는 기능
	}
	
	
	 /**
     * 요청으로 들어온 이미지 파일들을 서버에 저장하고,
     * picture 테이블에 각각의 파일 정보를 insert한다.
     *
     * @param request multipart/form-data가 포함된 HttpServletRequest
     * @param bundleId 이 업로드된 사진들이 속할 pic_bundle_id 값
     * @return 저장된 파일명 목록 (UUID가 붙은 파일 이름들)
     * @throws Exception 파일 개수 초과 또는 저장 실패 시 예외 발생
     */
	@Override
	public List<String> uploadFiles(HttpServletRequest request, int bundleId) throws Exception {
	    final int MAX_FILES = 5;

	    List<Part> fileParts = request.getParts().stream()
	        .filter(p -> "uploadFile".equals(p.getName()) && p.getSize() > 0)
	        .collect(Collectors.toList());

	    if (fileParts.size() > MAX_FILES) {
	        throw new Exception("최대 5개까지만 업로드 가능합니다.");
	    }

	    String saveDir = request.getServletContext().getRealPath("/resources/images/picture");
	    File dir = new File(saveDir);
	    if (!dir.exists()) dir.mkdirs();

	    List<String> savedFileNames = new ArrayList<>();

	    for (Part part : fileParts) {
	        String originalName = part.getSubmittedFileName();
	        if (originalName == null || originalName.trim().isEmpty()) continue;

	        String uuid = UUID.randomUUID().toString();
	        String savedName = uuid + "_" + originalName;

	        // 1. 먼저 InputStream으로 읽어 파일 바이트 확보
	        byte[] fileBytes;
	        try (InputStream inputStream = part.getInputStream()) {
	            fileBytes = inputStream.readAllBytes();
	        }

	        // 2. 서버에 파일 저장
	        Path filePath = Paths.get(saveDir, savedName);
	        Files.write(filePath, fileBytes);

	        // 3. PICTURE 테이블에 저장
	        PictureDTO picture = new PictureDTO();
	        picture.setPicBundleId(bundleId);
	        picture.setPicDir("/resources/images/picture/" + savedName);
	        Integer picOrder = fileDao.insertPictureAndGetOrder(picture);

	        // 4. PICTURE_PRIVATE 테이블에 BLOB 저장
	        PicturePrivateDTO privateDTO = new PicturePrivateDTO();
	        privateDTO.setPicOrder(picOrder);
	        privateDTO.setPicData(fileBytes);
	        fileDao.insertPrivatePicture(privateDTO);

	        savedFileNames.add(savedName);
	    }

	    return savedFileNames;
	}

	
	@Override
	public List<String> getImageUrlsByBundle(int picBundleId) {
	    return fileDao.selectImageUrlsByBundle(picBundleId);
	}

    /**
     * 단일 파일을 서버에 저장하고, 저장된 사진의 정보를 담은 DTO를 반환합니다.
     * @param filePart 저장할 파일의 Part 객체
     * @param uploadDirPath 실제 파일을 저장할 서버의 물리적 경로 (예: "C:/.../webapp/resources/img")
     * @return pic_order가 포함된 PictureDTO 객체
     * @throws Exception 파일 처리 중 오류 발생 시
     */
	@Override
	public PictureDTO uploadSingleFile(Part filePart, String uploadDirPath) throws Exception {
	    String originalName = filePart.getSubmittedFileName();
	    if (originalName == null || originalName.trim().isEmpty()) {
	        return null;
	    }

	    File dir = new File(uploadDirPath);
	    if (!dir.exists()) {
	        boolean created = dir.mkdirs();
	        if (!created) {
	            throw new IOException("프로필 이미지 저장 폴더 생성에 실패했습니다: " + uploadDirPath);
	        }
	    }

	    String uuid = UUID.randomUUID().toString();
	    String savedName = uuid + "_" + originalName;

	    // 1. 먼저 InputStream으로 읽어 byte[] 확보
	    byte[] fileBytes;
	    try (InputStream inputStream = filePart.getInputStream()) {
	        fileBytes = inputStream.readAllBytes();
	    }

	    // 2. 파일 저장
	    Path filePath = Paths.get(uploadDirPath, savedName);
	    Files.write(filePath, fileBytes);

	    // 3. 새로운 pic_bundle 생성 (필요 시)
	    int bundleId = getNextPicBundleId();
	    PicBundleDTO bundleDTO = new PicBundleDTO();
	    bundleDTO.setPicBundleId(bundleId);
	    insertPicBundle(bundleDTO);

	    // 4. PictureDTO 생성 및 저장 (파일명만 저장)
	    PictureDTO picture = new PictureDTO();
	    picture.setPicBundleId(bundleId);
	    picture.setPicDir(savedName);
	    fileDao.insertPictureAndGetOrder(picture);

	    // 5. BLOB 저장
	    PicturePrivateDTO privateDTO = new PicturePrivateDTO();
	    privateDTO.setPicOrder(picture.getPicOrder()); // 저장 후 picOrder 필요하면 get으로 다시 받기
	    privateDTO.setPicData(fileBytes);
	    fileDao.insertPrivatePicture(privateDTO);

	    return picture;
	}
	
	public byte[] getImageDataByPicOrder(int picOrder) throws Exception {
	    // DAO에서 picture_private 테이블의 pic_data 컬럼 조회 후 byte[] 반환
	    return fileDao.selectPicturePrivateBlob(picOrder);
	}

}
