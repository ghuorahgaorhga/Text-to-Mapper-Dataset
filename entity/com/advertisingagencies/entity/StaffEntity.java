package com.advertisingagencies.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class StaffEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int staffId;

	private int agencyId;

	private String staffDetails;

	private ArrayList<MeetingsEntity> meetingsList;

	public int getStaffId() {
		return staffId;
	}

	public void setStaffId(int staffId) {
		this.staffId = staffId;
	}

	public int getAgencyId() {
		return agencyId;
	}

	public void setAgencyId(int agencyId) {
		this.agencyId = agencyId;
	}

	public String getStaffDetails() {
		return staffDetails;
	}

	public void setStaffDetails(String staffDetails) {
		this.staffDetails = staffDetails;
	}

	public ArrayList<MeetingsEntity> getMeetingsList() {
		return meetingsList;
	}

	public void setMeetingsList(ArrayList<MeetingsEntity> meetingsList) {
		this.meetingsList = meetingsList;
	}

	@Override
	public String toString() {
		return "StaffEntity{" +
			(staffId != 0 ? "staffId=" + staffId + "," : "") +
			(agencyId != 0 ? "agencyId=" + agencyId + "," : "") +
			(staffDetails != null ? " staffDetails=" + staffDetails + "," : "") +
			(meetingsList != null ? " meetingsList=" + meetingsList + "," : "") +
			"}";
	}

}