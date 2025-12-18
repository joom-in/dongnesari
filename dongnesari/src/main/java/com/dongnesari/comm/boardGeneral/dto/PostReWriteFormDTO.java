package com.dongnesari.comm.boardGeneral.dto;

import java.util.List;

import com.dongnesari.comm.boardGeneral.vo.GenCategoryVO;
import com.dongnesari.comm.common.vo.CoordinateVO;
import com.dongnesari.comm.pic.vo.PictureVO;
import com.dongnesari.comm.util.PrettyLDTGson;
import com.google.gson.Gson;

public class PostReWriteFormDTO {
	private PostDetailDTO post; // 게시글 기본 정보.
	List<GenCategoryVO> categoryList; // 카테고리 변경 시 필요한 본인포함 형제 카테고리들
	private List<PictureVO> imgs; // 첨부했던 이미지들. 리팩토링 필요 : 그냥 PictureVO 주면 되잖음
	private CoordinateVO coordinateVO;
	
	public PostDetailDTO getPost() {		return post;	}
	public void setPost(PostDetailDTO post) {		this.post = post;	}
	public List<GenCategoryVO> getCategoryList() {		return categoryList;	}
	public void setCategoryList(List<GenCategoryVO> categoryList) {		this.categoryList = categoryList;	}
	public List<PictureVO> getImgs() {		return imgs;	}
	public void setImgs(List<PictureVO> imgs) {		this.imgs = imgs;	}
	public CoordinateVO getCoordinateVO() {		return coordinateVO;	}
	public void setCoordinateVO(CoordinateVO coordinateVO) {		this.coordinateVO = coordinateVO;	}
	
	public String toString() {
		Gson gson = PrettyLDTGson.create();
		return gson.toJson(this);
	}
	
	public String debugString() {
		Gson gson = PrettyLDTGson.create();
		return gson.toJson(this);
	}
}
