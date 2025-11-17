package com.hospital1.entity;

import java.io.Serializable;

public class AffiliatedWithEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int physician;

	private int department;

	private boolean primaryAffiliation;

	private DepartmentEntity departmentEntity;

	private PhysicianEntity physicianEntity;

	public int getPhysician() {
		return physician;
	}

	public void setPhysician(int physician) {
		this.physician = physician;
	}

	public int getDepartment() {
		return department;
	}

	public void setDepartment(int department) {
		this.department = department;
	}

	public boolean getPrimaryAffiliation() {
		return primaryAffiliation;
	}

	public void setPrimaryAffiliation(boolean primaryAffiliation) {
		this.primaryAffiliation = primaryAffiliation;
	}

	public DepartmentEntity getDepartmentEntity() {
		return departmentEntity;
	}

	public void setDepartmentEntity(DepartmentEntity departmentEntity) {
		this.departmentEntity = departmentEntity;
	}

	public PhysicianEntity getPhysicianEntity() {
		return physicianEntity;
	}

	public void setPhysicianEntity(PhysicianEntity physicianEntity) {
		this.physicianEntity = physicianEntity;
	}

	@Override
	public String toString() {
		return "AffiliatedWithEntity{" +
			(physician != 0 ? "physician=" + physician + "," : "") +
			(department != 0 ? "department=" + department + "," : "") +
			(primaryAffiliation != false ? "primaryAffiliation=" + primaryAffiliation + "," : "") +
			(departmentEntity != null ? " departmentEntity=" + departmentEntity + "," : "") +
			(physicianEntity != null ? " physicianEntity=" + physicianEntity + "," : "") +
			"}";
	}

}