package com.dongnesari.comm.admin.dto;

import com.dongnesari.comm.util.LDTGson;
import com.google.gson.Gson;

public class NoticeDetailDTO {
    private int noticeId;
    private int categoryId;
    private String categoryName; //조인용
    private String admId;
    private String admName;		//조인용
    private String noticeTitle;
    private String content;
    private String createAt;
    private String isUsing;
    
    private Integer picBundleId; // 사진첨부용
    
    public Integer getPicBundleId() {
        return picBundleId;
    }

    public void setPicBundleId(Integer picBundleId) {
        this.picBundleId = picBundleId;
    }
    
	public int getNoticeId() {
		return noticeId;
	}

	public void setNoticeId(int noticeId) {
		this.noticeId = noticeId;
	}

	public int getCategoryId() {
		return categoryId;
	}

	public void setCategoryId(int categoryId) {
		this.categoryId = categoryId;
	}

	public String getCategoryName() {
		return categoryName;
	}

	public void setCategoryName(String categoryName) {
		this.categoryName = categoryName;
	}

	public String getAdmId() {
		return admId;
	}

	public void setAdmId(String admId) {
		this.admId = admId;
	}

	public String getAdmName() {
		return admName;
	}

	public void setAdmName(String admName) {
		this.admName = admName;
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

	public String getCreateAt() {
		return createAt;
	}

	public void setCreateAt(String createAt) {
		this.createAt = createAt;
	}

	public String getIsUsing() {
		return isUsing;
	}

	public void setIsUsing(String isUsing) {
		this.isUsing = isUsing;
	}

	public String debugString() {
		Gson gson = LDTGson.create();
		return gson.toJson(this);
	}
    
    
}
