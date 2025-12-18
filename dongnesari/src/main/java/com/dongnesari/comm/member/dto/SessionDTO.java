package com.dongnesari.comm.member.dto;

import java.util.Set;

import com.dongnesari.comm.common.vo.AddressVO;
import com.google.gson.Gson;

/**
 * 로그인 성공 후 세션에 저장될 사용자 정보 DTO 클래스입니다.
 * 세션 관리, 권한 체크, 좋아요 작성 등 다양한 기능에서 활용됩니다.
 *
 * @author 윤현준
 */
public class SessionDTO {
    private String memId;
    private String loginId;
    private String name;
    private String nickname;
    private String kakaoId;
    private Integer picOrder;
    private String picDir;
    
    private Integer addrId; // 로그인할 때 컬럼에서 가져오기
    private AddressVO addressVO; // 로그인 성공한 후 넣기
    private Set<String> neighborSet;

    public SessionDTO() {}

    public String getMemId() {        return memId;    }
    public void setMemId(String memId) {        this.memId = memId;    }
    public String getLoginId() {        return loginId;    }
    public void setLoginId(String loginId) {        this.loginId = loginId;    }
    public String getName() {        return name;    }
    public void setName(String name) {        this.name = name;    }
    public String getNickname() {        return nickname;    }
    public void setNickname(String nickname) {        this.nickname = nickname;    }
    public String getKakaoId() {        return kakaoId;    }
    public void setKakaoId(String kakaoId) {        this.kakaoId = kakaoId;    }
    public Integer getPicOrder() {        return picOrder;    }
    public void setPicOrder(Integer picOrder) {        this.picOrder = picOrder;    }
    public String getPicDir() {        return picDir;    }
    public void setPicDir(String picDir) {        this.picDir = picDir;    }
    public Integer getAddrId() {		return addrId;	}
	public void setAddrId(Integer addrId) {		this.addrId = addrId;	}
	public AddressVO getAddressVO() {		return addressVO;	}
	public void setAddressVO(AddressVO addressVO) {		this.addressVO = addressVO;	}
	public Set<String> getNeighborSet() {		return neighborSet;	}
	public void setNeighborSet(Set<String> neighborSet) {		this.neighborSet = neighborSet;	}

	public String debugString() {
	    Gson gson = new Gson();
	    return gson.toJson(this);
	}
	
	public String toString() {
	    Gson gson = new Gson();
	    return gson.toJson(this);
	}
}