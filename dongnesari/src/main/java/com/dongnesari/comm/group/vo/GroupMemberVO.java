package com.dongnesari.comm.group.vo;

import java.time.LocalDateTime;

public class GroupMemberVO {
    private String memberId;
    private String groupId;
    private LocalDateTime joinedAt;
    private String role;

    // getters & setters
    public String getMemberId() { return memberId; }
    public void setMemberId(String memberId) { this.memberId = memberId; }
    public String getGroupId() { return groupId; }
    public void setGroupId(String groupId) { this.groupId = groupId; }
    public LocalDateTime getJoinedAt() { return joinedAt; }
    public void setJoinedAt(LocalDateTime joinedAt) { this.joinedAt = joinedAt; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
}
