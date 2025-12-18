package com.dongnesari.comm.boardGeneral.dto.response;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import com.dongnesari.comm.util.LDTGson;
import com.google.gson.Gson;

/**
 * 게시판의 게시글 목록에 보여질 정보들만 담은 DTO
 */
public class PostLabelDTO {
	private String postId; // 기본키
	
	private String categoryName; // 출력값, 참조필요
	private String nickname; // 출력값, 참조필요
	private String postTitle; // 출력값
	private String content; // 출력값
	private LocalDateTime createAt; // 출력값
	private int replyCnt; // 출력값, 참조필요
	private int viewCnt; // 출력값, 참조필요
	private int likeCnt; // 출력값, 참조필요
	private String postStat; // 출력값
	
	private int categoryId; // for categoryName
	private String memId; // for nickname
	
	//김주민 추가 - 소식 게시판 썸네일용
	private int picBundleId;   //이미지 번들 ID
	private String imageUrl;   // 썸네일 이미지 URL
	//김주민 추가 - 작성자 동네 표시용
	private String district; //작성자 동네
	public String getDistrict() {return district;}
	public void setDistrict(String district) {this.district = district;}
	
	public int getPicBundleId() {return picBundleId;}
	public void setPicBundleId(int picBundleId) {this.picBundleId = picBundleId;}
	public String getImageUrl() {return imageUrl;}
	public void setImageUrl(String imageUrl) {this.imageUrl = imageUrl;}
	////////////////////////////////////////////////////////////////////////////////////
	
	public String getPostId() {		return postId;	}
	public void setPostId(String postId) {		this.postId = postId;	}
	public String getCategoryName() {		return categoryName;	}
	public void setCategoryName(String categoryName) {		this.categoryName = categoryName;	}
	public String getNickname() {		return nickname;	}
	public void setNickname(String nickname) {		this.nickname = nickname;	}
	public String getPostTitle() {		return postTitle;	}
	public void setPostTitle(String postTitle) {		this.postTitle = postTitle;	}
	public String getContent() {		return content;	}
	public void setContent(String content) {		this.content = content;	}
	public LocalDateTime getCreateAt() {		return createAt;	}
	public void setCreateAt(LocalDateTime createAt) {		this.createAt = createAt;	}
	public int getReplyCnt() {		return replyCnt;	}
	public void setReplyCnt(int replyCnt) {		this.replyCnt = replyCnt;	}
	public int getViewCnt() {		return viewCnt;	}
	public void setViewCnt(int viewCnt) {		this.viewCnt = viewCnt;	}
	public int getLikeCnt() {		return likeCnt;	}
	public void setLikeCnt(int likeCnt) {		this.likeCnt = likeCnt;	}
	public String getPostStat() {		return postStat;	}
	public void setPostStat(String postStat) {		this.postStat = postStat;	}
	
	public int getCategoryId() {		return categoryId;	}
	public void setCategoryId(int categoryId) {		this.categoryId = categoryId;	}
	public String getMemId() {		return memId;	}
	public void setMemId(String memId) {		this.memId = memId;	}
	
	/**
	 * @return 작성일이 당일이면 HH:mm / 아니면 YY/MM/DD로 시간을 반환
	 */
	public String getFormatedCreateAt() {
		LocalDateTime now = LocalDateTime.now();
		if(createAt.toLocalDate().equals(now.toLocalDate())) {
			return String.format("%02d:%02d", createAt.getHour(), createAt.getMinute());
		} else {
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yy/MM/dd");
			return createAt.toLocalDate().format(formatter);
		}
	}
	
	public String debugString() {
		Gson gson = LDTGson.create();
		return gson.toJson(this);
	}
}