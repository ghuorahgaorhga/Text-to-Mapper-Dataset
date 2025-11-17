package com.college3.entity;

import java.io.Serializable;

public class EnrolledInEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int stuID;

	private String cID;

	private String grade;

	public int getStuID() {
		return stuID;
	}

	public void setStuID(int stuID) {
		this.stuID = stuID;
	}

	public String getCID() {
		return cID;
	}

	public void setCID(String cID) {
		this.cID = cID;
	}

	public String getGrade() {
		return grade;
	}

	public void setGrade(String grade) {
		this.grade = grade;
	}

	@Override
	public String toString() {
		return "EnrolledInEntity{" +
			(stuID != 0 ? "stuID=" + stuID + "," : "") +
			(cID != null ? " cID=" + cID + "," : "") +
			(grade != null ? " grade=" + grade + "," : "") +
			"}";
	}

}