package com.college2.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class InstructorEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String iD;

	private String name;

	private String deptName;

	private Double salary;

	private DepartmentEntity departmentEntity;

	private ArrayList<SectionEntity> sectionList;

	private ArrayList<StudentEntity> studentList;

	private ArrayList<TeachesEntity> teachesList;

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

	public Double getSalary() {
		return salary;
	}

	public void setSalary(Double salary) {
		this.salary = salary;
	}

	public DepartmentEntity getDepartmentEntity() {
		return departmentEntity;
	}

	public void setDepartmentEntity(DepartmentEntity departmentEntity) {
		this.departmentEntity = departmentEntity;
	}

	public ArrayList<SectionEntity> getSectionList() {
		return sectionList;
	}

	public void setSectionList(ArrayList<SectionEntity> sectionList) {
		this.sectionList = sectionList;
	}

	public ArrayList<StudentEntity> getStudentList() {
		return studentList;
	}

	public void setStudentList(ArrayList<StudentEntity> studentList) {
		this.studentList = studentList;
	}

	public String getiD() {
		return iD;
	}

	public void setiD(String iD) {
		this.iD = iD;
	}

	public ArrayList<TeachesEntity> getTeachesList() {
		return teachesList;
	}

	public void setTeachesList(ArrayList<TeachesEntity> teachesList) {
		this.teachesList = teachesList;
	}

	@Override
	public String toString() {
		return "InstructorEntity{" +
			(iD != null ? " iD=" + iD + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(deptName != null ? " deptName=" + deptName + "," : "") +
			(salary != null ? " salary=" + salary + "," : "") +
			(departmentEntity != null ? " departmentEntity=" + departmentEntity + "," : "") +
			(sectionList != null ? " sectionList=" + sectionList + "," : "") +
			(studentList != null ? " studentList=" + studentList + "," : "") +
			(teachesList != null ? " teachesList=" + teachesList + "," : "") +
			"}";
	}

}