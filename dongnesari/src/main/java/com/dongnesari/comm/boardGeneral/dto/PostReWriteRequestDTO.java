package com.dongnesari.comm.boardGeneral.dto;

import com.dongnesari.comm.util.LDTGson;
import com.dongnesari.comm.util.PrettyLDTGson;
import com.google.gson.Gson;

public class PostReWriteRequestDTO {
	private String postId; //
	private String memId;
	private Integer categoryId; // 
	private String postTitle; // 목록 
	private String content;
	private Integer picBundleId;
	private Integer coordId;
	
	public String getPostId() {		return postId;	}
	public void setPostId(String postId) {		this.postId = postId;	}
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
	
	public String toString() {
		Gson gson = LDTGson.create();
		return gson.toJson(this);
	}
	
	public String debugString() {
		Gson gson = PrettyLDTGson.create();
		return gson.toJson(this);
	}
}