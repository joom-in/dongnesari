package com.dongnesari.comm.boardGeneral.vo;

import com.dongnesari.comm.util.LDTGson;
import com.google.gson.Gson;

public class ReportPostVO {
	private int postId;
	private String progress; // UNREAD, TRANSFER, DONE, REJCT
	private String reportCategoryId; // 0100이 대분류, 0101이 소분류. VARCHAR2형임.
	private String adminReply; // 담당자가 남긴 답변
	
	public int getPostId() {		return postId;	}
	public void setPostId(int postId) {		this.postId = postId;	}
	public String getProgress() {		return progress;	}
	public void setProgress(String progress) {		this.progress = progress;	}
	public String getReportCategoryId() {		return reportCategoryId;	}
	public void setReportCategoryId(String reportCategoryId) {		this.reportCategoryId = reportCategoryId;	}
	public String getAdminReply() {		return adminReply;	}
	public void setAdminReply(String adminReply) {		this.adminReply = adminReply;	}
	
	public String toString() {
		Gson gson = LDTGson.create();
		return gson.toJson(this);
	}
	
	public String debugString() {
		Gson gson = LDTGson.create();
		return gson.toJson(this);
	}
}