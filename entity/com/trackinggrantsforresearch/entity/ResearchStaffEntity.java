package com.trackinggrantsforresearch.entity;

import java.io.Serializable;

public class ResearchStaffEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int staffId;

	private int employerOrganisationId;

	private String staffDetails;

	private OrganisationsEntity organisationsEntity;

	public int getStaffId() {
		return staffId;
	}

	public void setStaffId(int staffId) {
		this.staffId = staffId;
	}

	public int getEmployerOrganisationId() {
		return employerOrganisationId;
	}

	public void setEmployerOrganisationId(int employerOrganisationId) {
		this.employerOrganisationId = employerOrganisationId;
	}

	public String getStaffDetails() {
		return staffDetails;
	}

	public void setStaffDetails(String staffDetails) {
		this.staffDetails = staffDetails;
	}

	public OrganisationsEntity getOrganisationsEntity() {
		return organisationsEntity;
	}

	public void setOrganisationsEntity(OrganisationsEntity organisationsEntity) {
		this.organisationsEntity = organisationsEntity;
	}

	@Override
	public String toString() {
		return "ResearchStaffEntity{" +
			(staffId != 0 ? "staffId=" + staffId + "," : "") +
			(employerOrganisationId != 0 ? "employerOrganisationId=" + employerOrganisationId + "," : "") +
			(staffDetails != null ? " staffDetails=" + staffDetails + "," : "") +
			(organisationsEntity != null ? " organisationsEntity=" + organisationsEntity + "," : "") +
			"}";
	}

}