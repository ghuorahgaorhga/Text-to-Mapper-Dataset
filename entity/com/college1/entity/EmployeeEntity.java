package com.college1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class EmployeeEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int empNum;

	private String empLname;

	private String empFname;

	private String empInitial;

	private String empJobCode;

	private String empHireDate;

	private String empDob;

	private ArrayList<ClassEntity> classList;

	private DepartmentEntity departmentEntity;

	private ProfessorEntity professorEntity;

	public int getEmpNum() {
		return empNum;
	}

	public void setEmpNum(int empNum) {
		this.empNum = empNum;
	}

	public String getEmpLname() {
		return empLname;
	}

	public void setEmpLname(String empLname) {
		this.empLname = empLname;
	}

	public String getEmpFname() {
		return empFname;
	}

	public void setEmpFname(String empFname) {
		this.empFname = empFname;
	}

	public String getEmpInitial() {
		return empInitial;
	}

	public void setEmpInitial(String empInitial) {
		this.empInitial = empInitial;
	}

	public String getEmpJobCode() {
		return empJobCode;
	}

	public void setEmpJobCode(String empJobCode) {
		this.empJobCode = empJobCode;
	}

	public String getEmpHireDate() {
		return empHireDate;
	}

	public void setEmpHireDate(String empHireDate) {
		this.empHireDate = empHireDate;
	}

	public String getEmpDob() {
		return empDob;
	}

	public void setEmpDob(String empDob) {
		this.empDob = empDob;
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

	public ProfessorEntity getProfessorEntity() {
		return professorEntity;
	}

	public void setProfessorEntity(ProfessorEntity professorEntity) {
		this.professorEntity = professorEntity;
	}

	@Override
	public String toString() {
		return "EmployeeEntity{" +
			(empNum != 0 ? "empNum=" + empNum + "," : "") +
			(empLname != null ? " empLname=" + empLname + "," : "") +
			(empFname != null ? " empFname=" + empFname + "," : "") +
			(empInitial != null ? " empInitial=" + empInitial + "," : "") +
			(empJobCode != null ? " empJobCode=" + empJobCode + "," : "") +
			(empHireDate != null ? " empHireDate=" + empHireDate + "," : "") +
			(empDob != null ? " empDob=" + empDob + "," : "") +
			(classList != null ? " classList=" + classList + "," : "") +
			(departmentEntity != null ? " departmentEntity=" + departmentEntity + "," : "") +
			(professorEntity != null ? " professorEntity=" + professorEntity + "," : "") +
			"}";
	}

}