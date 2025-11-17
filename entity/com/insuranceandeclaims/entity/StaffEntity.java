package com.insuranceandeclaims.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class StaffEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int staffId;

	private String staffDetails;

	private ArrayList<ClaimsDocumentsEntity> claimsDocumentsList;

	private ArrayList<ClaimsProcessingEntity> claimsProcessingList;

	public int getStaffId() {
		return staffId;
	}

	public void setStaffId(int staffId) {
		this.staffId = staffId;
	}

	public String getStaffDetails() {
		return staffDetails;
	}

	public void setStaffDetails(String staffDetails) {
		this.staffDetails = staffDetails;
	}

	public ArrayList<ClaimsDocumentsEntity> getClaimsDocumentsList() {
		return claimsDocumentsList;
	}

	public void setClaimsDocumentsList(ArrayList<ClaimsDocumentsEntity> claimsDocumentsList) {
		this.claimsDocumentsList = claimsDocumentsList;
	}

	public ArrayList<ClaimsProcessingEntity> getClaimsProcessingList() {
		return claimsProcessingList;
	}

	public void setClaimsProcessingList(ArrayList<ClaimsProcessingEntity> claimsProcessingList) {
		this.claimsProcessingList = claimsProcessingList;
	}

	@Override
	public String toString() {
		return "StaffEntity{" +
			(staffId != 0 ? "staffId=" + staffId + "," : "") +
			(staffDetails != null ? " staffDetails=" + staffDetails + "," : "") +
			(claimsDocumentsList != null ? " claimsDocumentsList=" + claimsDocumentsList + "," : "") +
			(claimsProcessingList != null ? " claimsProcessingList=" + claimsProcessingList + "," : "") +
			"}";
	}

}