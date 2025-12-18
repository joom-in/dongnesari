package com.dongnesari.comm.boardGeneral.dto;

import java.util.List;

import com.dongnesari.comm.boardGeneral.vo.GenCategoryVO;
import com.dongnesari.comm.util.LDTGson;
import com.google.gson.Gson;

public class GeneralBoardDTO {
	private int boardId;
	private String boardName;
	private List<GenCategoryVO> categories;
	
	public int getBoardId() {		return boardId;	}
	public void setBoardId(int boardId) {		this.boardId = boardId;	}
	public String getBoardName() {		return boardName;	}
	public void setBoardName(String boardName) {		this.boardName = boardName;	}	
	public List<GenCategoryVO> getCategories() {		return categories;	}
	public void setCategories(List<GenCategoryVO> categories) {		this.categories = categories;	}
	
	public String debugString() {
		Gson gson = LDTGson.create();
		return gson.toJson(this);
	}
}