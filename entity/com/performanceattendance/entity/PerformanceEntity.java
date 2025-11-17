package com.performanceattendance.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class PerformanceEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private Double performanceId;

	private String date;

	private String host;

	private String location;

	private int attendance;

	private ArrayList<MemberAttendanceEntity> memberAttendanceList;

	public Double getPerformanceId() {
		return performanceId;
	}

	public void setPerformanceId(Double performanceId) {
		this.performanceId = performanceId;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public String getHost() {
		return host;
	}

	public void setHost(String host) {
		this.host = host;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public int getAttendance() {
		return attendance;
	}

	public void setAttendance(int attendance) {
		this.attendance = attendance;
	}

	public ArrayList<MemberAttendanceEntity> getMemberAttendanceList() {
		return memberAttendanceList;
	}

	public void setMemberAttendanceList(ArrayList<MemberAttendanceEntity> memberAttendanceList) {
		this.memberAttendanceList = memberAttendanceList;
	}

	@Override
	public String toString() {
		return "PerformanceEntity{" +
			(performanceId != null ? " performanceId=" + performanceId + "," : "") +
			(date != null ? " date=" + date + "," : "") +
			(host != null ? " host=" + host + "," : "") +
			(location != null ? " location=" + location + "," : "") +
			(attendance != 0 ? "attendance=" + attendance + "," : "") +
			(memberAttendanceList != null ? " memberAttendanceList=" + memberAttendanceList + "," : "") +
			"}";
	}

}