package com.dongnesari.comm.group.dto;

import java.time.LocalDateTime;

/**
 * 모임 일정 정보를 담기 위한 DTO 클래스
 */
public class GroupScheduleDTO {
    /** 일정 고유 식별자 */
    private String scheduleId;
    /** 소속된 모임 ID */
    private String groupId;
    /** 일정 제목 */
    private String title;
    /** 일정 시작 시간 */
    private LocalDateTime startTime;
    /** 일정 종료 시간 */
    private LocalDateTime endTime;
    /** 일정 장소 */
    private String location;
    /** 정원 */
    private int capacity;
    /** 현재 참여자 수 */
    private int joinCount;
    /** 생성 일시 */
    private LocalDateTime createdAt;

    public String getScheduleId() {
        return scheduleId;
    }

    public void setScheduleId(String scheduleId) {
        this.scheduleId = scheduleId;
    }

    public String getGroupId() {
        return groupId;
    }

    public void setGroupId(String groupId) {
        this.groupId = groupId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public int getJoinCount() {
        return joinCount;
    }

    public void setJoinCount(int joinCount) {
        this.joinCount = joinCount;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return "GroupScheduleDTO{" +
                "scheduleId='" + scheduleId + '\'' +
                ", groupId='" + groupId + '\'' +
                ", title='" + title + '\'' +
                ", startTime=" + startTime +
                ", endTime=" + endTime +
                ", location='" + location + '\'' +
                ", capacity=" + capacity +
                ", joinCount=" + joinCount +
                ", createdAt=" + createdAt +
                '}';
    }
}
