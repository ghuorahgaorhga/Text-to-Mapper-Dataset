package com.activity1.entity;

import java.io.Serializable;

public class ParticipatesInEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int stuid;

	private int actid;

	public int getStuid() {
		return stuid;
	}

	public void setStuid(int stuid) {
		this.stuid = stuid;
	}

	public int getActid() {
		return actid;
	}

	public void setActid(int actid) {
		this.actid = actid;
	}

	@Override
	public String toString() {
		return "ParticipatesInEntity{" +
			(stuid != 0 ? "stuid=" + stuid + "," : "") +
			(actid != 0 ? "actid=" + actid + "," : "") +
			"}";
	}

}