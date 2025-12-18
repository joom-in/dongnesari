package com.dongnesari.comm.admin.dto;

import com.dongnesari.comm.util.LDTGson;
import com.google.gson.Gson;

public class ReportAnswerDTO {
	private int queryId;
	private String targetType;
	private String targetInfo;
	private String reply;
	private String action;
	
	public int getQueryId() {		return queryId;	}
	public void setQueryId(int queryId) {		this.queryId = queryId;	}
	public String getTargetType() {		return targetType;	}
	public void setTargetType(String targetType) {		this.targetType = targetType;	}
	public String getTargetInfo() {		return targetInfo;	}
	public void setTargetInfo(String targetInfo) {		this.targetInfo = targetInfo;	}
	public String getReply() {		return reply;	}
	public void setReply(String reply) {		this.reply = reply;	}
	public String getAction() {		return action;	}
	public void setAction(String action) {		this.action = action;	}
	
	public String toString() {
		Gson gson = LDTGson.create();
		return gson.toJson(this);
	}
	
	public String debugString() {
		Gson gson = LDTGson.create();
		return gson.toJson(this);
	}
}