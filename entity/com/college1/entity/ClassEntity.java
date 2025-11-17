package com.college1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ClassEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String classCode;

	private String crsCode;

	private String classSection;

	private String classTime;

	private String classRoom;

	private int profNum;

	private EmployeeEntity employeeEntity;

	private CourseEntity courseEntity;

	private ArrayList<EnrollEntity> enrollList;

	public String getClassCode() {
		return classCode;
	}

	public void setClassCode(String classCode) {
		this.classCode = classCode;
	}

	public String getCrsCode() {
		return crsCode;
	}

	public void setCrsCode(String crsCode) {
		this.crsCode = crsCode;
	}

	public String getClassSection() {
		return classSection;
	}

	public void setClassSection(String classSection) {
		this.classSection = classSection;
	}

	public String getClassTime() {
		return classTime;
	}

	public void setClassTime(String classTime) {
		this.classTime = classTime;
	}

	public String getClassRoom() {
		return classRoom;
	}

	public void setClassRoom(String classRoom) {
		this.classRoom = classRoom;
	}

	public int getProfNum() {
		return profNum;
	}

	public void setProfNum(int profNum) {
		this.profNum = profNum;
	}

	public EmployeeEntity getEmployeeEntity() {
		return employeeEntity;
	}

	public void setEmployeeEntity(EmployeeEntity employeeEntity) {
		this.employeeEntity = employeeEntity;
	}

	public CourseEntity getCourseEntity() {
		return courseEntity;
	}

	public void setCourseEntity(CourseEntity courseEntity) {
		this.courseEntity = courseEntity;
	}

	public ArrayList<EnrollEntity> getEnrollList() {
		return enrollList;
	}

	public void setEnrollList(ArrayList<EnrollEntity> enrollList) {
		this.enrollList = enrollList;
	}

	@Override
	public String toString() {
		return "ClassEntity{" +
			(classCode != null ? " classCode=" + classCode + "," : "") +
			(crsCode != null ? " crsCode=" + crsCode + "," : "") +
			(classSection != null ? " classSection=" + classSection + "," : "") +
			(classTime != null ? " classTime=" + classTime + "," : "") +
			(classRoom != null ? " classRoom=" + classRoom + "," : "") +
			(profNum != 0 ? "profNum=" + profNum + "," : "") +
			(employeeEntity != null ? " employeeEntity=" + employeeEntity + "," : "") +
			(courseEntity != null ? " courseEntity=" + courseEntity + "," : "") +
			(enrollList != null ? " enrollList=" + enrollList + "," : "") +
			"}";
	}

}