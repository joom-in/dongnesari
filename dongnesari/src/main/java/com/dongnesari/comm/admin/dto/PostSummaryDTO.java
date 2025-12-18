package com.dongnesari.comm.admin.dto;

public class PostSummaryDTO {
	 private int postId;
	    private String postTitle;
	    private String nickname;      // 회원 닉네임
	    private String categoryName;  // 카테고리명
	    private int viewCount;
	    private int likeCount;
	    private int replyCount;
	    private String createAt;   //날짜 문자열
	    
	    
	    
	    
		public int getPostId() {
			return postId;
		}
		public void setPostId(int postId) {
			this.postId = postId;
		}
		public String getPostTitle() {
			return postTitle;
		}
		public void setPostTitle(String postTitle) {
			this.postTitle = postTitle;
		}
		public String getNickname() {
			return nickname;
		}
		public void setNickname(String nickname) {
			this.nickname = nickname;
		}
		public String getCategoryName() {
			return categoryName;
		}
		public void setCategoryName(String categoryName) {
			this.categoryName = categoryName;
		}
		public int getViewCount() {
			return viewCount;
		}
		public void setViewCount(int viewCount) {
			this.viewCount = viewCount;
		}
		public int getLikeCount() {
			return likeCount;
		}
		public void setLikeCount(int likeCount) {
			this.likeCount = likeCount;
		}
		public int getReplyCount() {
			return replyCount;
		}
		public void setReplyCount(int replyCount) {
			this.replyCount = replyCount;
		}
		public String getCreateAt() {
			return createAt;
		}
		public void setCreateAt(String createAt) {
			this.createAt = createAt;
		}
    
    
  
    
    
}
