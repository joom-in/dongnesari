package com.dongnesari.comm.member.dto;

import com.dongnesari.comm.util.LDTGson;

/**
 * 로그인 요청용 DTO 클래스입니다.
 * 로그인 화면에서 입력받은 로그인 ID와 비밀번호를 전달합니다.
 * 
 * @author 윤현준
 */
public class LoginDTO {
    /** 로그인 ID */
    private String loginId;
    /** 비밀번호 */
    private String password;

    /**
     * 기본 생성자
     */
    public LoginDTO() {
        // 기본 생성자
    }

    /**
     * 전체 필드 초기화 생성자
     * 
     * @param loginId  로그인 ID
     * @param password 비밀번호
     */
    public LoginDTO(String loginId, String password) {
        this.loginId = loginId;
        this.password = password;
    }

    // --- Getters & Setters ---
    /**
     * @return 로그인 ID
     */
    public String getLoginId() {
        return loginId;
    }

    /**
     * @param loginId 로그인 ID 설정
     */
    public void setLoginId(String loginId) {
        this.loginId = loginId;
    }

    /**
     * @return 비밀번호
     */
    public String getPassword() {
        return password;
    }

    /**
     * @param password 비밀번호 설정
     */
    public void setPassword(String password) {
        this.password = password;
    }

    /**
     * 디버그용 JSON 문자열을 반환합니다.
     * 
     * @return 현재 객체를 JSON 형식으로 변환한 문자열
     */
    public String debugString() {
        return LDTGson.create().toJson(this);
    }
}
