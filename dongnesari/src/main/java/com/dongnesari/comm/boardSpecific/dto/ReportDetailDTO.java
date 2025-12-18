package com.dongnesari.comm.boardSpecific.dto;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import com.dongnesari.comm.boardGeneral.dto.PostDetailDTO;
import com.dongnesari.comm.boardGeneral.vo.ReplyVO;
import com.dongnesari.comm.member.vo.MemberVO;
import com.dongnesari.comm.util.LDTGson;
import com.google.gson.Gson;

public class ReportDetailDTO {
	private Integer queryId; // 참조할때 쓸 기본키
	private Integer categoryId;
	private String memId;
	private String nickname;
	private Integer picBundleId;
	private LocalDateTime createAt;
	private String deleteStat;
	private String targetType;
	private String targetInfo;
	private String reason;
	private String progress;
	
	private PostDetailDTO postData;
	private ReplyVO replyData;
	private MemberVO memberData;
	List<String> imgDirs;
	
	public Integer getQueryId() {		return queryId;	}
	public void setQueryId(Integer queryId) {	this.queryId = queryId;	}
	public Integer getCategoryId() {		return categoryId;	}
	public void setCategoryId(Integer categoryId) {		this.categoryId = categoryId;	}
	public String getMemId() {		return memId;	}
	public void setMemId(String memId) {		this.memId = memId;	}
	public String getNickname() {		return nickname;	}
	public void setNickname(String nickname) {		this.nickname = nickname;	}
	public Integer getPicBundleId() {		return picBundleId;	}
	public void setPicBundleId(Integer picBundleId) {		this.picBundleId = picBundleId;	}
	public LocalDateTime getCreateAt() {		return createAt;	}
	public void setCreateAt(LocalDateTime createAt) {		this.createAt = createAt;	}
	public String getDeleteStat() {		return deleteStat;	}
	public void setDeleteStat(String deleteStat) {		this.deleteStat = deleteStat;	}
	public String getTargetType() {		return targetType;	}
	public void setTargetType(String targetType) {		this.targetType = targetType;	}
	public String getTargetInfo() {		return targetInfo;	}
	public void setTargetInfo(String targetInfo) {		this.targetInfo = targetInfo;	}
	public String getReason() {		return reason;	}
	public void setReason(String reason) {		this.reason = reason;	}
	public String getProgress() {		return progress;	}
	public void setProgress(String progress) {		this.progress = progress;	}
	
	public PostDetailDTO getPostData() {		return postData;	}
	public void setPostData(PostDetailDTO postData) {		this.postData = postData;	}
	public ReplyVO getReplyData() {		return replyData;	}
	public void setReplyData(ReplyVO replyData) {		this.replyData = replyData;	}
	public MemberVO getMemberData() {		return memberData;	}
	public void setMemberData(MemberVO memberData) {		this.memberData = memberData;	}
	public List<String> getImgDirs() {		return imgDirs;	}
	public void setImgDirs(List<String> imgDirs) {		this.imgDirs = imgDirs;	}
	
	/**
	 * @return 작성일이 당일이면 HH:mm / 아니면 YY/MM/DD로 시간을 반환
	 */
	public String getFormatedCreateAt() {
		LocalDateTime now = LocalDateTime.now();
		if(createAt.toLocalDate().equals(now.toLocalDate())) {
			return String.format("%02d:%02d", createAt.getHour(), createAt.getMinute());
		} else {
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yy/MM/dd");
			return createAt.toLocalDate().format(formatter);
		}
	}
	
	public String toString() {
		Gson gson = LDTGson.create();
	    return gson.toJson(this);
	}
	
	public String debugString() {
		Gson gson = LDTGson.create();
	    return gson.toJson(this);
	}
}