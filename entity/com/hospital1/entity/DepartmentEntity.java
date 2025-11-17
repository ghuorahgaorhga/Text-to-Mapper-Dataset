package com.hospital1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class DepartmentEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int departmentID;

	private String name;

	private int head;

	private PhysicianEntity physicianEntity;

	private ArrayList<AffiliatedWithEntity> affiliatedWithList;

	public int getDepartmentID() {
		return departmentID;
	}

	public void setDepartmentID(int departmentID) {
		this.departmentID = departmentID;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getHead() {
		return head;
	}

	public void setHead(int head) {
		this.head = head;
	}

	public PhysicianEntity getPhysicianEntity() {
		return physicianEntity;
	}

	public void setPhysicianEntity(PhysicianEntity physicianEntity) {
		this.physicianEntity = physicianEntity;
	}

	public ArrayList<AffiliatedWithEntity> getAffiliatedWithList() {
		return affiliatedWithList;
	}

	public void setAffiliatedWithList(ArrayList<AffiliatedWithEntity> affiliatedWithList) {
		this.affiliatedWithList = affiliatedWithList;
	}

	@Override
	public String toString() {
		return "DepartmentEntity{" +
			(departmentID != 0 ? "departmentID=" + departmentID + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(head != 0 ? "head=" + head + "," : "") +
			(physicianEntity != null ? " physicianEntity=" + physicianEntity + "," : "") +
			(affiliatedWithList != null ? " affiliatedWithList=" + affiliatedWithList + "," : "") +
			"}";
	}

}