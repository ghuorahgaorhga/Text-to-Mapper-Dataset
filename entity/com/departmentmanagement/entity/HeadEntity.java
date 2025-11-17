package com.departmentmanagement.entity;

import java.io.Serializable;

public class HeadEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int headId;

	private String name;

	private String bornState;

	private Double age;

	private ManagementEntity managementEntity;

	public int getHeadId() {
		return headId;
	}

	public void setHeadId(int headId) {
		this.headId = headId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getBornState() {
		return bornState;
	}

	public void setBornState(String bornState) {
		this.bornState = bornState;
	}

	public Double getAge() {
		return age;
	}

	public void setAge(Double age) {
		this.age = age;
	}

	public ManagementEntity getManagementEntity() {
		return managementEntity;
	}

	public void setManagementEntity(ManagementEntity managementEntity) {
		this.managementEntity = managementEntity;
	}

	@Override
	public String toString() {
		return "HeadEntity{" +
			(headId != 0 ? "headId=" + headId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(bornState != null ? " bornState=" + bornState + "," : "") +
			(age != null ? " age=" + age + "," : "") +
			(managementEntity != null ? " managementEntity=" + managementEntity + "," : "") +
			"}";
	}

}