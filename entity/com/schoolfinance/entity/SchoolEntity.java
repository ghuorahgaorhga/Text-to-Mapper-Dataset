package com.schoolfinance.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class SchoolEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String schoolId;

	private String schoolName;

	private String location;

	private String mascot;

	private int enrollment;

	private String iHSAAClass;

	private String iHSAAFootballClass;

	private String county;

	private ArrayList<BudgetEntity> budgetList;

	private ArrayList<EndowmentEntity> endowmentList;

	public String getSchoolId() {
		return schoolId;
	}

	public void setSchoolId(String schoolId) {
		this.schoolId = schoolId;
	}

	public String getSchoolName() {
		return schoolName;
	}

	public void setSchoolName(String schoolName) {
		this.schoolName = schoolName;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getMascot() {
		return mascot;
	}

	public void setMascot(String mascot) {
		this.mascot = mascot;
	}

	public int getEnrollment() {
		return enrollment;
	}

	public void setEnrollment(int enrollment) {
		this.enrollment = enrollment;
	}

	public String getIHSAAClass() {
		return iHSAAClass;
	}

	public void setIHSAAClass(String iHSAAClass) {
		this.iHSAAClass = iHSAAClass;
	}

	public String getIHSAAFootballClass() {
		return iHSAAFootballClass;
	}

	public void setIHSAAFootballClass(String iHSAAFootballClass) {
		this.iHSAAFootballClass = iHSAAFootballClass;
	}

	public String getCounty() {
		return county;
	}

	public void setCounty(String county) {
		this.county = county;
	}

	public ArrayList<BudgetEntity> getBudgetList() {
		return budgetList;
	}

	public void setBudgetList(ArrayList<BudgetEntity> budgetList) {
		this.budgetList = budgetList;
	}

	public ArrayList<EndowmentEntity> getEndowmentList() {
		return endowmentList;
	}

	public void setEndowmentList(ArrayList<EndowmentEntity> endowmentList) {
		this.endowmentList = endowmentList;
	}

	@Override
	public String toString() {
		return "SchoolEntity{" +
			(schoolId != null ? " schoolId=" + schoolId + "," : "") +
			(schoolName != null ? " schoolName=" + schoolName + "," : "") +
			(location != null ? " location=" + location + "," : "") +
			(mascot != null ? " mascot=" + mascot + "," : "") +
			(enrollment != 0 ? "enrollment=" + enrollment + "," : "") +
			(iHSAAClass != null ? " iHSAAClass=" + iHSAAClass + "," : "") +
			(iHSAAFootballClass != null ? " iHSAAFootballClass=" + iHSAAFootballClass + "," : "") +
			(county != null ? " county=" + county + "," : "") +
			(budgetList != null ? " budgetList=" + budgetList + "," : "") +
			(endowmentList != null ? " endowmentList=" + endowmentList + "," : "") +
			"}";
	}

}