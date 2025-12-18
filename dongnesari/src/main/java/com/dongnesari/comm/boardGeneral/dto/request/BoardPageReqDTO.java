package com.dongnesari.comm.boardGeneral.dto.request;

import com.dongnesari.comm.util.LDTGson;
import com.google.gson.Gson;

/**
 * 클라이언트가 게시판 페이지를 요청할 때 제공하는 데이터를<br>
 * 컨트롤러에서 받아<br>
 * Service로 전달할 때 사용하는 DTO.
 */
public class BoardPageReqDTO {
	private String boardName;
	private String categoryName;
	private String pageStr;
	private String keyword;
	private String type;
	private String onlyNeighbor;
	
	public BoardPageReqDTO() {}
	
	public BoardPageReqDTO(String boardName, String categoryName, String pageStr, String keyword, String type) {
		this.boardName = boardName;
		this.categoryName = categoryName;
		this.pageStr = pageStr;
		this.keyword = keyword;
		this.type = type;
	}
	
	public BoardPageReqDTO(String boardName, String categoryName, String pageStr, String keyword, String type, String onlyNeighbor) {
		this.boardName = boardName;
		this.categoryName = categoryName;
		this.pageStr = pageStr;
		this.keyword = keyword;
		this.type = type;
		this.onlyNeighbor = onlyNeighbor;
	}
	
	public String getBoardName() {		return boardName;	}
	public void setBoardName(String boardName) {		this.boardName = boardName;	}
	public String getCategoryName() {		return categoryName;	}
	public void setCategoryName(String categoryName) {		this.categoryName = categoryName;	}
	public String getPageStr() {		return pageStr;	}
	public void setPageStr(String pageStr) {		this.pageStr = pageStr;	}
	public String getKeyword() {		return keyword;	}
	public void setKeyword(String keyword) {		this.keyword = keyword;	}
	public String getType() {		return type;	}
	public void setType(String type) {		this.type = type;	}
	public String getOnlyNeighbor() {		return onlyNeighbor;	}
	public void setOnlyNeighbor(String onlyNeighbor) {		this.onlyNeighbor = onlyNeighbor;	}

	public String toString() {
		Gson gson = LDTGson.create();
		return gson.toJson(this);
	}
}