package com.dongnesari.comm.boardGeneral.dto;

import com.dongnesari.comm.util.LDTGson;
import com.google.gson.Gson;

public class ReportCategoryDTO {
	private String categoryId;
	private String parentId;
	private String categoryName;
	
	public String getCategoryId() {		return categoryId;	}
	public void setCategoryId(String categoryId) {		this.categoryId = categoryId;	}
	public String getParentId() {		return parentId;	}
	public void setParentId(String parentId) {		this.parentId = parentId;	}
	public String getCategoryName() {		return categoryName;	}
	public void setCategoryName(String categoryName) {		this.categoryName = categoryName;	}
	
	public String toString() {
		Gson gson = LDTGson.create();
		return gson.toJson(this);
	}
	
	public String debugString() {
		Gson gson = LDTGson.create();
		return gson.toJson(this);
	}
}
