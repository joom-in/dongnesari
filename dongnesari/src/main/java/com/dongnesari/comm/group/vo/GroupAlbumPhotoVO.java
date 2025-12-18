package com.dongnesari.comm.group.vo; // VO는 보통 vo 패키지에 위치

import java.sql.Timestamp;

/**
 * 모임 앨범 사진 VO
 * (데이터베이스의 GROUP_ALBUM_PHOTOS 테이블과 매핑될 수 있음)
 */
public class GroupAlbumPhotoVO {
    private String photoId;      // 사진 고유 ID (PHOTO_ID)
    private String groupId;      // 소모임 고유 ID (GROUP_ID) - 외래키
    private String filename;     // 저장된 파일 이름 (FILENAME) - resources/img/group/[groupId]/album/[filename]
    private String description;  // 사진 설명 (DESCRIPTION)
    private String uploaderId;   // 업로더 회원 ID (UPLOADER_ID)
    private Timestamp uploadedAt; // 업로드 일시 (UPLOADED_AT)
    private Integer picBundleId;

    // 기본 생성자
    public GroupAlbumPhotoVO() {}

    // 모든 필드를 포함하는 생성자 (선택 사항)
    public GroupAlbumPhotoVO(String photoId, String groupId, String filename, String description, String uploaderId, Timestamp uploadedAt) {
        this.photoId = photoId;
        this.groupId = groupId;
        this.filename = filename;
        this.description = description;
        this.uploaderId = uploaderId;
        this.uploadedAt = uploadedAt;
    }

    // --- Getters and Setters ---
    public String getPhotoId() { return photoId; }
    public void setPhotoId(String photoId) { this.photoId = photoId; }
    public String getGroupId() { return groupId; }
    public void setGroupId(String groupId) { this.groupId = groupId; }
    public String getFilename() { return filename; }
    public void setFilename(String filename) { this.filename = filename; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getUploaderId() { return uploaderId; }
    public void setUploaderId(String uploaderId) { this.uploaderId = uploaderId; }
    public Timestamp getUploadedAt() { return uploadedAt; }
    public void setUploadedAt(Timestamp uploadedAt) { this.uploadedAt = uploadedAt; }
    public Integer getPicBundleId() {        return picBundleId;    }
    public void setPicBundleId(Integer picBundleId) {        this.picBundleId = picBundleId;    }

    @Override
    public String toString() {
        return "GroupAlbumPhotoVO{" +
               "photoId='" + photoId + '\'' +
               ", groupId='" + groupId + '\'' +
               ", filename='" + filename + '\'' +
               ", description='" + description + '\'' +
               '}';
    }
}