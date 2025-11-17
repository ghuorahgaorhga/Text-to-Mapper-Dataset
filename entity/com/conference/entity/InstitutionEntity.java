package com.conference.entity;

import java.io.Serializable;

public class InstitutionEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int institutionId;

	private String institutionName;

	private String location;

	private int founded;

	private StaffEntity staffEntity;

	public int getInstitutionId() {
		return institutionId;
	}

	public void setInstitutionId(int institutionId) {
		this.institutionId = institutionId;
	}

	public String getInstitutionName() {
		return institutionName;
	}

	public void setInstitutionName(String institutionName) {
		this.institutionName = institutionName;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public int getFounded() {
		return founded;
	}

	public void setFounded(int founded) {
		this.founded = founded;
	}

	public StaffEntity getStaffEntity() {
		return staffEntity;
	}

	public void setStaffEntity(StaffEntity staffEntity) {
		this.staffEntity = staffEntity;
	}

	@Override
	public String toString() {
		return "InstitutionEntity{" +
			(institutionId != 0 ? "institutionId=" + institutionId + "," : "") +
			(institutionName != null ? " institutionName=" + institutionName + "," : "") +
			(location != null ? " location=" + location + "," : "") +
			(founded != 0 ? "founded=" + founded + "," : "") +
			(staffEntity != null ? " staffEntity=" + staffEntity + "," : "") +
			"}";
	}

}