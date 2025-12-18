package com.dongnesari.comm.member.dto;

import com.dongnesari.comm.util.LDTGson;

public class ChangePasswordDTO {
	
	private String memId;          // 로그인한 회원 ID
    private String oldPassword;    // 입력받은 기존 비밀번호
    private String newPassword;    // 입력받은 새 비밀번호
    private String loginId;
	public String getMemId() {
		return memId;
	}
	public void setMemId(String memId) {
		this.memId = memId;
	}
	public String getOldPassword() {
		return oldPassword;
	}
	public void setOldPassword(String oldPassword) {
		this.oldPassword = oldPassword;
	}
	public String getNewPassword() {
		return newPassword;
	}
	public void setNewPassword(String newPassword) {
		this.newPassword = newPassword;
	}
	
	public String getLoginId() {
        return loginId;
    }

    public void setLoginId(String loginId) {
        this.loginId = loginId;
    }
    
	public String debugString() {
        return LDTGson.create().toJson(this);
    }
	
	public String toString() {
		return LDTGson.create().toJson(this);
	}
    

}
