package com.assetsmaintenance.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class StaffEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int staffId;

	private String staffName;

	private String gender;

	private String otherStaffDetails;

	private ArrayList<FaultLogEntity> faultLogList;

	private ArrayList<EngineerVisitsEntity> engineerVisitsList;

	public int getStaffId() {
		return staffId;
	}

	public void setStaffId(int staffId) {
		this.staffId = staffId;
	}

	public String getStaffName() {
		return staffName;
	}

	public void setStaffName(String staffName) {
		this.staffName = staffName;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getOtherStaffDetails() {
		return otherStaffDetails;
	}

	public void setOtherStaffDetails(String otherStaffDetails) {
		this.otherStaffDetails = otherStaffDetails;
	}

	public ArrayList<FaultLogEntity> getFaultLogList() {
		return faultLogList;
	}

	public void setFaultLogList(ArrayList<FaultLogEntity> faultLogList) {
		this.faultLogList = faultLogList;
	}

	public ArrayList<EngineerVisitsEntity> getEngineerVisitsList() {
		return engineerVisitsList;
	}

	public void setEngineerVisitsList(ArrayList<EngineerVisitsEntity> engineerVisitsList) {
		this.engineerVisitsList = engineerVisitsList;
	}

	@Override
	public String toString() {
		return "StaffEntity{" +
			(staffId != 0 ? "staffId=" + staffId + "," : "") +
			(staffName != null ? " staffName=" + staffName + "," : "") +
			(gender != null ? " gender=" + gender + "," : "") +
			(otherStaffDetails != null ? " otherStaffDetails=" + otherStaffDetails + "," : "") +
			(faultLogList != null ? " faultLogList=" + faultLogList + "," : "") +
			(engineerVisitsList != null ? " engineerVisitsList=" + engineerVisitsList + "," : "") +
			"}";
	}

}