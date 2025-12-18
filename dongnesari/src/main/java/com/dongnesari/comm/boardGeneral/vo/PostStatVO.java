package com.dongnesari.comm.boardGeneral.vo;

import com.dongnesari.comm.util.LDTGson;
import com.google.gson.Gson;

public class PostStatVO {
	private Integer postId;
	private Integer viewCnt;
	private Integer replyCnt;
	private Integer likeCnt;
	private Integer scrapCnt;
	
	public Integer getPostId() {		return postId;	}
	public void setPostId(Integer postId) {		this.postId = postId;	}
	public Integer getViewCnt() {		return viewCnt;	}
	public void setViewCnt(Integer viewCnt) {		this.viewCnt = viewCnt;	}
	public Integer getReplyCnt() {		return replyCnt;	}
	public void setReplyCnt(Integer replyCnt) {		this.replyCnt = replyCnt;	}
	public Integer getLikeCnt() {		return likeCnt;	}
	public void setLikeCnt(Integer likeCnt) {		this.likeCnt = likeCnt;	}
	public Integer getScrapCnt() {		return scrapCnt;	}
	public void setScrapCnt(Integer scrapCnt) {		this.scrapCnt = scrapCnt;	}
	
	public String debugString() {
		Gson gson = LDTGson.create();
		return gson.toJson(this);
	}
}