package com.dongnesari.comm.admin.dto;

import java.time.LocalDate;

public class NoticeSearchDTO {

	private String keyword;        // 검색어 (제목 또는 작성자)
    private String searchField;    // 검색 조건: title, admName
    private String isUsing;        // 사용 여부: Y / N / ""
    private Integer categoryId;    // 카테고리 ID
    private LocalDate startDate;   // 시작일
    private LocalDate endDate;     // 종료일

    // 기본 생성자
    public NoticeSearchDTO() {}

	public String getKeyword() {
		return keyword;
	}

	public void setKeyword(String keyword) {
		this.keyword = keyword;
	}

	public String getSearchField() {
		return searchField;
	}

	public void setSearchField(String searchField) {
		this.searchField = searchField;
	}

	public String getIsUsing() {
		return isUsing;
	}

	public void setIsUsing(String isUsing) {
		this.isUsing = isUsing;
	}

	public Integer getCategoryId() {
		return categoryId;
	}

	public void setCategoryId(Integer categoryId) {
		this.categoryId = categoryId;
	}

	public LocalDate getStartDate() {
		return startDate;
	}

	public void setStartDate(LocalDate startDate) {
		this.startDate = startDate;
	}

	public LocalDate getEndDate() {
		return endDate;
	}

	public void setEndDate(LocalDate endDate) {
		this.endDate = endDate;
	}
    
    
    
    
}
