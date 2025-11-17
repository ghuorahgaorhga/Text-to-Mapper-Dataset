package com.college3.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class DepartmentEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int dNO;

	private String division;

	private String dName;

	private String room;

	private String building;

	private int dPhone;

	private ArrayList<MemberOfEntity> memberOfList;

	private ArrayList<CourseEntity> courseList;

	private ArrayList<StudentEntity> studentList;

	public int getDNO() {
		return dNO;
	}

	public void setDNO(int dNO) {
		this.dNO = dNO;
	}

	public String getDivision() {
		return division;
	}

	public void setDivision(String division) {
		this.division = division;
	}

	public String getDName() {
		return dName;
	}

	public void setDName(String dName) {
		this.dName = dName;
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

	public int getDPhone() {
		return dPhone;
	}

	public void setDPhone(int dPhone) {
		this.dPhone = dPhone;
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

	public ArrayList<StudentEntity> getStudentList() {
		return studentList;
	}

	public void setStudentList(ArrayList<StudentEntity> studentList) {
		this.studentList = studentList;
	}

	@Override
	public String toString() {
		return "DepartmentEntity{" +
			(dNO != 0 ? "dNO=" + dNO + "," : "") +
			(division != null ? " division=" + division + "," : "") +
			(dName != null ? " dName=" + dName + "," : "") +
			(room != null ? " room=" + room + "," : "") +
			(building != null ? " building=" + building + "," : "") +
			(dPhone != 0 ? "dPhone=" + dPhone + "," : "") +
			(memberOfList != null ? " memberOfList=" + memberOfList + "," : "") +
			(courseList != null ? " courseList=" + courseList + "," : "") +
			(studentList != null ? " studentList=" + studentList + "," : "") +
			"}";
	}

}