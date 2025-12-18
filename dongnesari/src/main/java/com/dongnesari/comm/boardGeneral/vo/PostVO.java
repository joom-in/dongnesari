package com.dongnesari.comm.boardGeneral.vo;

import java.sql.Date;

import com.dongnesari.comm.util.LDTGson;
import com.google.gson.Gson;

public class PostVO {
	private Integer postId;          // 글 고유번호
	private String memId;            // 글쓴 회원 번호
	private Integer categoryId;      // 카테고리
	private String postTitle;        // 제목
	private String content;          // 내용
	private Integer picBundleId;     // 사진 묶음 ID - 시퀀스
	private Integer coordId;         // 좌표 ID
	private String videoLink;        // 첨부 영상 주소
	private Date createAt;           // 작성 일시
	private String postStat;         // 글 상태
	private Integer versionNow;      // 현재 글 버전
	private String district;		 // 글쓴이가 속한 동네
	
	public Integer getPostId() {		return postId;	}
	public void setPostId(Integer postId) {		this.postId = postId;	}
	public String getMemId() {		return memId;	}
	public void setMemId(String memId) {		this.memId = memId;	}
	public Integer getCategoryId() {		return categoryId;	}
	public void setCategoryId(Integer categoryId) {		this.categoryId = categoryId;	}
	public String getPostTitle() {		return postTitle;	}
	public void setPostTitle(String postTitle) {		this.postTitle = postTitle;	}
	public String getContent() {		return content;	}
	public void setContent(String content) {		this.content = content;	}
	public Integer getPicBundleId() {		return picBundleId;	}
	public void setPicBundleId(Integer picBundleId) {		this.picBundleId = picBundleId;	}
	public Integer getCoordId() {		return coordId;	}
	public void setCoordId(Integer coordId) {		this.coordId = coordId;	}
	public String getVideoLink() {		return videoLink;	}
	public void setVideoLink(String videoLink) {		this.videoLink = videoLink;	}
	public Date getCreateAt() {		return createAt;	}
	public void setCreateAt(Date createAt) {		this.createAt = createAt;	}
	public String getPostStat() {		return postStat;	}
	public void setPostStat(String postStat) {		this.postStat = postStat;	}
	public Integer getVersionNow() {		return versionNow;	}
	public void setVersionNow(Integer versionNow) {		this.versionNow = versionNow;	}
	public String getDistrict() {		return district;	}
	public void setDistrict(String district) {		this.district = district;	}
	
	public String toString() {
		Gson gson = LDTGson.create();
		return gson.toJson(this);
	}
	
	public String debugString() {
		Gson gson = LDTGson.create();
		return gson.toJson(this);
	}
}
