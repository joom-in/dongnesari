package com.dongnesari.comm.group.dao;

import java.util.List;
import com.dongnesari.comm.group.dto.filter.CategoryDTO;

public interface CategoryDAO {
    // 카테고리 목록을 조회
    List<CategoryDTO> selectAll();
}