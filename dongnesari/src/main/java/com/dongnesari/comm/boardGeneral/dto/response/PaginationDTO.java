package com.dongnesari.comm.boardGeneral.dto.response;

import com.dongnesari.comm.util.LDTGson;
import com.google.gson.Gson;

public class PaginationDTO {
    private int totalCount;   // 총 게시글 수
    private int pageSize;     // 한 페이지당 게시글 수
    private int currentPage;  // 현재 페이지
    private int totalPages;   // 총 페이지 수
    private boolean hasPrev;
    private boolean hasNext;

    public PaginationDTO(int totalCount, int currentPage, int pageSize) {
        this.totalCount = totalCount;
        this.pageSize = pageSize;
        this.currentPage = currentPage;
        this.totalPages = (int)Math.ceil((double)totalCount / pageSize);
        this.hasPrev = currentPage > 1;
        this.hasNext = currentPage < totalPages;
    }
    
    public int getTotalCount() {		return totalCount;	}
	public int getPageSize() {		return pageSize;	}
	public int getCurrentPage() {		return currentPage;	}
	public int getTotalPages() {		return totalPages;	}
	public boolean isHasPrev() {		return hasPrev;	}
	public boolean isHasNext() {		return hasNext;	}
	
	public String toString() {
		Gson gson = LDTGson.create();
		return gson.toJson(this);
	}
}