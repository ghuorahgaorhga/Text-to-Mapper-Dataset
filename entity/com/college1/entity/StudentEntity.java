package com.college1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class StudentEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int stuNum;

	private String stuLname;

	private String stuFname;

	private String stuInit;

	private String stuDob;

	private int stuHrs;

	private String stuClass;

	private float stuGpa;

	private Double stuTransfer;

	private String deptCode;

	private String stuPhone;

	private int profNum;

	private ArrayList<EnrollEntity> enrollList;

	private DepartmentEntity departmentEntity;

	public int getStuNum() {
		return stuNum;
	}

	public void setStuNum(int stuNum) {
		this.stuNum = stuNum;
	}

	public String getStuLname() {
		return stuLname;
	}

	public void setStuLname(String stuLname) {
		this.stuLname = stuLname;
	}

	public String getStuFname() {
		return stuFname;
	}

	public void setStuFname(String stuFname) {
		this.stuFname = stuFname;
	}

	public String getStuInit() {
		return stuInit;
	}

	public void setStuInit(String stuInit) {
		this.stuInit = stuInit;
	}

	public String getStuDob() {
		return stuDob;
	}

	public void setStuDob(String stuDob) {
		this.stuDob = stuDob;
	}

	public int getStuHrs() {
		return stuHrs;
	}

	public void setStuHrs(int stuHrs) {
		this.stuHrs = stuHrs;
	}

	public String getStuClass() {
		return stuClass;
	}

	public void setStuClass(String stuClass) {
		this.stuClass = stuClass;
	}

	public float getStuGpa() {
		return stuGpa;
	}

	public void setStuGpa(float stuGpa) {
		this.stuGpa = stuGpa;
	}

	public Double getStuTransfer() {
		return stuTransfer;
	}

	public void setStuTransfer(Double stuTransfer) {
		this.stuTransfer = stuTransfer;
	}

	public String getDeptCode() {
		return deptCode;
	}

	public void setDeptCode(String deptCode) {
		this.deptCode = deptCode;
	}

	public String getStuPhone() {
		return stuPhone;
	}

	public void setStuPhone(String stuPhone) {
		this.stuPhone = stuPhone;
	}

	public int getProfNum() {
		return profNum;
	}

	public void setProfNum(int profNum) {
		this.profNum = profNum;
	}

	public ArrayList<EnrollEntity> getEnrollList() {
		return enrollList;
	}

	public void setEnrollList(ArrayList<EnrollEntity> enrollList) {
		this.enrollList = enrollList;
	}

	public DepartmentEntity getDepartmentEntity() {
		return departmentEntity;
	}

	public void setDepartmentEntity(DepartmentEntity departmentEntity) {
		this.departmentEntity = departmentEntity;
	}

	@Override
	public String toString() {
		return "StudentEntity{" +
			(stuNum != 0 ? "stuNum=" + stuNum + "," : "") +
			(stuLname != null ? " stuLname=" + stuLname + "," : "") +
			(stuFname != null ? " stuFname=" + stuFname + "," : "") +
			(stuInit != null ? " stuInit=" + stuInit + "," : "") +
			(stuDob != null ? " stuDob=" + stuDob + "," : "") +
			(stuHrs != 0 ? "stuHrs=" + stuHrs + "," : "") +
			(stuClass != null ? " stuClass=" + stuClass + "," : "") +
			(stuGpa != 0.0 ? "stuGpa=" + stuGpa + "," : "") +
			(stuTransfer != null ? " stuTransfer=" + stuTransfer + "," : "") +
			(deptCode != null ? " deptCode=" + deptCode + "," : "") +
			(stuPhone != null ? " stuPhone=" + stuPhone + "," : "") +
			(profNum != 0 ? "profNum=" + profNum + "," : "") +
			(enrollList != null ? " enrollList=" + enrollList + "," : "") +
			(departmentEntity != null ? " departmentEntity=" + departmentEntity + "," : "") +
			"}";
	}

}