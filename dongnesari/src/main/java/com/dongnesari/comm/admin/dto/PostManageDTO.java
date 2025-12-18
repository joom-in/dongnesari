package com.dongnesari.comm.admin.dto;

import java.sql.Date;

import com.dongnesari.comm.util.LDTGson;
import com.google.gson.Gson;

public class PostManageDTO {
	  private Integer postId;        // 게시글 ID
	  private String postTitle;      // 게시글 제목
	  private String nickname;       // 작성자 닉네임
	  private Date createAt;         // 작성일
	  private String postStat;       // 글 상태
	  private Integer versionNow;    // 현재 버전
	  private String categoryName;   // 카테고리 이름 (선택)
	  
	  private String progress; // 신고쪽에만 필요한거.(리팩토링 : 스파게티 코드임)
	  private String rptCategoryName; // 이것도 신고쪽만.
	  private String rptSubCategoryName; // 이것도 신고쪽만.
	  
	// 기본 생성자
	public PostManageDTO() {}

	public Integer getPostId() {return postId;}
	public void setPostId(Integer postId) {	this.postId = postId;}
	public String getPostTitle() {return postTitle;}
	public void setPostTitle(String postTitle) {this.postTitle = postTitle;}
	public String getNickname() {return nickname;}
	public void setNickname(String nickname) {this.nickname = nickname;}
	public Date getCreateAt() {return createAt;}
	public void setCreateAt(Date createAt) {this.createAt = createAt;}
	public String getPostStat() {return postStat;}
	public void setPostStat(String postStat) {this.postStat = postStat;}
	public Integer getVersionNow() {return versionNow;}
	public void setVersionNow(Integer versionNow) {this.versionNow = versionNow;}
	public String getCategoryName() {return categoryName;}
	public void setCategoryName(String categoryName) {this.categoryName = categoryName;}
	public String getProgress() {		return progress;	}
	public void setProgress(String progress) {		this.progress = progress;	}
	public String getRptCategoryName() {		return rptCategoryName;	}
	public void setRptCategoryName(String rptCategoryName) {		this.rptCategoryName = rptCategoryName;	}
	public String getRptSubCategoryName() {		return rptSubCategoryName;	}
	public void setRptSubCategoryName(String rptSubCategoryName) {		this.rptSubCategoryName = rptSubCategoryName;	}

	public String toString() {
		Gson gson = LDTGson.create();
		return gson.toJson(this);
	}
	
	public String debugString() {
		Gson gson = LDTGson.create();
		return gson.toJson(this);
	}
}