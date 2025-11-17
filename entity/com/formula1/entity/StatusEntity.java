package com.formula1.entity;

import java.io.Serializable;

public class StatusEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int statusId;

	private String status;

	public int getStatusId() {
		return statusId;
	}

	public void setStatusId(int statusId) {
		this.statusId = statusId;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	@Override
	public String toString() {
		return "StatusEntity{" +
			(statusId != 0 ? "statusId=" + statusId + "," : "") +
			(status != null ? " status=" + status + "," : "") +
			"}";
	}

}