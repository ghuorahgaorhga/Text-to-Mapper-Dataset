package com.advertisingagencies.entity;

import java.io.Serializable;

public class StaffInMeetingsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int meetingId;

	private int staffId;

	public int getMeetingId() {
		return meetingId;
	}

	public void setMeetingId(int meetingId) {
		this.meetingId = meetingId;
	}

	public int getStaffId() {
		return staffId;
	}

	public void setStaffId(int staffId) {
		this.staffId = staffId;
	}

	@Override
	public String toString() {
		return "StaffInMeetingsEntity{" +
			(meetingId != 0 ? "meetingId=" + meetingId + "," : "") +
			(staffId != 0 ? "staffId=" + staffId + "," : "") +
			"}";
	}

}