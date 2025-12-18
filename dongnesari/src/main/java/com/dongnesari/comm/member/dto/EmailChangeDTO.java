package com.dongnesari.comm.member.dto;

public class EmailChangeDTO {
    private String newEmail;  // 바꿀 이메일
    private String code;      // 인증 코드

    public String getNewEmail() {
        return newEmail;
    }
    public void setNewEmail(String newEmail) {
        this.newEmail = newEmail;
    }
    public String getCode() {
        return code;
    }
    public void setCode(String code) {
        this.code = code;
    }
}