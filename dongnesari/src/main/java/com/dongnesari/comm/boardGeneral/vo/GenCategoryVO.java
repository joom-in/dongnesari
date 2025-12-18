package com.dongnesari.comm.boardGeneral.vo;

import com.google.gson.Gson;

public class GenCategoryVO {
	private Integer categoryId;  //카테고리ID
	private String categoryName; //카테고리명
	private Integer boardId;     //게시판ID
	
	public GenCategoryVO() {}

	public Integer getCategoryId() {		return categoryId;	}
	public void setCategoryId(Integer categoryId) {		this.categoryId = categoryId;	}
	public String getCategoryName() {		return categoryName;	}
	public void setCategoryName(String categoryName) {		this.categoryName = categoryName;	}
	public Integer getBoardId() {		return boardId;	}
	public void setBoardId(Integer boardId) {		this.boardId = boardId;	}

	public String toString() {
		Gson gson = new Gson();
		return gson.toJson(this);
	}
	
	public String debugString() {
		Gson gson = new Gson();
		return gson.toJson(this);
	}
}