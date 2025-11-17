package com.departmentmanagement.entity;

import java.io.Serializable;

public class ManagementEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int departmentId;

	private int headId;

	private String temporaryActing;

	private HeadEntity headEntity;

	private DepartmentEntity departmentEntity;

	public int getDepartmentId() {
		return departmentId;
	}

	public void setDepartmentId(int departmentId) {
		this.departmentId = departmentId;
	}

	public int getHeadId() {
		return headId;
	}

	public void setHeadId(int headId) {
		this.headId = headId;
	}

	public String getTemporaryActing() {
		return temporaryActing;
	}

	public void setTemporaryActing(String temporaryActing) {
		this.temporaryActing = temporaryActing;
	}

	public HeadEntity getHeadEntity() {
		return headEntity;
	}

	public void setHeadEntity(HeadEntity headEntity) {
		this.headEntity = headEntity;
	}

	public DepartmentEntity getDepartmentEntity() {
		return departmentEntity;
	}

	public void setDepartmentEntity(DepartmentEntity departmentEntity) {
		this.departmentEntity = departmentEntity;
	}

	@Override
	public String toString() {
		return "ManagementEntity{" +
			(departmentId != 0 ? "departmentId=" + departmentId + "," : "") +
			(headId != 0 ? "headId=" + headId + "," : "") +
			(temporaryActing != null ? " temporaryActing=" + temporaryActing + "," : "") +
			(headEntity != null ? " headEntity=" + headEntity + "," : "") +
			(departmentEntity != null ? " departmentEntity=" + departmentEntity + "," : "") +
			"}";
	}

}