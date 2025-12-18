package com.dongnesari.comm.group.dto;

import com.dongnesari.comm.group.dto.base.GroupBaseDTO;

/**
 * GroupSummaryDTO는 그룹 리스트 조회 시 사용되는 요약 정보를 정의합니다.
 * GroupBaseDTO를 상속하여 기본 필드(groupId, name, category) 외에
 * 썸네일, 멤버 수, 게시글 수를 추가로 포함합니다.
 *
 * <p>예시 사용처: 모임 목록 화면에서 각 모임의 대표 이미지와 통계를 표시할 때 활용합니다.</p>
 *
 * @author 윤현준
 * @since 2025-07-03
 */
public class GroupSummaryDTO extends GroupBaseDTO {
    /** 그룹 ID */
    private String groupId;  // 추가된 groupId 필드

    /** 그룹 대표 썸네일 이미지 URL */
    private String thumbnailUrl;

    /** 그룹의 총 멤버 수 */
    private int memberCount;

    /** 그룹 내 게시글 총 건수 */
    private int postCount;
    
    private Integer thumbnailPicOrder;
    
    private Integer picOrder;
    
    

    // --- Getters and Setters for GroupSummaryDTO's own fields ---

    public Integer getPicOrder() {
		return picOrder;
	}

	public void setPicOrder(Integer picOrder) {
		this.picOrder = picOrder;
	}

	/**
     * 그룹 ID를 반환합니다.
     * @return 그룹 ID
     */
    public String getGroupId() {
        return groupId;
    }

    /**
     * 그룹 ID를 설정합니다.
     * @param groupId 그룹 ID
     */
    public void setGroupId(String groupId) {
        this.groupId = groupId;
    }

    /**
     * 대표 썸네일 URL을 반환합니다.
     * @return 썸네일 이미지 URL
     */
    public String getThumbnailUrl() {
        return thumbnailUrl;
    }

    /**
     * 대표 썸네일 URL을 설정합니다.
     * @param thumbnailUrl 썸네일 이미지 URL
     */
    public void setThumbnailUrl(String thumbnailUrl) {
        this.thumbnailUrl = thumbnailUrl;
    }

    /**
     * 총 멤버 수를 반환합니다.
     * @return 멤버 수
     */
    public int getMemberCount() {
        return memberCount;
    }

    /**
     * 총 멤버 수를 설정합니다.
     * @param memberCount 멤버 수
     */
    public void setMemberCount(int memberCount) {
        this.memberCount = memberCount;
    }

    /**
     * 총 게시글 수를 반환합니다.
     * @return 게시글 수
     */
    public int getPostCount() {
        return postCount;
    }

    /**
     * 총 게시글 수를 설정합니다.
     * @param postCount 게시글 수
     */
    public void setPostCount(int postCount) {
        this.postCount = postCount;
    }

	public Integer getThumbnailPicOrder() {
		return thumbnailPicOrder;
	}

	public void setThumbnailPicOrder(Integer thumbnailPicOrder) {
		this.thumbnailPicOrder = thumbnailPicOrder;
	}
	
	
    
    
}