package com.college1.entity;

import java.io.Serializable;

public class ProfessorEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int empNum;

	private String deptCode;

	private String profOffice;

	private String profExtension;

	private String profHighDegree;

	private DepartmentEntity departmentEntity;

	private EmployeeEntity employeeEntity;

	public int getEmpNum() {
		return empNum;
	}

	public void setEmpNum(int empNum) {
		this.empNum = empNum;
	}

	public String getDeptCode() {
		return deptCode;
	}

	public void setDeptCode(String deptCode) {
		this.deptCode = deptCode;
	}

	public String getProfOffice() {
		return profOffice;
	}

	public void setProfOffice(String profOffice) {
		this.profOffice = profOffice;
	}

	public String getProfExtension() {
		return profExtension;
	}

	public void setProfExtension(String profExtension) {
		this.profExtension = profExtension;
	}

	public String getProfHighDegree() {
		return profHighDegree;
	}

	public void setProfHighDegree(String profHighDegree) {
		this.profHighDegree = profHighDegree;
	}

	public DepartmentEntity getDepartmentEntity() {
		return departmentEntity;
	}

	public void setDepartmentEntity(DepartmentEntity departmentEntity) {
		this.departmentEntity = departmentEntity;
	}

	public EmployeeEntity getEmployeeEntity() {
		return employeeEntity;
	}

	public void setEmployeeEntity(EmployeeEntity employeeEntity) {
		this.employeeEntity = employeeEntity;
	}

	@Override
	public String toString() {
		return "ProfessorEntity{" +
			(empNum != 0 ? "empNum=" + empNum + "," : "") +
			(deptCode != null ? " deptCode=" + deptCode + "," : "") +
			(profOffice != null ? " profOffice=" + profOffice + "," : "") +
			(profExtension != null ? " profExtension=" + profExtension + "," : "") +
			(profHighDegree != null ? " profHighDegree=" + profHighDegree + "," : "") +
			(departmentEntity != null ? " departmentEntity=" + departmentEntity + "," : "") +
			(employeeEntity != null ? " employeeEntity=" + employeeEntity + "," : "") +
			"}";
	}

}