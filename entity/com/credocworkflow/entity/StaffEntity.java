package com.credocworkflow.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class StaffEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int staffId;

	private String staffDetails;

	private ArrayList<StaffInProcessesEntity> staffInProcessesList;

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

	public ArrayList<StaffInProcessesEntity> getStaffInProcessesList() {
		return staffInProcessesList;
	}

	public void setStaffInProcessesList(ArrayList<StaffInProcessesEntity> staffInProcessesList) {
		this.staffInProcessesList = staffInProcessesList;
	}

	@Override
	public String toString() {
		return "StaffEntity{" +
			(staffId != 0 ? "staffId=" + staffId + "," : "") +
			(staffDetails != null ? " staffDetails=" + staffDetails + "," : "") +
			(staffInProcessesList != null ? " staffInProcessesList=" + staffInProcessesList + "," : "") +
			"}";
	}

}