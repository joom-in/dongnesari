package com.dongnesari.comm.group.dto.filter;

/**
 * 그룹 목록 조회 시 사용할 필터 DTO
 *   - 카테고리 필터링을 위해 사용
 */
public class GroupFilterDTO {
    /** 검색할 카테고리 (예: '운동/헬스', '러닝크루' 등) */
    private String category;

    public GroupFilterDTO() {}

    public GroupFilterDTO(String category) {
        this.category = category;
    }

    /** 검색할 카테고리를 반환합니다. */
    public String getCategory() {
        return category;
    }

    /** 검색할 카테고리를 설정합니다. */
    public void setCategory(String category) {
        this.category = category;
    }
}