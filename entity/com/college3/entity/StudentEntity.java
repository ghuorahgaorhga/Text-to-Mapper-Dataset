package com.college3.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class StudentEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int stuID;

	private String lname;

	private String fname;

	private int age;

	private String sex;

	private int major;

	private int advisor;

	private String cityCode;

	private ArrayList<DepartmentEntity> departmentList;

	private ArrayList<GradeconversionEntity> gradeconversionList;

	private ArrayList<CourseEntity> courseList;

	public int getStuID() {
		return stuID;
	}

	public void setStuID(int stuID) {
		this.stuID = stuID;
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

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getSex() {
		return sex;
	}

	public void setSex(String sex) {
		this.sex = sex;
	}

	public int getMajor() {
		return major;
	}

	public void setMajor(int major) {
		this.major = major;
	}

	public int getAdvisor() {
		return advisor;
	}

	public void setAdvisor(int advisor) {
		this.advisor = advisor;
	}

	public String getCityCode() {
		return cityCode;
	}

	public void setCityCode(String cityCode) {
		this.cityCode = cityCode;
	}

	public ArrayList<DepartmentEntity> getDepartmentList() {
		return departmentList;
	}

	public void setDepartmentList(ArrayList<DepartmentEntity> departmentList) {
		this.departmentList = departmentList;
	}

	public ArrayList<GradeconversionEntity> getGradeconversionList() {
		return gradeconversionList;
	}

	public void setGradeconversionList(ArrayList<GradeconversionEntity> gradeconversionList) {
		this.gradeconversionList = gradeconversionList;
	}

	public ArrayList<CourseEntity> getCourseList() {
		return courseList;
	}

	public void setCourseList(ArrayList<CourseEntity> courseList) {
		this.courseList = courseList;
	}

	@Override
	public String toString() {
		return "StudentEntity{" +
			(stuID != 0 ? "stuID=" + stuID + "," : "") +
			(lname != null ? " lname=" + lname + "," : "") +
			(fname != null ? " fname=" + fname + "," : "") +
			(age != 0 ? "age=" + age + "," : "") +
			(sex != null ? " sex=" + sex + "," : "") +
			(major != 0 ? "major=" + major + "," : "") +
			(advisor != 0 ? "advisor=" + advisor + "," : "") +
			(cityCode != null ? " cityCode=" + cityCode + "," : "") +
			(departmentList != null ? " departmentList=" + departmentList + "," : "") +
			(gradeconversionList != null ? " gradeconversionList=" + gradeconversionList + "," : "") +
			(courseList != null ? " courseList=" + courseList + "," : "") +
			"}";
	}

}