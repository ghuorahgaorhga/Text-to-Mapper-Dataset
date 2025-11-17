package com.crestudentsinformationsystems.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class RefDetentionTypeEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String detentionTypeCode;

	private String detentionTypeDescription;

	private ArrayList<DetentionEntity> detentionList;

	public String getDetentionTypeCode() {
		return detentionTypeCode;
	}

	public void setDetentionTypeCode(String detentionTypeCode) {
		this.detentionTypeCode = detentionTypeCode;
	}

	public String getDetentionTypeDescription() {
		return detentionTypeDescription;
	}

	public void setDetentionTypeDescription(String detentionTypeDescription) {
		this.detentionTypeDescription = detentionTypeDescription;
	}

	public ArrayList<DetentionEntity> getDetentionList() {
		return detentionList;
	}

	public void setDetentionList(ArrayList<DetentionEntity> detentionList) {
		this.detentionList = detentionList;
	}

	@Override
	public String toString() {
		return "RefDetentionTypeEntity{" +
			(detentionTypeCode != null ? " detentionTypeCode=" + detentionTypeCode + "," : "") +
			(detentionTypeDescription != null ? " detentionTypeDescription=" + detentionTypeDescription + "," : "") +
			(detentionList != null ? " detentionList=" + detentionList + "," : "") +
			"}";
	}

}