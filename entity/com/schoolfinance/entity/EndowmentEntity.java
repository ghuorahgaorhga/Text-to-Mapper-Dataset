package com.schoolfinance.entity;

import java.io.Serializable;

public class EndowmentEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int endowmentId;

	private int schoolId;

	private String donatorName;

	private Double amount;

	private SchoolEntity schoolEntity;

	public int getEndowmentId() {
		return endowmentId;
	}

	public void setEndowmentId(int endowmentId) {
		this.endowmentId = endowmentId;
	}

	public int getSchoolId() {
		return schoolId;
	}

	public void setSchoolId(int schoolId) {
		this.schoolId = schoolId;
	}

	public String getDonatorName() {
		return donatorName;
	}

	public void setDonatorName(String donatorName) {
		this.donatorName = donatorName;
	}

	public Double getAmount() {
		return amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}

	public SchoolEntity getSchoolEntity() {
		return schoolEntity;
	}

	public void setSchoolEntity(SchoolEntity schoolEntity) {
		this.schoolEntity = schoolEntity;
	}

	@Override
	public String toString() {
		return "EndowmentEntity{" +
			(endowmentId != 0 ? "endowmentId=" + endowmentId + "," : "") +
			(schoolId != 0 ? "schoolId=" + schoolId + "," : "") +
			(donatorName != null ? " donatorName=" + donatorName + "," : "") +
			(amount != null ? " amount=" + amount + "," : "") +
			(schoolEntity != null ? " schoolEntity=" + schoolEntity + "," : "") +
			"}";
	}

}