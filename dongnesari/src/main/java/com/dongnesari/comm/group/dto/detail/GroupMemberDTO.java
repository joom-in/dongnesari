package com.dongnesari.comm.group.dto.detail;

import java.time.LocalDateTime;

/**
 * GroupMemberDTO는 모임 상세 정보에서 사용되는 멤버 정보를 정의합니다.
 * 멤버의 ID, 이름, 프로필 사진 URL, 가입 일시를 포함합니다.
 *
 * @author YourName
 * @since 2025-07-03
 */
public class GroupMemberDTO {
    /** 멤버의 고유 식별자 */
    private String memberId;
    /** 멤버 이름 */
    private String name;
    /** 프로필 사진 URL */
    private String avatarUrl;
    /** 가입 일시 */
    private LocalDateTime joinedAt;

    /**
     * 멤버 ID를 반환합니다.
     * @return 멤버 ID
     */
    public String getMemberId() { return memberId; }
    /**
     * 멤버 ID를 설정합니다.
     * @param memberId 멤버 ID
     */
    public void setMemberId(String memberId) { this.memberId = memberId; }

    /**
     * 멤버 이름을 반환합니다.
     * @return 멤버 이름
     */
    public String getName() { return name; }
    /**
     * 멤버 이름을 설정합니다.
     * @param name 멤버 이름
     */
    public void setName(String name) { this.name = name; }

    /**
     * 프로필 사진 URL을 반환합니다.
     * @return 프로필 사진 URL
     */
    public String getAvatarUrl() { return avatarUrl; }
    /**
     * 프로필 사진 URL을 설정합니다.
     * @param avatarUrl URL
     */
    public void setAvatarUrl(String avatarUrl) { this.avatarUrl = avatarUrl; }

    /**
     * 가입 일시를 반환합니다.
     * @return 가입 일시
     */
    public LocalDateTime getJoinedAt() { return joinedAt; }
    /**
     * 가입 일시를 설정합니다.
     * @param joinedAt 가입 일시
     */
    public void setJoinedAt(LocalDateTime joinedAt) { this.joinedAt = joinedAt; }
}