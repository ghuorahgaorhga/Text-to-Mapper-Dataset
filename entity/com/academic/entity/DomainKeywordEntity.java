package com.academic.entity;

import java.io.Serializable;

public class DomainKeywordEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int did;

	private int kid;

	public int getDid() {
		return did;
	}

	public void setDid(int did) {
		this.did = did;
	}

	public int getKid() {
		return kid;
	}

	public void setKid(int kid) {
		this.kid = kid;
	}

	@Override
	public String toString() {
		return "DomainKeywordEntity{" +
			(did != 0 ? "did=" + did + "," : "") +
			(kid != 0 ? "kid=" + kid + "," : "") +
			"}";
	}

}