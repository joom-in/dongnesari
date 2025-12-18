package com.dongnesari.comm.boardGeneral.dto;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import com.dongnesari.comm.util.LDTGson;
import com.google.gson.Gson;

/**
 * 게시글 하단에 달릴, 출력용 닉네임 등이 포함된 DTO
 * 댓글에 달린 좋아요 등 추가 기능을 위해 VO와 분리함
 * @author 송태호, 윤현준 
 */
public class ReplyDetailDTO {
	private int replyId; // 댓글 고유번호
	private int postId; // 댓글이 달린 게시글 ID
	private String memId; // 댓글 작성자 고유번호 ( mem + 번호 )
	private String nickname; // 댓글 작성사 닉네임
	private Integer parentId; // 부모 댓글 ID (대댓글일 경우 사용, 없으면 null)
	private String content; // 댓글 내용
	private LocalDateTime createAt; // 댓글 작성시각
	private String isDelete; // 삭제 여부 ("Y": 삭제됨, "N": 활성 상태)
	private int versionNow; // 현재 댓글의 최신 버전 번호
	
	private boolean isMyReply; // 내 댓글인지 확인해서 삭제 버튼 달아주기 위함
	
	public int getReplyId() {		return replyId;	}
	public void setReplyId(int replyId) {		this.replyId = replyId;	}
	public int getPostId() {		return postId;	}
	public void setPostId(int postId) {		this.postId = postId;	}
	public String getMemId() {		return memId;	}
	public void setMemId(String memId) {		this.memId = memId;	}
	public String getNickname() {		return nickname;	}
	public void setNickname(String nickname) {		this.nickname = nickname;	}
	public Integer getParentId() {		return parentId;	}
	public void setParentId(Integer parentId) {		this.parentId = parentId;	}
	public String getContent() {		return content;	}
	public void setContent(String content) {		this.content = content;	}
	public LocalDateTime getCreateAt() {		return createAt;	}
	public void setCreateAt(LocalDateTime createAt) {		this.createAt = createAt;	}
	public String getIsDelete() {		return isDelete;	}
	public void setIsDelete(String isDelete) {		this.isDelete = isDelete;	}
	public int getVersionNow() {		return versionNow;	}
	public void setVersionNow(int versionNow) {		this.versionNow = versionNow;	}
	
	public boolean getIsMyReply() {return isMyReply;	}
	public void setIsMyReply(boolean isMyReply) {this.isMyReply = isMyReply;}
	
	/**
	 * 작성일이 오늘이면 HH:mm, 오늘이 아니면 YY/MM/DD 형식으로 바꿔주는 메서드.
	 * @return 바뀐 날짜 데이터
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
	
	public String toString() {
		Gson gson = LDTGson.create();
		return gson.toJson(this);
	}
}