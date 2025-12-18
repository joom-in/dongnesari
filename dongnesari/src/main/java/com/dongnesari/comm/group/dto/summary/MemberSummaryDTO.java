package com.dongnesari.comm.group.dto.summary;

/**
 * 모임 멤버 요약 정보 DTO
 * (멤버 목록 표시에 사용)
 */
public class MemberSummaryDTO {
    private String id;        // 회원 고유 ID (mem_id)
    private String nickname;  // 회원 닉네임
    private String profileImgUrl; // 프로필 이미지 URL (선택 사항)
    private Integer picOrder; // 이 변수는 이미 추가되어 있어야 합니다.

    // 기본 생성자
    public MemberSummaryDTO() {}

    // 모든 필드를 포함하는 생성자 (선택 사항)
    public MemberSummaryDTO(String id, String nickname, String profileImgUrl) {
        this.id = id;
        this.nickname = nickname;
        this.profileImgUrl = profileImgUrl;
    }

    // --- Getters and Setters ---
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public String getProfileImgUrl() {
        return profileImgUrl;
    }

    public void setProfileImgUrl(String profileImgUrl) {
        this.profileImgUrl = profileImgUrl;
    }
    
    

    public Integer getPicOrder() {
		return picOrder;
	}

	public void setPicOrder(Integer picOrder) {
		this.picOrder = picOrder;
	}

	@Override
    public String toString() {
        return "MemberSummaryDTO{" +
               "id='" + id + '\'' +
               ", nickname='" + nickname + '\'' +
               ", profileImgUrl='" + profileImgUrl + '\'' +
               '}';
    }
}