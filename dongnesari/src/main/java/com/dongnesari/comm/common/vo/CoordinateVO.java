package com.dongnesari.comm.common.vo;

import com.dongnesari.comm.util.LDTGson;
import com.google.gson.Gson;

public class CoordinateVO {
	private Integer coordId;
	private Double lati;
	private Double longi;
	private String isUsing;
	
	public Integer getCoordId() {		return coordId;	}
	public void setCoordId(Integer coordId) {		this.coordId = coordId;	}
	public Double getLati() {		return lati;	}
	public void setLati(Double lati) {		this.lati = lati;	}
	public Double getLongi() {		return longi;	}
	public void setLongi(Double longi) {		this.longi = longi;	}
	public String getIsUsing() {		return isUsing;	}
	public void setIsUsing(String isUsing) {		this.isUsing = isUsing;	}
	
	public String toString() {
		Gson gson = LDTGson.create();
		return gson.toJson(this);
	}
}