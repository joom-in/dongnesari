package com.dongnesari.comm.member.dto;

import com.dongnesari.comm.util.LDTGson;

public class PwResetDTO {
    private String loginId;
    private String email;

    public PwResetDTO() {}

    public PwResetDTO(String loginId, String email) {
        this.loginId = loginId;
        this.email = email;
    }

    public String getLoginId() {        return loginId;    }
    public void setLoginId(String loginId) {        this.loginId = loginId;    }
    public String getEmail() {        return email;    }
    public void setEmail(String email) {        this.email = email;    }

    public String toString() {
    	return LDTGson.create().toJson(this);
    }
    
    public String debugString() {
        return LDTGson.create().toJson(this);
    }
}