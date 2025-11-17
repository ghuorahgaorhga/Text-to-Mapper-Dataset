package com.college3.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class FacultyEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int facID;

	private String lname;

	private String fname;

	private String rank;

	private String sex;

	private int phone;

	private String room;

	private String building;

	private ArrayList<MemberOfEntity> memberOfList;

	private ArrayList<CourseEntity> courseList;

	public int getFacID() {
		return facID;
	}

	public void setFacID(int facID) {
		this.facID = facID;
	}

	public String getLname() {
		return lname;
	}

	public void setLname(String lname) {
		this.lname = lname;
	}

	public String getFname() {
		return fname;
	}

	public void setFname(String fname) {
		this.fname = fname;
	}

	public String getRank() {
		return rank;
	}

	public void setRank(String rank) {
		this.rank = rank;
	}

	public String getSex() {
		return sex;
	}

	public void setSex(String sex) {
		this.sex = sex;
	}

	public int getPhone() {
		return phone;
	}

	public void setPhone(int phone) {
		this.phone = phone;
	}

	public String getRoom() {
		return room;
	}

	public void setRoom(String room) {
		this.room = room;
	}

	public String getBuilding() {
		return building;
	}

	public void setBuilding(String building) {
		this.building = building;
	}

	public ArrayList<MemberOfEntity> getMemberOfList() {
		return memberOfList;
	}

	public void setMemberOfList(ArrayList<MemberOfEntity> memberOfList) {
		this.memberOfList = memberOfList;
	}

	public ArrayList<CourseEntity> getCourseList() {
		return courseList;
	}

	public void setCourseList(ArrayList<CourseEntity> courseList) {
		this.courseList = courseList;
	}

	@Override
	public String toString() {
		return "FacultyEntity{" +
			(facID != 0 ? "facID=" + facID + "," : "") +
			(lname != null ? " lname=" + lname + "," : "") +
			(fname != null ? " fname=" + fname + "," : "") +
			(rank != null ? " rank=" + rank + "," : "") +
			(sex != null ? " sex=" + sex + "," : "") +
			(phone != 0 ? "phone=" + phone + "," : "") +
			(room != null ? " room=" + room + "," : "") +
			(building != null ? " building=" + building + "," : "") +
			(memberOfList != null ? " memberOfList=" + memberOfList + "," : "") +
			(courseList != null ? " courseList=" + courseList + "," : "") +
			"}";
	}

}