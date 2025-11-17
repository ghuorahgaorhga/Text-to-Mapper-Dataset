package com.academic.entity;

import java.io.Serializable;

public class PublicationKeywordEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int pid;

	private int kid;

	public int getPid() {
		return pid;
	}

	public void setPid(int pid) {
		this.pid = pid;
	}

	public int getKid() {
		return kid;
	}

	public void setKid(int kid) {
		this.kid = kid;
	}

	@Override
	public String toString() {
		return "PublicationKeywordEntity{" +
			(pid != 0 ? "pid=" + pid + "," : "") +
			(kid != 0 ? "kid=" + kid + "," : "") +
			"}";
	}

}