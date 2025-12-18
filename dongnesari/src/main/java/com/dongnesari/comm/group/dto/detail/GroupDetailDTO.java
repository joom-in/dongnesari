package com.dongnesari.comm.group.dto.detail;

import com.dongnesari.comm.group.dto.base.GroupBaseDTO;
import com.dongnesari.comm.group.dto.filter.CategoryDTO; // 게시글 카테고리 DTO 임포트
import com.dongnesari.comm.group.dto.summary.MemberSummaryDTO; // 멤버 요약 DTO (새로 필요할 수 있음)
import com.dongnesari.comm.group.vo.GroupPostVO; // 게시글 VO (혹은 DTO)
import com.dongnesari.comm.group.vo.GroupScheduleVO; // 일정 VO (혹은 DTO)
import com.dongnesari.comm.group.vo.GroupAlbumPhotoVO; // 앨범 사진 VO (혹은 DTO)

import java.sql.Timestamp;
import java.util.List; // List 타입 사용을 위해 임포트


/**
 * GroupDetailDTO는 그룹 상세 조회 시 사용되는 모든 정보를 정의합니다.
 * GroupBaseDTO를 상속하여 기본 필드를 포함합니다.
 */
public class GroupDetailDTO extends GroupBaseDTO { // GroupBaseDTO를 상속받음

    /** 그룹 상세 설명 */
    // description 필드는 GroupBaseDTO에 있을 수 있습니다. 중복 선언 여부 확인 필요.
    // 만약 GroupBaseDTO에 없다면 여기에 두는 것이 맞습니다.
    
    /** 그룹 대표 썸네일 이미지 URL */
    private String thumbnailUrl; //
    private Integer picBundleId;
    
    private Integer thumbnailPicOrder;


	/** 모임장(리더)의 ID */
    private String leaderId; //

    /** 모임 가입 정책 (예: OPEN, APPROVAL) */
    private String joinPolicy; //

    /** 생성 일시 */
    private Timestamp createdAt; //

    /** 마지막 수정 일시 */
    private Timestamp updatedAt; //
    
    /** 지역 정보 (예: 대전시 중구) */
    private String region; //

    // --- JSP에서 필요한 추가 필드들 (PropertyNotFoundException 방지) ---
    /** 현재 모임 멤버 수 */
    private int memberCount; // <-- 추가
    
    /** 현재 모임 일정 수 */
    private Integer scheduleCount;

    /** 현재 모임 게시글 총 개수 */
    private int postCount; // <-- 추가 (JSP에서 ${postCount} 사용 중)
    
    
    
    public Integer getPicBundleId() { return picBundleId; }
    public void setPicBundleId(Integer picBundleId) { this.picBundleId = picBundleId; }
    

    /** 모임 멤버 목록 */
    private List<MemberSummaryDTO> members; // <-- 추가
    
    /** 모임 일정 목록 */
    private List<GroupScheduleVO> schedules; // <-- 추가

    /** 모임 앨범 사진 목록 */
    private List<GroupAlbumPhotoVO> albumPhotos; // <-- 추가

    /** 게시글 카테고리 목록 */
    private List<CategoryDTO> postCategories; // <-- 추가

    /** 게시글 목록 */
    private List<GroupPostVO> posts; // <-- 추가
    
    // --- Getters and Setters (추가된 필드 및 기존 필드 전체 포함) ---

    // description은 GroupBaseDTO에 있다면 여기서는 제거하고 super.getDescription() 사용
    // 그렇지 않다면 아래 getter/setter 유지


    public String getThumbnailUrl() {
        return thumbnailUrl;
    }

    public void setThumbnailUrl(String thumbnailUrl) {
        this.thumbnailUrl = thumbnailUrl;
    }

    public String getLeaderId() {
        return leaderId;
    }

    public void setLeaderId(String leaderId) {
        this.leaderId = leaderId;
    }

    public String getJoinPolicy() {
        return joinPolicy;
    }

    public void setJoinPolicy(String joinPolicy) {
        this.joinPolicy = joinPolicy;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }

    public Timestamp getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Timestamp updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getRegion() { //
        return region;
    }

    public void setRegion(String region) { //
        this.region = region;
    }

    // --- 추가된 필드에 대한 Getters and Setters ---
    public int getMemberCount() {
        return memberCount;
    }

    public void setMemberCount(int memberCount) {
        this.memberCount = memberCount;
    }

    public int getScheduleCount() {
        return scheduleCount;
    }

    public void setScheduleCount(int scheduleCount) {
        this.scheduleCount = scheduleCount;
    }

    public int getPostCount() {
        return postCount;
    }

    public void setPostCount(int postCount) {
        this.postCount = postCount;
    }

    public List<MemberSummaryDTO> getMembers() {
        return members;
    }

    public void setMembers(List<MemberSummaryDTO> members) {
        this.members = members;
    }

    public List<GroupScheduleVO> getSchedules() {
        return schedules;
    }

    public void setSchedules(List<GroupScheduleVO> schedules) {
        this.schedules = schedules;
    }
    public Integer getThumbnailPicOrder() {
    	return thumbnailPicOrder;
    }
    
    public void setThumbnailPicOrder(Integer thumbnailPicOrder) {
    	this.thumbnailPicOrder = thumbnailPicOrder;
    }

    public List<GroupAlbumPhotoVO> getAlbumPhotos() {
        return albumPhotos;
    }

    public void setAlbumPhotos(List<GroupAlbumPhotoVO> albumPhotos) {
        this.albumPhotos = albumPhotos;
    }

    public List<CategoryDTO> getPostCategories() {
        return postCategories;
    }

    public void setPostCategories(List<CategoryDTO> postCategories) {
        this.postCategories = postCategories;
    }

    public List<GroupPostVO> getPosts() {
        return posts;
    }

    public void setPosts(List<GroupPostVO> posts) {
        this.posts = posts;
    }


	// --- toString() 메서드 업데이트 ---
    @Override
    public String toString() {
        return "GroupDetailDTO{" +
               "name='" + super.getName() + '\'' + // GroupBaseDTO의 필드에 접근 (상속받은 경우)
               ", category='" + super.getCategory() + '\'' +
               ", thumbnailUrl='" + thumbnailUrl + '\'' +
               ", leaderId='" + leaderId + '\'' +
               ", joinPolicy='" + joinPolicy + '\'' +
               ", createdAt=" + createdAt +
               ", updatedAt=" + updatedAt +
               ", region='" + region + '\'' +
               ", memberCount=" + memberCount +
               ", scheduleCount=" + scheduleCount +
               ", postCount=" + postCount +
               ", members=" + members + // List 객체는 직접 출력 시 주소값이 나오므로 주의
               ", schedules=" + schedules +
               ", albumPhotos=" + albumPhotos +
               ", postCategories=" + postCategories +
               ", posts=" + posts +
               '}';
    }
}