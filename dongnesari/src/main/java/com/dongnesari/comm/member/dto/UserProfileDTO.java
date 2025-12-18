package com.dongnesari.comm.member.dto;

import com.dongnesari.comm.util.LDTGson;

/**
 * 사용자 프로필 정보를 조회 및 수정용으로 통합한 DTO 클래스입니다.
 * 회원의 기본 정보, 연락처, 주소, 가입일, 프로필 소개, 프로필 이미지 설정을 모두 포함합니다.
 *
 * @author 윤현준
 */
public class UserProfileDTO {
    /** 회원 고유 ID */
    private String memId;
    /** 로그인 ID */
    private String loginId;
    /** 이름 */
    private String name;
    /** 닉네임 */
    private String nickname;
    /** 이메일 주소 */
    private String email;
    /** 가입 일자 (형식: yyyy-MM-dd) */
    private String joinDate;
    /** 프로필 소개 */
    private String bio;

    /** 주소 우편번호 */
    private String zipcode;
    /** 기본 주소 */
    private String baseAddr;
    /** 상세 주소 */
    private String plusAddr;
    
    private boolean addressChanged;

    /** 프로필 이미지 관련 정보 묶음 */
    private ProfileImageDTO profile;
    
    private Integer addrId;

    /**
     * 기본 생성자
     */
    public UserProfileDTO() {
        this.profile = new ProfileImageDTO();
    }

    // --- Getters & Setters ---
    public String getMemId() { return memId; }
    public void setMemId(String memId) { this.memId = memId; }

    public String getLoginId() { return loginId; }
    public void setLoginId(String loginId) { this.loginId = loginId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getNickname() { return nickname; }
    public void setNickname(String nickname) { this.nickname = nickname; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getJoinDate() { return joinDate; }
    public void setJoinDate(String joinDate) { this.joinDate = joinDate; }

    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio; }

    public String getZipcode() { return zipcode; }
    public void setZipcode(String zipcode) { this.zipcode = zipcode; }

    public String getBaseAddr() { return baseAddr; }
    public void setBaseAddr(String baseAddr) { this.baseAddr = baseAddr; }

    public String getPlusAddr() { return plusAddr; }
    public void setPlusAddr(String plusAddr) { this.plusAddr = plusAddr; }

    public ProfileImageDTO getProfile() { return profile; }
    public void setProfile(ProfileImageDTO profile) { this.profile = profile; }

    
    
    public Integer getAddrId() {
		return addrId;
	}

	public void setAddrId(Integer addrId) {
		this.addrId = addrId;
	}

	public boolean isAddressChanged() {
		return addressChanged;
	}

	public void setAddressChanged(boolean addressChanged) {
		this.addressChanged = addressChanged;
	}

	/**
     * 디버그용 JSON 문자열을 반환합니다.
     * @return 현재 객체를 JSON 형식으로 변환한 문자열
     */
    public String debugString() {
        return LDTGson.create().toJson(this);
    }
}
