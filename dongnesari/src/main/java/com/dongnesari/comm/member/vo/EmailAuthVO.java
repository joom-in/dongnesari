package com.dongnesari.comm.member.vo;

import java.time.LocalDateTime;
import com.dongnesari.comm.util.LDTGson;

/**
 * 이메일 인증 정보를 담는 VO 클래스입니다.
 * 인증 코드 발송, 토큰 관리, 만료 일시 등을 관리합니다.
 *
 * @author 윤현준
 */
public class EmailAuthVO {
    /** 인증 시퀀스 ID */
    private int seqId;
    /** 이메일 주소 */
    private String email;
    /** 인증 코드 */
    private String code;
    /** 만료 일시 */
    private LocalDateTime expireAt;
    /** 인증 확인 여부 (Y/N) */
    private String verified;
    /** 인증 토큰 */
    private String authToken;

    /**
     * 기본 생성자
     */
    public EmailAuthVO() {
        // 기본 생성자
    }

    /**
     * 필수 필드 초기화 생성자
     * @param email 이메일 주소
     * @param code 인증 코드
     * @param authToken 인증 토큰
     */
    public EmailAuthVO(String email, String code, String authToken) {
        this.email = email;
        this.code = code;
        this.authToken = authToken;
    }

    // --- Getters & Setters ---
    /**
     * @return 인증 시퀀스 ID
     */
    public int getSeqId() {
        return seqId;
    }

    /**
     * @param seqId 인증 시퀀스 ID 설정
     */
    public void setSeqId(int seqId) {
        this.seqId = seqId;
    }

    /**
     * @return 이메일 주소
     */
    public String getEmail() {
        return email;
    }

    /**
     * @param email 이메일 주소 설정
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * @return 인증 코드
     */
    public String getCode() {
        return code;
    }

    /**
     * @param code 인증 코드 설정
     */
    public void setCode(String code) {
        this.code = code;
    }

    /**
     * @return 만료 일시
     */
    public LocalDateTime getExpireAt() {
        return expireAt;
    }

    /**
     * @param expireAt 만료 일시 설정
     */
    public void setExpireAt(LocalDateTime expireAt) {
        this.expireAt = expireAt;
    }

    /**
     * @return 인증 확인 여부 (Y/N)
     */
    public String getVerified() {
        return verified;
    }

    /**
     * @param verified 인증 확인 여부 설정
     */
    public void setVerified(String verified) {
        this.verified = verified;
    }

    /**
     * @return 인증 토큰
     */
    public String getAuthToken() {
        return authToken;
    }

    /**
     * @param authToken 인증 토큰 설정
     */
    public void setAuthToken(String authToken) {
        this.authToken = authToken;
    }

    /**
     * 디버그용 JSON 문자열을 반환합니다.
     * @return 현재 객체를 JSON 형식으로 변환한 문자열
     */
    public String debugString() {
        return LDTGson.create().toJson(this);
    }
}