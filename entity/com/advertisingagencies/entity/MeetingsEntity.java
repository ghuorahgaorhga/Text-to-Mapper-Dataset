package com.advertisingagencies.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class MeetingsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int meetingId;

	private int clientId;

	private String meetingOutcome;

	private String meetingType;

	private String billableYn;

	private String startDateTime;

	private String endDateTime;

	private String purposeOfMeeting;

	private String otherDetails;

	private ClientsEntity clientsEntity;

	private ArrayList<StaffEntity> staffList;

	public int getMeetingId() {
		return meetingId;
	}

	public void setMeetingId(int meetingId) {
		this.meetingId = meetingId;
	}

	public int getClientId() {
		return clientId;
	}

	public void setClientId(int clientId) {
		this.clientId = clientId;
	}

	public String getMeetingOutcome() {
		return meetingOutcome;
	}

	public void setMeetingOutcome(String meetingOutcome) {
		this.meetingOutcome = meetingOutcome;
	}

	public String getMeetingType() {
		return meetingType;
	}

	public void setMeetingType(String meetingType) {
		this.meetingType = meetingType;
	}

	public String getBillableYn() {
		return billableYn;
	}

	public void setBillableYn(String billableYn) {
		this.billableYn = billableYn;
	}

	public String getStartDateTime() {
		return startDateTime;
	}

	public void setStartDateTime(String startDateTime) {
		this.startDateTime = startDateTime;
	}

	public String getEndDateTime() {
		return endDateTime;
	}

	public void setEndDateTime(String endDateTime) {
		this.endDateTime = endDateTime;
	}

	public String getPurposeOfMeeting() {
		return purposeOfMeeting;
	}

	public void setPurposeOfMeeting(String purposeOfMeeting) {
		this.purposeOfMeeting = purposeOfMeeting;
	}

	public String getOtherDetails() {
		return otherDetails;
	}

	public void setOtherDetails(String otherDetails) {
		this.otherDetails = otherDetails;
	}

	public ClientsEntity getClientsEntity() {
		return clientsEntity;
	}

	public void setClientsEntity(ClientsEntity clientsEntity) {
		this.clientsEntity = clientsEntity;
	}

	public ArrayList<StaffEntity> getStaffList() {
		return staffList;
	}

	public void setStaffList(ArrayList<StaffEntity> staffList) {
		this.staffList = staffList;
	}

	@Override
	public String toString() {
		return "MeetingsEntity{" +
			(meetingId != 0 ? "meetingId=" + meetingId + "," : "") +
			(clientId != 0 ? "clientId=" + clientId + "," : "") +
			(meetingOutcome != null ? " meetingOutcome=" + meetingOutcome + "," : "") +
			(meetingType != null ? " meetingType=" + meetingType + "," : "") +
			(billableYn != null ? " billableYn=" + billableYn + "," : "") +
			(startDateTime != null ? " startDateTime=" + startDateTime + "," : "") +
			(endDateTime != null ? " endDateTime=" + endDateTime + "," : "") +
			(purposeOfMeeting != null ? " purposeOfMeeting=" + purposeOfMeeting + "," : "") +
			(otherDetails != null ? " otherDetails=" + otherDetails + "," : "") +
			(clientsEntity != null ? " clientsEntity=" + clientsEntity + "," : "") +
			(staffList != null ? " staffList=" + staffList + "," : "") +
			"}";
	}

}