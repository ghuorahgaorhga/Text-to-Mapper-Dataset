package com.conference.entity;

import java.io.Serializable;

public class ConferenceParticipationEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int conferenceId;

	private int staffId;

	private String role;

	private ConferenceEntity conferenceEntity;

	private StaffEntity staffEntity;

	public int getConferenceId() {
		return conferenceId;
	}

	public void setConferenceId(int conferenceId) {
		this.conferenceId = conferenceId;
	}

	public int getStaffId() {
		return staffId;
	}

	public void setStaffId(int staffId) {
		this.staffId = staffId;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public ConferenceEntity getConferenceEntity() {
		return conferenceEntity;
	}

	public void setConferenceEntity(ConferenceEntity conferenceEntity) {
		this.conferenceEntity = conferenceEntity;
	}

	public StaffEntity getStaffEntity() {
		return staffEntity;
	}

	public void setStaffEntity(StaffEntity staffEntity) {
		this.staffEntity = staffEntity;
	}

	@Override
	public String toString() {
		return "ConferenceParticipationEntity{" +
			(conferenceId != 0 ? "conferenceId=" + conferenceId + "," : "") +
			(staffId != 0 ? "staffId=" + staffId + "," : "") +
			(role != null ? " role=" + role + "," : "") +
			(conferenceEntity != null ? " conferenceEntity=" + conferenceEntity + "," : "") +
			(staffEntity != null ? " staffEntity=" + staffEntity + "," : "") +
			"}";
	}

}