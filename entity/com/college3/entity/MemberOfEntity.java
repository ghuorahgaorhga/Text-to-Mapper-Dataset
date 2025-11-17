package com.college3.entity;

import java.io.Serializable;

public class MemberOfEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int facID;

	private int dNO;

	private String apptType;

	private DepartmentEntity departmentEntity;

	private FacultyEntity facultyEntity;

	public int getFacID() {
		return facID;
	}

	public void setFacID(int facID) {
		this.facID = facID;
	}

	public int getDNO() {
		return dNO;
	}

	public void setDNO(int dNO) {
		this.dNO = dNO;
	}

	public String getApptType() {
		return apptType;
	}

	public void setApptType(String apptType) {
		this.apptType = apptType;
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

	@Override
	public String toString() {
		return "MemberOfEntity{" +
			(facID != 0 ? "facID=" + facID + "," : "") +
			(dNO != 0 ? "dNO=" + dNO + "," : "") +
			(apptType != null ? " apptType=" + apptType + "," : "") +
			(departmentEntity != null ? " departmentEntity=" + departmentEntity + "," : "") +
			(facultyEntity != null ? " facultyEntity=" + facultyEntity + "," : "") +
			"}";
	}

}