package com.dongnesari.comm.file.dto;

import java.sql.Date;

import com.google.gson.Gson;

public class PicBundleDTO {
	private Integer picBundleId;     //사진묶음
	private Date createAt;           //생성일시  
	private String isUsing;          //사용여부(기본값 : 'Y')
	 public PicBundleDTO() {}
	
	public PicBundleDTO(int picBundleId) { this.picBundleId = picBundleId;}
	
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
	
	public String debugString() {
	    Gson gson = new Gson();
	    return gson.toJson(this);
	    
	}
	

	public void setPicBundleId(int bundleId) { this.picBundleId = bundleId; }
}
