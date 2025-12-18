package com.dongnesari.comm.member.vo;

import com.google.gson.Gson;

public class NeighborVO {
	private String memId;
	private String neighborJson;
	
	public String getMemId() {		return memId;	}
	public void setMemId(String memId) {		this.memId = memId;	}
	public String getNeighborJson() {		return neighborJson;	}
	public void setNeighborJson(String neighborJson) {		this.neighborJson = neighborJson;	}
	
	public String debugString() {
	    Gson gson = new Gson();
	    return gson.toJson(this);
	}
	
	public String toString() {
	    Gson gson = new Gson();
	    return gson.toJson(this);
	}
}