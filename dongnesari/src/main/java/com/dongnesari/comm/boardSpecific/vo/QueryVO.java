package com.dongnesari.comm.boardSpecific.vo;

import java.time.LocalDateTime;

import com.dongnesari.comm.util.LDTGson;
import com.google.gson.Gson;

public class QueryVO {
	private Integer queryId;
	private Integer categoryId;
	private String memId;
	private Integer picBundleId;
	private LocalDateTime createAt;
	private String deleteStat;
	
	public Integer getQueryId() {		return queryId;	}
	public void setQueryId(Integer queryId) {	this.queryId = queryId;	}
	public Integer getCategoryId() {		return categoryId;	}
	public void setCategoryId(Integer categoryId) {		this.categoryId = categoryId;	}
	public String getMemId() {		return memId;	}
	public void setMemId(String memId) {		this.memId = memId;	}
	public Integer getPicBundleId() {		return picBundleId;	}
	public void setPicBundleId(Integer picBundleId) {		this.picBundleId = picBundleId;	}
	public LocalDateTime getCreateAt() {		return createAt;	}
	public void setCreateAt(LocalDateTime createAt) {		this.createAt = createAt;	}
	public String getDeleteStat() {		return deleteStat;	}
	public void setDeleteStat(String deleteStat) {		this.deleteStat = deleteStat;	}
	
	public String toString() {
		Gson gson = LDTGson.create();
	    return gson.toJson(this);
	}
	
	public String debugString() {
		Gson gson = LDTGson.create();
	    return gson.toJson(this);
	}
}
