package com.academic.entity;

import java.io.Serializable;

public class DomainAuthorEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int aid;

	private int did;

	public int getAid() {
		return aid;
	}

	public void setAid(int aid) {
		this.aid = aid;
	}

	public int getDid() {
		return did;
	}

	public void setDid(int did) {
		this.did = did;
	}

	@Override
	public String toString() {
		return "DomainAuthorEntity{" +
			(aid != 0 ? "aid=" + aid + "," : "") +
			(did != 0 ? "did=" + did + "," : "") +
			"}";
	}

}