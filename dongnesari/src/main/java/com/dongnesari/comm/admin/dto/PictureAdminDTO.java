package com.dongnesari.comm.admin.dto;

import com.dongnesari.comm.util.LDTGson;
import com.google.gson.Gson;

/**
 * 관리자 상세 페이지에서 첨부파일(사진) 정보를 표시하기 위한 DTO
 * 사진 경로, 원본파일명, 저장파일명, 등록일시 등을 포함함
 */
public class PictureAdminDTO {

    // 사진 고유 번호 (PICTURE 테이블의 PK)
    private int picOrder;

    // 사진 묶음 ID (PIC_BUNDLE과 연결됨)
    private int picBundleId;

    // 사진 경로 (서버 저장된 파일 경로, 예: UUID_파일명.jpg)
    private String picDir;

    // 원본 파일명 (업로드 당시 이름)
    private String originalName;

    // 저장된 파일명 (예: UUID_이름.jpg)
    private String saveName;

    // 사진 등록일시 (업로드 시간)
    private String uploadAt;

    
    
    // ---------- Getters / Setters ----------
    public int getPicOrder() {
        return picOrder;
    }

    public void setPicOrder(int picOrder) {
        this.picOrder = picOrder;
    }

    public int getPicBundleId() {
        return picBundleId;
    }

    public void setPicBundleId(int picBundleId) {
        this.picBundleId = picBundleId;
    }

    public String getPicDir() {
        return picDir;
    }

    public void setPicDir(String picDir) {
        this.picDir = picDir;
    }

    public String getOriginalName() {
        return originalName;
    }

    public void setOriginalName(String originalName) {
        this.originalName = originalName;
    }

    public String getSaveName() {
        return saveName;
    }

    public void setSaveName(String saveName) {
        this.saveName = saveName;
    }

    public String getUploadAt() {
        return uploadAt;
    }

    public void setUploadAt(String uploadAt) {
        this.uploadAt = uploadAt;
    }
    
    public String toString() {
		Gson gson = new Gson();
		return gson.toJson(this);
	}
	
	public String debugString() {
		Gson gson = new Gson();
		return gson.toJson(this);
	}
}
