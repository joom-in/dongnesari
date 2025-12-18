package com.dongnesari.comm.boardGeneral.dto;

import java.util.List;
import java.util.Set;

import com.dongnesari.comm.util.LDTGson;
import com.google.gson.Gson;

public class PostSearchDTO {

	private final int pageSize;
    private int pageNo;
    private List<Integer> categoryIds;
    private String keyword;
    private String type;
    private boolean neighborOnly;
    private Set<String> neighbor;

    public PostSearchDTO(int pageSize) {
        this.pageSize = pageSize;
    }

    public int getPageNo() {		return pageNo;	}
	public void setPageNo(int pageNo) {		this.pageNo = pageNo;	}
	public List<Integer> getCategoryIds() {        return categoryIds;    }
    public void setCategoryIds(List<Integer> categoryIds) {		this.categoryIds = categoryIds;	}
    
	public String getKeyword() {		return keyword;	}
	public void setKeyword(String keyword) {		this.keyword = keyword;	}
	public String getType() {		return type;	}
	public void setType(String type) {		this.type = type;	}
	
	public boolean getNeighborOnly() {		return neighborOnly;	}
	public void setNeighborOnly(boolean neighborOnly) {		this.neighborOnly = neighborOnly;	}

	public Set<String> getNeighbor() {		return neighbor;	}
	public void setNeighbor(Set<String> neighbor) {		this.neighbor = neighbor;	}

	// MyBatis가 이 메서드를 보고 #{offset} 바인딩 가능
    public int getOffset() {
        return (pageNo - 1) * pageSize;
    }

    public int getLimit() {
        return pageSize;
    }
    
    public String debugString() {
		Gson gson = LDTGson.create();
		return gson.toJson(this);
	}
	
	public String toString() {
		Gson gson = LDTGson.create();
		return gson.toJson(this);
	}
}