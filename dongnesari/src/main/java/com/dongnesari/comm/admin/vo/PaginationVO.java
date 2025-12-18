package com.dongnesari.comm.admin.vo;

import com.dongnesari.comm.util.LDTGson;
import com.google.gson.Gson;

public class PaginationVO {
	private int currentPage;   // 현재 페이지
    private int totalCount;    // 전체 게시글 수
    private int totalPage;     // 전체 페이지 수
    private int pageSize;      // 한 페이지에 보여줄 글 수
    private int blockSize;     // 페이지 블록 수 (ex. [1][2][3][4][5])
    private int startPage;     // 시작 페이지 번호
    private int endPage;       // 끝 페이지 번호
    private int startRow;      // DB 조회 시작 row
    private int endRow;        // DB 조회 끝 row

    public PaginationVO() {}

    public PaginationVO(int currentPage, int totalCount, int pageSize, int blockSize) {
        this.currentPage = currentPage;
        this.totalCount = totalCount;
        this.pageSize = pageSize;
        this.blockSize = blockSize;

        // 전체 페이지 수 계산
        this.totalPage = (int) Math.ceil((double) totalCount / pageSize);

        // 시작 페이지, 끝 페이지 계산
        this.startPage = ((currentPage - 1) / blockSize) * blockSize + 1;
        this.endPage = Math.min(startPage + blockSize - 1, totalPage);

        // DB 조회용 ROW 계산
        this.startRow = (currentPage - 1) * pageSize + 1;
        this.endRow = currentPage * pageSize;
    }

	public int getCurrentPage() {
		return currentPage;
	}

	public void setCurrentPage(int currentPage) {
		this.currentPage = currentPage;
	}

	public int getTotalCount() {
		return totalCount;
	}

	public void setTotalCount(int totalCount) {
		this.totalCount = totalCount;
	}

	public int getTotalPage() {
		return totalPage;
	}

	public void setTotalPage(int totalPage) {
		this.totalPage = totalPage;
	}

	public int getPageSize() {
		return pageSize;
	}

	public void setPageSize(int pageSize) {
		this.pageSize = pageSize;
	}

	public int getBlockSize() {
		return blockSize;
	}

	public void setBlockSize(int blockSize) {
		this.blockSize = blockSize;
	}

	public int getStartPage() {
		return startPage;
	}

	public void setStartPage(int startPage) {
		this.startPage = startPage;
	}

	public int getEndPage() {
		return endPage;
	}

	public void setEndPage(int endPage) {
		this.endPage = endPage;
	}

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
    
	public String debugString() {
		Gson gson = LDTGson.create();
		return gson.toJson(this);
	}
    
    
}
