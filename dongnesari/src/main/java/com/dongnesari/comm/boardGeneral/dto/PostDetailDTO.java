package com.dongnesari.comm.boardGeneral.dto;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import com.dongnesari.comm.boardGeneral.vo.ReportPostVO;
import com.dongnesari.comm.common.vo.CoordinateVO;
import com.dongnesari.comm.pic.vo.PictureVO;
import com.dongnesari.comm.util.LDTGson;
import com.google.gson.Gson;

/**
 * 게시글 상세보기 화면에 필요한 모든 것을 담은 DTO
 * @author 송태호 
 */
public class PostDetailDTO {
	Integer boardId;
	String boardName;
	Integer categoryId;
	String categoryName;
	Integer postId;
	String postTitle;
	String content;
	Integer coordId;
	double lati; // 리팩토링 : 이거 필요없는거같은데? 밑에 coord에 저장되어있을거아님.
	double longi; // 리팩토링 : 이거 필요없는거같은데?
	String memId;
	String loginId;
	String nickname;
	Integer picBundleId;
	String videoLink;
	LocalDateTime createAt;
	String postStat;
	Integer versionNow;
	Integer likeCnt;
	Integer replyCnt;
	Integer viewCnt;
	Integer scrapCnt;
	
	private boolean isAuthor;
	private boolean isLike;
	private List<PictureVO> imgInfos;
	private List<ReplyDetailDTO> replyList;
	private CoordinateVO coord;
	private ReportPostVO reportPost;
	
	//스크랩 추가.. - 김주민....
	private boolean isScrapped;
	public boolean getIsScrapped() {return isScrapped;}
	public void setIsScrapped(boolean isScrapped) {this.isScrapped = isScrapped;}
	
	public Integer getBoardId() {		return boardId;	}
	public void setBoardId(Integer boardId) {		this.boardId = boardId;	}
	public String getBoardName() {		return boardName;	}
	public void setBoardName(String boardName) {		this.boardName = boardName;	}
	public Integer getCategoryId() {		return categoryId;	}
	public void setCategoryId(Integer categoryId) {		this.categoryId = categoryId;	}
	public String getCategoryName() {		return categoryName;	}
	public void setCategoryName(String categoryName) {		this.categoryName = categoryName;	}
	public Integer getPostId() {		return postId;	}
	public void setPostId(Integer postId) {		this.postId = postId;	}
	public String getPostTitle() {		return postTitle;	}
	public void setPostTitle(String postTitle) {		this.postTitle = postTitle;	}
	public String getContent() {		return content;	}
	public void setContent(String content) {		this.content = content;	}
	public Integer getCoordId() {		return coordId;	}
	public void setCoordId(Integer coordId) {		this.coordId = coordId;	}
	public double getLati() {		return lati;	}
	public void setLati(double lati) {		this.lati = lati;	}
	public double getLongi() {		return longi;	}
	public void setLongi(double longi) {		this.longi = longi;	}
	public String getMemId() {		return memId;	}
	public void setMemId(String memId) {		this.memId = memId;	}
	public String getLoginId() {		return loginId;	}
	public void setLoginId(String loginId) {		this.loginId = loginId;	}
	public String getNickname() {		return nickname;	}
	public void setNickname(String nickname) {		this.nickname = nickname;	}
	public Integer getPicBundleId() {		return picBundleId;	}
	public void setPicBundleId(Integer picBundleId) {		this.picBundleId = picBundleId;	}
	public String getVideoLink() {		return videoLink;	}
	public void setVideoLink(String videoLink) {		this.videoLink = videoLink;	}
	public LocalDateTime getCreateAt() {		return createAt;	}
	public void setCreateAt(LocalDateTime createAt) {		this.createAt = createAt;	}
	public String getPostStat() {		return postStat;	}
	public void setPostStat(String postStat) {		this.postStat = postStat;	}
	public Integer getVersionNow() {		return versionNow;	}
	public void setVersionNow(Integer versionNow) {		this.versionNow = versionNow;	}
	public Integer getLikeCnt() {		return likeCnt;	}
	public void setLikeCnt(Integer likeCnt) {		this.likeCnt = likeCnt;	}
	public Integer getReplyCnt() {		return replyCnt;	}
	public void setReplyCnt(Integer replyCnt) {		this.replyCnt = replyCnt;	}
	public Integer getViewCnt() {		return viewCnt;	}
	public void setViewCnt(Integer viewCnt) {		this.viewCnt = viewCnt;	}
	public Integer getScrapCnt() {		return scrapCnt;	}
	public void setScrapCnt(Integer scrapCnt) {		this.scrapCnt = scrapCnt;	}
	public void setAuthor(boolean isAuthor) {		this.isAuthor = isAuthor;	}
	public void setLike(boolean isLike) {		this.isLike = isLike;	}
	
	public boolean getIsAuthor() {		return isAuthor;	}
	public void setIsAuthor(boolean isAuthor) {		this.isAuthor = isAuthor;	}
	public boolean getIsLike() {		return isLike;	}
	public void setIsLike(boolean isLike) {		this.isLike = isLike;	}
	public List<PictureVO> getImgInfos() {		return imgInfos;	}
	public void setImgInfos(List<PictureVO> imgInfos) {		this.imgInfos = imgInfos;	}
	public List<ReplyDetailDTO> getReplyList() {		return replyList;	}
	public void setReplyList(List<ReplyDetailDTO> replyList) {		this.replyList = replyList;	}
	public CoordinateVO getCoord() {		return coord;	}
	public void setCoord(CoordinateVO coord) {		this.coord = coord;	}
	public ReportPostVO getReportPost() {		return reportPost;	}
	public void setReportPost(ReportPostVO reportPost) {		this.reportPost = reportPost;	}
	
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