package com.dongnesari.comm.boardSpecific.vo;

import com.dongnesari.comm.util.LDTGson;
import com.google.gson.Gson;

public class ReportVO {
	private Integer queryId;
	private String targetType;
	private String targetInfo;
	private String reason;
	private String progress;
	
	public Integer getQueryId() {		return queryId;	}
	public void setQueryId(Integer queryId) {		this.queryId = queryId;	}
	public String getTargetType() {		return targetType;	}
	public void setTargetType(String targetType) {		this.targetType = targetType;	}
	public String getTargetInfo() {		return targetInfo;	}
	public void setTargetInfo(String targetInfo) {		this.targetInfo = targetInfo;	}
	public String getReason() {		return reason;	}
	public void setReason(String reason) {		this.reason = reason;	}
	public String getProgress() {		return progress;	}
	public void setProgress(String progress) {		this.progress = progress;	}
	
	public String toString() {
		Gson gson = LDTGson.create();
	    return gson.toJson(this);
	}
	
	public String debugString() {
		Gson gson = LDTGson.create();
	    return gson.toJson(this);
	}
}