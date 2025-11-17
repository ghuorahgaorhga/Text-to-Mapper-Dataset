package com.college1.entity;

import java.io.Serializable;

public class EnrollEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String classCode;

	private int stuNum;

	private String enrollGrade;

	private StudentEntity studentEntity;

	private ClassEntity classEntity;

	public String getClassCode() {
		return classCode;
	}

	public void setClassCode(String classCode) {
		this.classCode = classCode;
	}

	public int getStuNum() {
		return stuNum;
	}

	public void setStuNum(int stuNum) {
		this.stuNum = stuNum;
	}

	public String getEnrollGrade() {
		return enrollGrade;
	}

	public void setEnrollGrade(String enrollGrade) {
		this.enrollGrade = enrollGrade;
	}

	public StudentEntity getStudentEntity() {
		return studentEntity;
	}

	public void setStudentEntity(StudentEntity studentEntity) {
		this.studentEntity = studentEntity;
	}

	public ClassEntity getClassEntity() {
		return classEntity;
	}

	public void setClassEntity(ClassEntity classEntity) {
		this.classEntity = classEntity;
	}

	@Override
	public String toString() {
		return "EnrollEntity{" +
			(classCode != null ? " classCode=" + classCode + "," : "") +
			(stuNum != 0 ? "stuNum=" + stuNum + "," : "") +
			(enrollGrade != null ? " enrollGrade=" + enrollGrade + "," : "") +
			(studentEntity != null ? " studentEntity=" + studentEntity + "," : "") +
			(classEntity != null ? " classEntity=" + classEntity + "," : "") +
			"}";
	}

}