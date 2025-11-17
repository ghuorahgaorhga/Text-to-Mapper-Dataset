package com.flight4.entity;

import java.io.Serializable;

public class RoutesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int rid;

	private int dstApid;

	private String dstAp;

	private long srcApid;

	private String srcAp;

	private long alid;

	private String airline;

	private String codeshare;

	private AirlinesEntity airlinesEntity;

	private AirportsEntity airportsEntity;

	public int getRid() {
		return rid;
	}

	public void setRid(int rid) {
		this.rid = rid;
	}

	public int getDstApid() {
		return dstApid;
	}

	public void setDstApid(int dstApid) {
		this.dstApid = dstApid;
	}

	public String getDstAp() {
		return dstAp;
	}

	public void setDstAp(String dstAp) {
		this.dstAp = dstAp;
	}

	public long getSrcApid() {
		return srcApid;
	}

	public void setSrcApid(long srcApid) {
		this.srcApid = srcApid;
	}

	public String getSrcAp() {
		return srcAp;
	}

	public void setSrcAp(String srcAp) {
		this.srcAp = srcAp;
	}

	public long getAlid() {
		return alid;
	}

	public void setAlid(long alid) {
		this.alid = alid;
	}

	public String getAirline() {
		return airline;
	}

	public void setAirline(String airline) {
		this.airline = airline;
	}

	public String getCodeshare() {
		return codeshare;
	}

	public void setCodeshare(String codeshare) {
		this.codeshare = codeshare;
	}

	public AirlinesEntity getAirlinesEntity() {
		return airlinesEntity;
	}

	public void setAirlinesEntity(AirlinesEntity airlinesEntity) {
		this.airlinesEntity = airlinesEntity;
	}

	public AirportsEntity getAirportsEntity() {
		return airportsEntity;
	}

	public void setAirportsEntity(AirportsEntity airportsEntity) {
		this.airportsEntity = airportsEntity;
	}

	@Override
	public String toString() {
		return "RoutesEntity{" +
			(rid != 0 ? "rid=" + rid + "," : "") +
			(dstApid != 0 ? "dstApid=" + dstApid + "," : "") +
			(dstAp != null ? " dstAp=" + dstAp + "," : "") +
			(srcApid != 0 ? "srcApid=" + srcApid + "," : "") +
			(srcAp != null ? " srcAp=" + srcAp + "," : "") +
			(alid != 0 ? "alid=" + alid + "," : "") +
			(airline != null ? " airline=" + airline + "," : "") +
			(codeshare != null ? " codeshare=" + codeshare + "," : "") +
			(airlinesEntity != null ? " airlinesEntity=" + airlinesEntity + "," : "") +
			(airportsEntity != null ? " airportsEntity=" + airportsEntity + "," : "") +
			"}";
	}

}