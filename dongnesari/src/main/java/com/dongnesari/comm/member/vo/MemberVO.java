package com.dongnesari.comm.member.vo;

import java.time.LocalDateTime;

import com.dongnesari.comm.common.vo.AddressVO;
import com.dongnesari.comm.util.LDTGson;

/**
 * 회원 전체 정보 VO 클래스입니다.
 * 회원의 ID, 로그인 정보, 개인정보, 주소, 인증 정보 등을 포함합니다.
 *
 * <p>기존 BaseProfileVO 상속 대신, 필요한 모든 필드와 메서드를 이 클래스에 정의합니다.</p>
 *
 * @author 윤현준
 */
public class MemberVO {
    /** 회원 ID */
    private String memId;
    /** 로그인 ID */
    private String loginId;
    /** 비밀번호 */
    private String password;
    /** 이름 */
    private String name;
    /** 닉네임 */
    private String nickname;
    /** 이메일 */
    private String email;
    /** 휴대폰 번호 */
    private String phoneNum;
    /** 가입 일시 */
    private LocalDateTime joinAt;
    /** 주소 VO */
    private AddressVO address;
    /** 카카오 ID */
    private String kakaoId;
    /** 인증 제공자 */
    private String authProvider;
    /** 프로필 소개 */
    private String bio;
    /** 프로필 사진 순서 */
    private int picOrder;
    /** 주소 시퀀스 ID */
    private int addrId;
    
    

    /**
     * 기본 생성자.
     */
    public MemberVO() {
        // 기본 초기화
    }

    // --- Getters & Setters ---
    /** @return 회원 ID */
    public String getMemId() { return memId; }
    /** @param memId 회원 ID 설정 */
    public void setMemId(String memId) { this.memId = memId; }

    /** @return 로그인 ID */
    public String getLoginId() { return loginId; }
    /** @param loginId 로그인 ID 설정 */
    public void setLoginId(String loginId) { this.loginId = loginId; }

    /** @return 비밀번호 */
    public String getPassword() { return password; }
    /** @param password 비밀번호 설정 */
    public void setPassword(String password) { this.password = password; }

    /** @return 이름 */
    public String getName() { return name; }
    /** @param name 이름 설정 */
    public void setName(String name) { this.name = name; }

    /** @return 닉네임 */
    public String getNickname() { return nickname; }
    /** @param nickname 닉네임 설정 */
    public void setNickname(String nickname) { this.nickname = nickname; }

    /** @return 이메일 */
    public String getEmail() { return email; }
    /** @param email 이메일 설정 */
    public void setEmail(String email) { this.email = email; }

    /** @return 휴대폰 번호 */
    public String getPhoneNum() { return phoneNum; }
    /** @param phoneNum 휴대폰 번호 설정 */
    public void setPhoneNum(String phoneNum) { this.phoneNum = phoneNum; }

    /** @return 가입 일시 */
    public LocalDateTime getJoinAt() { return joinAt; }
    /** @param joinAt 가입 일시 설정 */
    public void setJoinAt(LocalDateTime joinAt) { this.joinAt = joinAt; }

    /** @return 주소 VO */
    public AddressVO getAddress() { return address; }
    /** @param address 주소 VO 설정 */
    public void setAddress(AddressVO address) { this.address = address; }

    /** @return 카카오 ID */
    public String getKakaoId() { return kakaoId; }
    /** @param kakaoId 카카오 ID 설정 */
    public void setKakaoId(String kakaoId) { this.kakaoId = kakaoId; }

    /** @return 인증 제공자 */
    public String getAuthProvider() { return authProvider; }
    /** @param authProvider 인증 제공자 설정 */
    public void setAuthProvider(String authProvider) { this.authProvider = authProvider; }

    /** @return 프로필 소개 */
    public String getBio() { return bio; }
    /** @param bio 프로필 소개 설정 */
    public void setBio(String bio) { this.bio = bio; }

    /** @return 프로필 사진 순서 */
    public int getPicOrder() { return picOrder; }
    /** @param picOrder 프로필 사진 순서 설정 */
    public void setPicOrder(int picOrder) { this.picOrder = picOrder; }
    
    public int getAddrId() { return addrId; }
    public void setAddrId(int addrId) { this.addrId = addrId; }

    
    public String toString() {
    	return LDTGson.create().toJson(this);
    }
    
    public String debugString() {
        return LDTGson.create().toJson(this);
    }   
}