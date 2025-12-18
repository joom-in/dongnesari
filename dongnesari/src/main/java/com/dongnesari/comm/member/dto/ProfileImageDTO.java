package com.dongnesari.comm.member.dto;

/**
 * 프로필 이미지 설정 정보를 묶어 관리하는 DTO 클래스입니다.
 * 프로필 사진 경로, 순서, 이미지 처리 액션, 업로드 디렉토리 경로를 포함합니다.
 *
 * @author 윤현준
 */
public class ProfileImageDTO {
    /** 프로필 사진 디렉토리 경로 */
    private String picDir;
    /** 프로필 사진 순서 */
    private Integer picOrder;
    /** 프로필 이미지 처리 액션 ("upload", "delete", "default", "keep") */
    private String picAction;
    
    private Integer picBundleId;

    /**
     * 기본 생성자
     */
    public ProfileImageDTO() {
        // 기본 생성자
    }

    // --- Getters & Setters ---
    /** @return 프로필 사진 디렉토리 경로 */
    public String getPicDir() {
        return picDir;
    }

    /** @param picDir 프로필 사진 디렉토리 경로 설정 */
    public void setPicDir(String picDir) {
        this.picDir = picDir;
    }

    /** @return 프로필 사진 순서 */
    public Integer getPicOrder() {
        return picOrder;
    }

    /** @param picOrder 프로필 사진 순서 설정 */
    public void setPicOrder(Integer picOrder) {
        this.picOrder = picOrder;
    }

    /** @return 프로필 이미지 처리 액션 */
    public String getPicAction() {
        return picAction;
    }

    /** @param picAction 프로필 이미지 처리 액션 설정 */
    public void setPicAction(String picAction) {
        this.picAction = picAction;
    }

	public Integer getPicBundleId() {
		return picBundleId;
	}

	public void setPicBundleId(Integer picBundleId) {
		this.picBundleId = picBundleId;
	}

    
}
