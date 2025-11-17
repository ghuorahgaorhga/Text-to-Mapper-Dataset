package com.college2.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class StudentEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String iD;

	private String name;

	private String deptName;

	private Double totCred;

	private DepartmentEntity departmentEntity;

	private ArrayList<TakesEntity> takesList;

	private ArrayList<InstructorEntity> instructorList;

	public String getID() {
		return iD;
	}

	public void setID(String iD) {
		this.iD = iD;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDeptName() {
		return deptName;
	}

	public void setDeptName(String deptName) {
		this.deptName = deptName;
	}

	public Double getTotCred() {
		return totCred;
	}

	public void setTotCred(Double totCred) {
		this.totCred = totCred;
	}

	public DepartmentEntity getDepartmentEntity() {
		return departmentEntity;
	}

	public void setDepartmentEntity(DepartmentEntity departmentEntity) {
		this.departmentEntity = departmentEntity;
	}

	public ArrayList<TakesEntity> getTakesList() {
		return takesList;
	}

	public void setTakesList(ArrayList<TakesEntity> takesList) {
		this.takesList = takesList;
	}

	public ArrayList<InstructorEntity> getInstructorList() {
		return instructorList;
	}

	public void setInstructorList(ArrayList<InstructorEntity> instructorList) {
		this.instructorList = instructorList;
	}

	@Override
	public String toString() {
		return "StudentEntity{" +
			(iD != null ? " iD=" + iD + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(deptName != null ? " deptName=" + deptName + "," : "") +
			(totCred != null ? " totCred=" + totCred + "," : "") +
			(departmentEntity != null ? " departmentEntity=" + departmentEntity + "," : "") +
			(takesList != null ? " takesList=" + takesList + "," : "") +
			(instructorList != null ? " instructorList=" + instructorList + "," : "") +
			"}";
	}

}