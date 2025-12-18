package com.dongnesari.comm.boardGeneral.dto;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import com.dongnesari.comm.util.LDTGson;
import com.google.gson.Gson;

public class PostDTO {
	private String postId; // 
	private int categoryId; // 
	private String categoryName; // 목록 
	private String memId;
	private String nickname; // 목록
	private String postTitle; // 목록
	private String content;
	private int picBundleId;
	private int coordId;
	private String videoLink;
	private LocalDateTime createAt; // 목록
	private String postStat;
	private int versionNow;
	private int replyCnt;
	private int viewCnt; // 목록
	private int likeCnt;
	private int scrapCnt;
	
	//김주민이 추가함 - 게시글 썸네일때문에.
	private String imageUrl; 
	
	public String getImageUrl() {
		return imageUrl;
	}
	public void setImageUrl(String imageUrl) {
		this.imageUrl = imageUrl;
	}
	public String getPostId() {		return postId;	}
	public void setPostId(String postId) {		this.postId = postId;	}
	public int getCategoryId() {		return categoryId;	}
	public void setCategoryId(int categoryId) {		this.categoryId = categoryId;	}
	public String getCategoryName() {		return categoryName;	}
	public void setCategoryName(String categoryName) {		this.categoryName = categoryName;	}
	public String getMemId() {		return memId;	}
	public void setMemId(String memId) {		this.memId = memId;	}
	public String getNickname() {		return nickname;	}
	public void setNickname(String nickname) {		this.nickname = nickname;	}
	public String getPostTitle() {		return postTitle;	}
	public void setPostTitle(String postTitle) {		this.postTitle = postTitle;	}
	public String getContent() {		return content;	}
	public void setContent(String content) {		this.content = content;	}
	public int getPicBundleId() {		return picBundleId;	}
	public void setPicBundleId(int picBundleId) {		this.picBundleId = picBundleId;	}
	public int getCoordId() {		return coordId;	}
	public void setCoordId(int coordId) {		this.coordId = coordId;	}
	public String getVideoLink() {		return videoLink;	}
	public void setVideoLink(String videoLink) {		this.videoLink = videoLink;	}
	public LocalDateTime getCreateAt() {		return createAt;	}
	public void setCreateAt(LocalDateTime createAt) {		this.createAt = createAt;	}
	public String getPostStat() {		return postStat;	}
	public void setPostStat(String postStat) {		this.postStat = postStat;	}
	public int getVersionNow() {		return versionNow;	}
	public void setVersionNow(int versionNow) {		this.versionNow = versionNow;	}
	public int getReplyCnt() {		return replyCnt;	}
	public void setReplyCnt(int replyCnt) {		this.replyCnt = replyCnt;	}
	public int getViewCnt() {		return viewCnt;	}
	public void setViewCnt(int viewCnt) {		this.viewCnt = viewCnt;	}
	public int getLikeCnt() {		return likeCnt;	}
	public void setLikeCnt(int likeCnt) {		this.likeCnt = likeCnt;}
	public int getScrapCnt() {		return scrapCnt;	}
	public void setScrapCnt(int scrapCnt) {		this.scrapCnt = scrapCnt;	}
	
	public String getFormatedCreateAt() {
		LocalDateTime now = LocalDateTime.now();
		if(createAt.toLocalDate().equals(now.toLocalDate())) {
			return String.format("%02d:%02d", createAt.getHour(), createAt.getMinute());
		} else {
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yy/MM/dd");
			return createAt.toLocalDate().format(formatter);
		}
	}
	
	public String debugString() {
		Gson gson = LDTGson.create();
		return gson.toJson(this);
	}
}