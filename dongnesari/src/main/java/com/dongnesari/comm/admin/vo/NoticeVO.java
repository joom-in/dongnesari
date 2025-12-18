package com.dongnesari.comm.admin.vo;

import java.sql.Date;

import com.dongnesari.comm.util.LDTGson;
import com.google.gson.Gson;

public class NoticeVO {
    private Integer noticeId;
    private Integer categoryId;
    private String admId;
    private Integer picBundleId;
    private Date createAt;
    private String isUsing;
    private String noticeTitle;
    private String content;
    
    
    
	public Integer getNoticeId() {
		return noticeId;
	}
	public void setNoticeId(Integer noticeId) {
		this.noticeId = noticeId;
	}
	public Integer getCategoryId() {
		return categoryId;
	}
	public void setCategoryId(Integer categoryId) {
		this.categoryId = categoryId;
	}
	public String getAdmId() {
		return admId;
	}
	public void setAdmId(String admId) {
		this.admId = admId;
	}
	public Integer getPicBundleId() {
		return picBundleId;
	}
	public void setPicBundleId(Integer picBundleId) {
		this.picBundleId = picBundleId;
	}
	public Date getCreateAt() {
		return createAt;
	}
	public void setCreateAt(Date createAt) {
		this.createAt = createAt;
	}
	public String getIsUsing() {
		return isUsing;
	}
	public void setIsUsing(String isUsing) {
		this.isUsing = isUsing;
	}
	public String getNoticeTitle() {
		return noticeTitle;
	}
	public void setNoticeTitle(String noticeTitle) {
		this.noticeTitle = noticeTitle;
	}
	public String getContent() {
		return content;
	}
	public void setContent(String content) {
		this.content = content;
	}
    
	public String debugString() {
		Gson gson = LDTGson.create();
		return gson.toJson(this);
	}
    
}
