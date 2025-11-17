package com.academic.entity;

import java.io.Serializable;

public class DomainConferenceEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int cid;

	private int did;

	public int getCid() {
		return cid;
	}

	public void setCid(int cid) {
		this.cid = cid;
	}

	public int getDid() {
		return did;
	}

	public void setDid(int did) {
		this.did = did;
	}

	@Override
	public String toString() {
		return "DomainConferenceEntity{" +
			(cid != 0 ? "cid=" + cid + "," : "") +
			(did != 0 ? "did=" + did + "," : "") +
			"}";
	}

}