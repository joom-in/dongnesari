package com.dongnesari.comm.group.dto.filter;

public class CategoryDTO {
	
	public CategoryDTO(String id, String name) {
        this.id = id;
        this.name = name;
    }
	 public CategoryDTO() {}

	 /**
	  * 카테고리 ID
	  */
	 private String id; 
	 /**
	  * 카테고리 이름
	  */
	 private String name;
	 
	 
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	} 

	 
	 
}
