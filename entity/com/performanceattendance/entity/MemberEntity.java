package com.performanceattendance.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class MemberEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String memberId;

	private String name;

	private String nationality;

	private String role;

	private ArrayList<MemberAttendanceEntity> memberAttendanceList;

	public String getMemberId() {
		return memberId;
	}

	public void setMemberId(String memberId) {
		this.memberId = memberId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getNationality() {
		return nationality;
	}

	public void setNationality(String nationality) {
		this.nationality = nationality;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public ArrayList<MemberAttendanceEntity> getMemberAttendanceList() {
		return memberAttendanceList;
	}

	public void setMemberAttendanceList(ArrayList<MemberAttendanceEntity> memberAttendanceList) {
		this.memberAttendanceList = memberAttendanceList;
	}

	@Override
	public String toString() {
		return "MemberEntity{" +
			(memberId != null ? " memberId=" + memberId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(nationality != null ? " nationality=" + nationality + "," : "") +
			(role != null ? " role=" + role + "," : "") +
			(memberAttendanceList != null ? " memberAttendanceList=" + memberAttendanceList + "," : "") +
			"}";
	}

}