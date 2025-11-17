package com.activity1.entity;

import java.io.Serializable;

public class FacultyParticipatesInEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int facID;

	private int actid;

	public int getFacID() {
		return facID;
	}

	public void setFacID(int facID) {
		this.facID = facID;
	}

	public int getActid() {
		return actid;
	}

	public void setActid(int actid) {
		this.actid = actid;
	}

	@Override
	public String toString() {
		return "FacultyParticipatesInEntity{" +
			(facID != 0 ? "facID=" + facID + "," : "") +
			(actid != 0 ? "actid=" + actid + "," : "") +
			"}";
	}

}