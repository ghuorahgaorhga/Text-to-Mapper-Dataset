package com.college1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CourseEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String crsCode;

	private String deptCode;

	private String crsDescription;

	private float crsCredit;

	private ArrayList<ClassEntity> classList;

	private DepartmentEntity departmentEntity;

	public String getCrsCode() {
		return crsCode;
	}

	public void setCrsCode(String crsCode) {
		this.crsCode = crsCode;
	}

	public String getDeptCode() {
		return deptCode;
	}

	public void setDeptCode(String deptCode) {
		this.deptCode = deptCode;
	}

	public String getCrsDescription() {
		return crsDescription;
	}

	public void setCrsDescription(String crsDescription) {
		this.crsDescription = crsDescription;
	}

	public float getCrsCredit() {
		return crsCredit;
	}

	public void setCrsCredit(float crsCredit) {
		this.crsCredit = crsCredit;
	}

	public ArrayList<ClassEntity> getClassList() {
		return classList;
	}

	public void setClassList(ArrayList<ClassEntity> classList) {
		this.classList = classList;
	}

	public DepartmentEntity getDepartmentEntity() {
		return departmentEntity;
	}

	public void setDepartmentEntity(DepartmentEntity departmentEntity) {
		this.departmentEntity = departmentEntity;
	}

	@Override
	public String toString() {
		return "CourseEntity{" +
			(crsCode != null ? " crsCode=" + crsCode + "," : "") +
			(deptCode != null ? " deptCode=" + deptCode + "," : "") +
			(crsDescription != null ? " crsDescription=" + crsDescription + "," : "") +
			(crsCredit != 0.0 ? "crsCredit=" + crsCredit + "," : "") +
			(classList != null ? " classList=" + classList + "," : "") +
			(departmentEntity != null ? " departmentEntity=" + departmentEntity + "," : "") +
			"}";
	}

}