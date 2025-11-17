package com.college1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class DepartmentEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String deptCode;

	private String deptName;

	private String schoolCode;

	private int empNum;

	private String deptAddress;

	private String deptExtension;

	private ArrayList<CourseEntity> courseList;

	private EmployeeEntity employeeEntity;

	private ArrayList<ProfessorEntity> professorList;

	private ArrayList<StudentEntity> studentList;

	public String getDeptCode() {
		return deptCode;
	}

	public void setDeptCode(String deptCode) {
		this.deptCode = deptCode;
	}

	public String getDeptName() {
		return deptName;
	}

	public void setDeptName(String deptName) {
		this.deptName = deptName;
	}

	public String getSchoolCode() {
		return schoolCode;
	}

	public void setSchoolCode(String schoolCode) {
		this.schoolCode = schoolCode;
	}

	public int getEmpNum() {
		return empNum;
	}

	public void setEmpNum(int empNum) {
		this.empNum = empNum;
	}

	public String getDeptAddress() {
		return deptAddress;
	}

	public void setDeptAddress(String deptAddress) {
		this.deptAddress = deptAddress;
	}

	public String getDeptExtension() {
		return deptExtension;
	}

	public void setDeptExtension(String deptExtension) {
		this.deptExtension = deptExtension;
	}

	public ArrayList<CourseEntity> getCourseList() {
		return courseList;
	}

	public void setCourseList(ArrayList<CourseEntity> courseList) {
		this.courseList = courseList;
	}

	public EmployeeEntity getEmployeeEntity() {
		return employeeEntity;
	}

	public void setEmployeeEntity(EmployeeEntity employeeEntity) {
		this.employeeEntity = employeeEntity;
	}

	public ArrayList<ProfessorEntity> getProfessorList() {
		return professorList;
	}

	public void setProfessorList(ArrayList<ProfessorEntity> professorList) {
		this.professorList = professorList;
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
			(deptCode != null ? " deptCode=" + deptCode + "," : "") +
			(deptName != null ? " deptName=" + deptName + "," : "") +
			(schoolCode != null ? " schoolCode=" + schoolCode + "," : "") +
			(empNum != 0 ? "empNum=" + empNum + "," : "") +
			(deptAddress != null ? " deptAddress=" + deptAddress + "," : "") +
			(deptExtension != null ? " deptExtension=" + deptExtension + "," : "") +
			(courseList != null ? " courseList=" + courseList + "," : "") +
			(employeeEntity != null ? " employeeEntity=" + employeeEntity + "," : "") +
			(professorList != null ? " professorList=" + professorList + "," : "") +
			(studentList != null ? " studentList=" + studentList + "," : "") +
			"}";
	}

}