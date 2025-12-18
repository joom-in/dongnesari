package com.dongnesari.comm.admin.dto;

import com.dongnesari.comm.boardGeneral.dto.PostDetailDTO;
import com.dongnesari.comm.boardSpecific.dto.ReportDetailDTO;
import com.dongnesari.comm.member.dto.UserProfileDTO;
import com.dongnesari.comm.util.LDTGson;
import com.google.gson.Gson;

public class AdminReportDetailDTO {
	
	private ReportDetailDTO reportDetailDTO;
	private String type;
	
	private PostDetailDTO postDetailDTO; // 신고대상이 게시글이나 댓글일때 들어가용
	private UserProfileDTO userProfileDTO; // 신고대상이 회원일때 들어가용
    
	public ReportDetailDTO getReportDetailDTO() {		return reportDetailDTO;	}
	public void setReportDetailDTO(ReportDetailDTO reportDetailDTO) {		this.reportDetailDTO = reportDetailDTO;	}
	public String getType() {		return type;	}
	public void setType(String type) {		this.type = type;	}
	
	public PostDetailDTO getPostDetailDTO() {		return postDetailDTO;	}
	public void setPostDetailDTO(PostDetailDTO postDetailDTO) {		this.postDetailDTO = postDetailDTO;	}
	public UserProfileDTO getUserProfileDTO() {		return userProfileDTO;	}
	public void setUserProfileDTO(UserProfileDTO userProfileDTO) {		this.userProfileDTO = userProfileDTO;
	}
	public String toString() {
		Gson gson = LDTGson.create();
		return gson.toJson(this);
	}
	
	public String debugString() {
		Gson gson = LDTGson.create();
		return gson.toJson(this);
	}
}