package com.dongnesari.comm.boardGeneral.vo;

import java.time.LocalDateTime;

import com.dongnesari.comm.util.LDTGson;
import com.google.gson.Gson;

/**
 * 댓글 정보를 담는 VO (Value Object) 클래스입니다.<br>
 * REPLY 테이블과 매핑되며, 댓글의 생성 시에만 사용됩니다.
 * @author 송태호, 윤현준
 */
public class ReplyVO {
	
	private int replyId; // 댓글 고유번호
	private int postId; // 댓글이 달린 게시글 ID
	private String memId; // 댓글 작성자 고유번호 ( mem + 번호 )
	private Integer parentId; // 부모 댓글 ID (대댓글일 경우 사용, 없으면 null)
	private String replyContent; // 댓글 내용
	private LocalDateTime createAt; // 댓글 작성시각
	private String isDelete; // 삭제 여부 ("Y": 삭제됨, "N": 활성 상태)
	private int versionNow; // 현재 댓글의 최신 버전 번호
	
	public int getReplyId() {		return replyId;	}
	public void setReplyId(int replyId) {		this.replyId = replyId;	}
	public int getPostId() {		return postId;	}
	public void setPostId(int postId) {		this.postId = postId;	}
	public String getMemId() {		return memId;	}
	public void setMemId(String memId) {		this.memId = memId;	}
	public Integer getParentId() {		return parentId;	}
	public void setParentId(Integer parentId) {		this.parentId = parentId;	}
	public String getReplyContent() {		return replyContent;	}
	public void setReplyContent(String replyContent) {		this.replyContent = replyContent;	}
	public LocalDateTime getCreateAt() {		return createAt;	}
	public void setCreateAt(LocalDateTime createAt) {		this.createAt = createAt;	}
	public String getIsDelete() {		return isDelete;	}
	public void setIsDelete(String isDelete) {		this.isDelete = isDelete;	}
	public int getVersionNow() {		return versionNow;	}
	public void setVersionNow(int versionNow) {		this.versionNow = versionNow;	}
	
	public String debugString() {
		Gson gson = LDTGson.create();
		return gson.toJson(this);
	}
	
	public String toString() {
		Gson gson = LDTGson.create();
		return gson.toJson(this);
	}
}