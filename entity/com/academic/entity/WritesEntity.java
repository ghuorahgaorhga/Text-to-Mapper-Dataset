package com.academic.entity;

import java.io.Serializable;

public class WritesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int aid;

	private int pid;

	public int getAid() {
		return aid;
	}

	public void setAid(int aid) {
		this.aid = aid;
	}

	public int getPid() {
		return pid;
	}

	public void setPid(int pid) {
		this.pid = pid;
	}

	@Override
	public String toString() {
		return "WritesEntity{" +
			(aid != 0 ? "aid=" + aid + "," : "") +
			(pid != 0 ? "pid=" + pid + "," : "") +
			"}";
	}

}