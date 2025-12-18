package com.dongnesari.comm.group.dto;

import java.time.LocalDateTime;

public class GroupMemberDTO {
    private String memberId;
    private String groupId;
    private LocalDateTime joinedAt;
    private String role;
private Integer thumbnailPicOrder;
    
    private Integer picOrder;

    // Getters & Setters
    public String getMemberId() { return memberId; }
    public void setMemberId(String memberId) { this.memberId = memberId; }
    public String getGroupId() { return groupId; }
    public void setGroupId(String groupId) { this.groupId = groupId; }
    public LocalDateTime getJoinedAt() { return joinedAt; }
    public void setJoinedAt(LocalDateTime joinedAt) { this.joinedAt = joinedAt; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
	public Integer getThumbnailPicOrder() {
		return thumbnailPicOrder;
	}
	public void setThumbnailPicOrder(Integer thumbnailPicOrder) {
		this.thumbnailPicOrder = thumbnailPicOrder;
	}
	public Integer getPicOrder() {
		return picOrder;
	}
	public void setPicOrder(Integer picOrder) {
		this.picOrder = picOrder;
	}
    
    
}