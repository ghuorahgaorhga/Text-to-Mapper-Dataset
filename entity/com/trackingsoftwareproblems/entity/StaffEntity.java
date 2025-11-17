package com.trackingsoftwareproblems.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class StaffEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int staffId;

	private String staffFirstName;

	private String staffLastName;

	private String otherStaffDetails;

	private ArrayList<ProblemLogEntity> problemLogList;

	private ArrayList<ProblemsEntity> problemsList;

	public int getStaffId() {
		return staffId;
	}

	public void setStaffId(int staffId) {
		this.staffId = staffId;
	}

	public String getStaffFirstName() {
		return staffFirstName;
	}

	public void setStaffFirstName(String staffFirstName) {
		this.staffFirstName = staffFirstName;
	}

	public String getStaffLastName() {
		return staffLastName;
	}

	public void setStaffLastName(String staffLastName) {
		this.staffLastName = staffLastName;
	}

	public String getOtherStaffDetails() {
		return otherStaffDetails;
	}

	public void setOtherStaffDetails(String otherStaffDetails) {
		this.otherStaffDetails = otherStaffDetails;
	}

	public ArrayList<ProblemLogEntity> getProblemLogList() {
		return problemLogList;
	}

	public void setProblemLogList(ArrayList<ProblemLogEntity> problemLogList) {
		this.problemLogList = problemLogList;
	}

	public ArrayList<ProblemsEntity> getProblemsList() {
		return problemsList;
	}

	public void setProblemsList(ArrayList<ProblemsEntity> problemsList) {
		this.problemsList = problemsList;
	}

	@Override
	public String toString() {
		return "StaffEntity{" +
			(staffId != 0 ? "staffId=" + staffId + "," : "") +
			(staffFirstName != null ? " staffFirstName=" + staffFirstName + "," : "") +
			(staffLastName != null ? " staffLastName=" + staffLastName + "," : "") +
			(otherStaffDetails != null ? " otherStaffDetails=" + otherStaffDetails + "," : "") +
			(problemLogList != null ? " problemLogList=" + problemLogList + "," : "") +
			(problemsList != null ? " problemsList=" + problemsList + "," : "") +
			"}";
	}

}