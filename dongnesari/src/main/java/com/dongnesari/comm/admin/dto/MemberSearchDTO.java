package com.dongnesari.comm.admin.dto;

import com.dongnesari.comm.util.LDTGson;
import com.google.gson.Gson;

public class MemberSearchDTO {
	
	private int page;      // 현재 페이지
	private int pageSize;  // 페이지 크기
	private int startRow;
	private int endRow;
	private String startAt;
	private String endAt;
	private String keyword;
	private String condition;
	
	public int getStartRow() {
		return startRow;
	}
	public void setStartRow(int startRow) {
		this.startRow = startRow;
	}
	public int getEndRow() {
		return endRow;
	}
	public void setEndRow(int endRow) {
		this.endRow = endRow;
	}
	public int getPage() {
		return page;
	}
	public void setPage(int page) {
		this.page = page;
	}
	public int getPageSize() {
		return pageSize;
	}
	public void setPageSize(int pageSize) {
		this.pageSize = pageSize;
	}
	public String getStartAt() {
		return startAt;
	}
	public void setStartAt(String startAt) {
		this.startAt = startAt;
	}
	public String getEndAt() {
		return endAt;
	}
	public void setEndAt(String endAt) {
		this.endAt = endAt;
	}
	public String getKeyword() {
		return keyword;
	}
	public void setKeyword(String keyword) {
		this.keyword = keyword;
	}
	public String getCondition() {
		return condition;
	}
	public void setCondition(String condition) {
		this.condition = condition;
	}
	
	public String debugString() {
	    Gson gson = LDTGson.create();
	    return gson.toJson(this);
	}	
}