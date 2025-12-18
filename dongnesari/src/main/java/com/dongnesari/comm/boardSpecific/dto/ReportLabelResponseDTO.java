package com.dongnesari.comm.boardSpecific.dto;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import com.dongnesari.comm.util.LDTGson;
import com.google.gson.Gson;

public class ReportLabelResponseDTO {
	private Integer queryId; // 참조할때 쓸 기본키
	private String targetType; // 글/댓글/회원 구분용 
	private String reportedMemId; // 신고당한 회원의 고유번호
	private String reportedLoginId; // 신고당한 회원의 고유번호
	private String reportedNickname; // 신고당한 회원의 닉네임
	private String targetInfo; // 신고당한 글/댓글/회원의 고유번호
	private String targetSummary; // 글이면 글제목, 내용이면 댓글내용, 회원이면 닉네임
	private String reporterMemId;
	private String reporterLoginId;
	private String reporterNickname;
	private LocalDateTime createAt;
	private String progress;
	private String formatedCreateAt;
	
	public Integer getQueryId() {		return queryId;	}
	public void setQueryId(Integer queryId) {		this.queryId = queryId;	}
	public String getTargetType() {		return targetType;	}
	public void setTargetType(String targetType) {		this.targetType = targetType;	}
	public String getReportedMemId() {		return reportedMemId;	}
	public void setReportedMemId(String reportedMemId) {		this.reportedMemId = reportedMemId;	}
	public String getReportedLoginId() {		return reportedLoginId;	}
	public void setReportedLoginId(String reportedLoginId) {		this.reportedLoginId = reportedLoginId;	}
	public String getReportedNickname() {		return reportedNickname;	}
	public void setReportedNickname(String reportedNickname) {		this.reportedNickname = reportedNickname;	}
	public String getTargetInfo() {		return targetInfo;	}
	public void setTargetInfo(String targetInfo) {		this.targetInfo = targetInfo;	}
	public String getTargetSummary() {		return targetSummary;	}
	public void setTargetSummary(String targetSummary) {		this.targetSummary = targetSummary;	}
	public String getReporterMemId() {		return reporterMemId;	}
	public void setReporterMemId(String reporterMemId) {		this.reporterMemId = reporterMemId;	}
	public String getReporterLoginId() {		return reporterLoginId;	}
	public void setReporterLoginId(String reporterLoginId) {		this.reporterLoginId = reporterLoginId;	}
	public String getReporterNickname() {		return reporterNickname;	}
	public void setReporterNickname(String reporterNickname) {		this.reporterNickname = reporterNickname;	}
	public LocalDateTime getCreateAt() {		return createAt;	}
	public void setCreateAt(LocalDateTime createAt) {
		this.createAt = createAt;
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yy/MM/dd HH:mm");
		this.formatedCreateAt = createAt.format(formatter);
	}
	public String getProgress() {		return progress;	}
	public void setProgress(String progress) {		this.progress = progress;	}

	public String getFormatedCreateAt() {
	    return formatedCreateAt;
	}
	
	public String toString() {
		Gson gson = LDTGson.create();
	    return gson.toJson(this);
	}
}
