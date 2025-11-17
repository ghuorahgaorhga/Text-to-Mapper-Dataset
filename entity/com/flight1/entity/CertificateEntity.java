package com.flight1.entity;

import java.io.Serializable;

public class CertificateEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private Double eid;

	private Double aid;

	public Double getEid() {
		return eid;
	}

	public void setEid(Double eid) {
		this.eid = eid;
	}

	public Double getAid() {
		return aid;
	}

	public void setAid(Double aid) {
		this.aid = aid;
	}

	@Override
	public String toString() {
		return "CertificateEntity{" +
			(eid != null ? " eid=" + eid + "," : "") +
			(aid != null ? " aid=" + aid + "," : "") +
			"}";
	}

}