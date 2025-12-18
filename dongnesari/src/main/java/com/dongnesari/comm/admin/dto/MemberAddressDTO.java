package com.dongnesari.comm.admin.dto;

import com.google.gson.Gson;

/**
 * 회원 목록에서 보여줄 주소 정보를 담기 위한 전용 DTO 클래스<br>
 * baseAddr(기본 주소), plusAddr(상세 주소)만 포함
 */
public class MemberAddressDTO {
	private String baseAddr; // 예: "서울특별시 강남구 테헤란로 123"
	private String plusAddr; // 예: "301호"
	private String Zipcode;

	// 기본 생성자
	public MemberAddressDTO() {
	}

	// 생성자: baseAddr과 plusAddr을 한 번에 세팅할 때 사용
	public MemberAddressDTO(String baseAddr, String plusAddr) {
		this.baseAddr = baseAddr;
		this.plusAddr = plusAddr;
	}

	// Getter & Setter
	public String getBaseAddr() {
		return baseAddr;
	}

	public void setBaseAddr(String baseAddr) {
		this.baseAddr = baseAddr;
	}

	public String getPlusAddr() {
		return plusAddr;
	}

	public void setPlusAddr(String plusAddr) {
		this.plusAddr = plusAddr;
	}

	public String getZipcode() {
		return Zipcode;
	}

	public void setZipcode(String zipcode) {
		Zipcode = zipcode;
	}

	public String debugString() {
		Gson gson = new Gson();
		return gson.toJson(this);
	}
}
