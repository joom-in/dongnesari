package com.dongnesari.comm.boardGeneral.vo;

import java.time.LocalDateTime;

import com.google.gson.Gson;

public class LikeVO {
	private String memId;
	private Integer postId;
	private LocalDateTime createAt;
	
	public LikeVO() {}
	
	public LikeVO(String memId, Integer postId) {
		this.memId = memId;
		this.postId = postId;
	}
	
	public String getMemId() {		return memId;	}
	public void setMemId(String memId) {		this.memId = memId;	}
	public Integer getPostId() {		return postId;	}
	public void setPostId(Integer postId) {		this.postId = postId;	}
	public LocalDateTime getCreateAt() {		return createAt;	}
	public void setCreateAt(LocalDateTime createAt) {		this.createAt = createAt;	}
	
	public String debugString() {
		Gson gson = new Gson();
		return gson.toJson(this);
	}
}