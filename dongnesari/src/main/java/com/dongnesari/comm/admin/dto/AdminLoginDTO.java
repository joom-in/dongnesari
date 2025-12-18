package com.dongnesari.comm.admin.dto;

import com.google.gson.Gson;

public class AdminLoginDTO {
	private String admLoginId;   // 관리자 로그인 아이디
	private String admPw;	     // 관리자 비밀번호
	
	
	public String getAdmLoginId() {	return admLoginId;	}
	public void setAdmLoginId(String admLoginId) { this.admLoginId = admLoginId; }
	public String getAdmPw() { return admPw; }
	public void setAdmPw(String admPw) { this.admPw = admPw; }
	
	public String debugString() {
		Gson gson = new Gson();
		return gson.toJson(this);
	}
	
	
	
}
