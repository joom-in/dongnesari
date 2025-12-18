package com.dongnesari.comm.boardGeneral.dto.spaghetti;

import java.util.List;
import java.util.StringJoiner;

import com.dongnesari.comm.boardGeneral.dto.GeneralBoardDTO;
import com.dongnesari.comm.boardGeneral.dto.response.PaginationDTO;

/**
 * 어떤 게시판의 어떤 페이지를 보여달라고 요청했을 때<br>
 * 1. 게시판의 정보(고유번호, 이름, 하위카테고리들)<br>
 * 2. 요청했던 페이지<br>
 * 3. 1의 게시판의 2번째 페이지에 해당하는 "게시물 라벨"<br>
 * 을 반환하는 데 필요한 DTO 
 */
public class ReportBoardPageDTO {
	private GeneralBoardDTO generalBoardDTO;
	private List<ReportPostLabelDTO> postList;
	private Integer page;
	private String currentCategoryName;
	private PaginationDTO paginationDTO;
	
	
	public ReportBoardPageDTO() {}
	
	public ReportBoardPageDTO(GeneralBoardDTO gbDTO, List<ReportPostLabelDTO> list) {
		this.generalBoardDTO = gbDTO;
		this.postList = list;
	}
	
	public GeneralBoardDTO getGeneralBoardDTO() {		return generalBoardDTO;	}
	public void setGeneralBoardDTO(GeneralBoardDTO generalBoardDTO) {		this.generalBoardDTO = generalBoardDTO;	}
	public List<ReportPostLabelDTO> getPostList() {		return postList;	}
	public void setPostList(List<ReportPostLabelDTO> postList) {		this.postList = postList;	}
	public Integer getPage() {		return page;	}
	public void setPage(Integer page) {		this.page = page;	}
	public String getCurrentCategoryName() {		return currentCategoryName;	}
	public void setCurrentCategoryName(String currentCategoryName) {		this.currentCategoryName = currentCategoryName;	}
	public PaginationDTO getPaginationDTO() {		return paginationDTO;	}
	public void setPaginationDTO(PaginationDTO paginationDTO) {		this.paginationDTO = paginationDTO;
	}

	public String toString() {
		StringJoiner sj = new StringJoiner("\n");
		sj.add(generalBoardDTO.debugString());
		sj.add("페이지 번호 : " + page);
		for(ReportPostLabelDTO postLabel : postList) sj.add(postLabel.debugString());
		return sj.toString();
	}
}