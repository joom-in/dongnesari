package com.dongnesari.comm.file.dto;

import com.google.gson.Gson;

public class PictureDTO {
	private Integer picOrder;      //사진 고유번호(PK)
	private Integer picBundleId;   //묶음 ID (FK)
	private String picDir;     //사진 경로 

	public Integer getPicOrder() {
		return picOrder;
	}
	public void setPicOrder(Integer picOrder) {
		this.picOrder = picOrder;
	}
	public Integer getPicBundleId() {
		return picBundleId;
	}
	public void setPicBundleId(Integer picBundleId) {
		this.picBundleId = picBundleId;
	}
	public String getPicDir() {
		return picDir;
	}
	public void setPicDir(String picDir) {
		this.picDir = picDir;
	}
	public String debugString() {
	    Gson gson = new Gson();
	    return gson.toJson(this);
	}
}
