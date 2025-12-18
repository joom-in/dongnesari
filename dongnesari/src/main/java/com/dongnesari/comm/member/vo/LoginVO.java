package com.dongnesari.comm.member.vo;

import com.google.gson.Gson;

public class LoginVO {
    private String memId;
    private String nickname;
    private String role;

    public LoginVO() {}

    public LoginVO(String memId, String nickname, String role) {
        this.memId = memId;
        this.nickname = nickname;
        this.role = role;
    }

    public String getMemId() {        return memId;    }
    public void setMemId(String memId) {        this.memId = memId;    }
    public String getNickname() {        return nickname;    }
    public void setNickname(String nickname) {        this.nickname = nickname;    }
    public String getRole() {        return role;    }
    public void setRole(String role) {        this.role = role;    }

    public String debugString() {
	    Gson gson = new Gson();
	    return gson.toJson(this);
	}
	
	public String toString() {
	    Gson gson = new Gson();
	    return gson.toJson(this);
	}
}
