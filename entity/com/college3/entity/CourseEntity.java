package com.college3.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CourseEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String cID;

	private String cName;

	private int credits;

	private int instructor;

	private String days;

	private String hours;

	private int dNO;

	private DepartmentEntity departmentEntity;

	private FacultyEntity facultyEntity;

	private ArrayList<GradeconversionEntity> gradeconversionList;

	private ArrayList<StudentEntity> studentList;

	public String getCID() {
		return cID;
	}

	public void setCID(String cID) {
		this.cID = cID;
	}

	public String getCName() {
		return cName;
	}

	public void setCName(String cName) {
		this.cName = cName;
	}

	public int getCredits() {
		return credits;
	}

	public void setCredits(int credits) {
		this.credits = credits;
	}

	public int getInstructor() {
		return instructor;
	}

	public void setInstructor(int instructor) {
		this.instructor = instructor;
	}

	public String getDays() {
		return days;
	}

	public void setDays(String days) {
		this.days = days;
	}

	public String getHours() {
		return hours;
	}

	public void setHours(String hours) {
		this.hours = hours;
	}

	public int getDNO() {
		return dNO;
	}

	public void setDNO(int dNO) {
		this.dNO = dNO;
	}

	public DepartmentEntity getDepartmentEntity() {
		return departmentEntity;
	}

	public void setDepartmentEntity(DepartmentEntity departmentEntity) {
		this.departmentEntity = departmentEntity;
	}

	public FacultyEntity getFacultyEntity() {
		return facultyEntity;
	}

	public void setFacultyEntity(FacultyEntity facultyEntity) {
		this.facultyEntity = facultyEntity;
	}

	public ArrayList<GradeconversionEntity> getGradeconversionList() {
		return gradeconversionList;
	}

	public void setGradeconversionList(ArrayList<GradeconversionEntity> gradeconversionList) {
		this.gradeconversionList = gradeconversionList;
	}

	public ArrayList<StudentEntity> getStudentList() {
		return studentList;
	}

	public void setStudentList(ArrayList<StudentEntity> studentList) {
		this.studentList = studentList;
	}

	@Override
	public String toString() {
		return "CourseEntity{" +
			(cID != null ? " cID=" + cID + "," : "") +
			(cName != null ? " cName=" + cName + "," : "") +
			(credits != 0 ? "credits=" + credits + "," : "") +
			(instructor != 0 ? "instructor=" + instructor + "," : "") +
			(days != null ? " days=" + days + "," : "") +
			(hours != null ? " hours=" + hours + "," : "") +
			(dNO != 0 ? "dNO=" + dNO + "," : "") +
			(departmentEntity != null ? " departmentEntity=" + departmentEntity + "," : "") +
			(facultyEntity != null ? " facultyEntity=" + facultyEntity + "," : "") +
			(gradeconversionList != null ? " gradeconversionList=" + gradeconversionList + "," : "") +
			(studentList != null ? " studentList=" + studentList + "," : "") +
			"}";
	}

}