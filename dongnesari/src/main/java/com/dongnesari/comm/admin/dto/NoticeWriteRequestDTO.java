package com.dongnesari.comm.admin.dto;

import java.util.List;

import com.dongnesari.comm.pic.vo.PictureVO;
import com.dongnesari.comm.util.LDTGson;
import com.google.gson.Gson;

public class NoticeWriteRequestDTO {
	private Integer categoryId;
	private String noticeTitle;
	private String content;
	private String isUsing;
	private Integer picBundleId;
	private String admId;
	private Integer genBoardId;
	
	private String admName;
	List<PictureVO> pictures;
	
	public Integer getCategoryId() {		return categoryId;	}
	public void setCategoryId(Integer categoryId) {		this.categoryId = categoryId;	}
	public String getNoticeTitle() {		return noticeTitle;	}
	public void setNoticeTitle(String noticeTitle) {		this.noticeTitle = noticeTitle;	}
	public String getContent() {		return content;	}
	public void setContent(String content) {		this.content = content;	}
	public String getIsUsing() {		return isUsing;	}
	public void setIsUsing(String isUsing) {		this.isUsing = isUsing;	}
	public Integer getPicBundleId() {		return picBundleId;	}
	public void setPicBundleId(Integer picBundleId) {		this.picBundleId = picBundleId;	}
	public String getAdmId() {		return admId;	}
	public void setAdmId(String admId) {		this.admId = admId;	}
	public Integer getGenBoardId() {		return genBoardId;	}
	public void setGenBoardId(Integer genBoardId) {		this.genBoardId = genBoardId;	}
	
	public String getAdmName() {		return admName;	}
	public void setAdmName(String admName) {		this.admName = admName;	}
	public List<PictureVO> getPictures() {		return pictures;	}
	public void setPictures(List<PictureVO> pictures) {		this.pictures = pictures;	}
	
	public String toString() {
		Gson gson = LDTGson.create();
		return gson.toJson(this);
	}
}
