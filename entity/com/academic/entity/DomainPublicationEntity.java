package com.academic.entity;

import java.io.Serializable;

public class DomainPublicationEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int did;

	private int pid;

	public int getDid() {
		return did;
	}

	public void setDid(int did) {
		this.did = did;
	}

	public int getPid() {
		return pid;
	}

	public void setPid(int pid) {
		this.pid = pid;
	}

	@Override
	public String toString() {
		return "DomainPublicationEntity{" +
			(did != 0 ? "did=" + did + "," : "") +
			(pid != 0 ? "pid=" + pid + "," : "") +
			"}";
	}

}