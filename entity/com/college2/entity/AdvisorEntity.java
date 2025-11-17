package com.college2.entity;

import java.io.Serializable;

public class AdvisorEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String sId;

	private String iId;

	public String getSId() {
		return sId;
	}

	public void setSId(String sId) {
		this.sId = sId;
	}

	public String getIId() {
		return iId;
	}

	public void setIId(String iId) {
		this.iId = iId;
	}

	@Override
	public String toString() {
		return "AdvisorEntity{" +
			(sId != null ? " sId=" + sId + "," : "") +
			(iId != null ? " iId=" + iId + "," : "") +
			"}";
	}

}