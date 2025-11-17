package com.trackinggrantsforresearch.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class OrganisationsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int organisationId;

	private String organisationType;

	private String organisationDetails;

	private ArrayList<GrantsEntity> grantsList;

	private OrganisationTypesEntity organisationTypesEntity;

	private ArrayList<ProjectsEntity> projectsList;

	private ArrayList<ResearchStaffEntity> researchStaffList;

	public int getOrganisationId() {
		return organisationId;
	}

	public void setOrganisationId(int organisationId) {
		this.organisationId = organisationId;
	}

	public String getOrganisationType() {
		return organisationType;
	}

	public void setOrganisationType(String organisationType) {
		this.organisationType = organisationType;
	}

	public String getOrganisationDetails() {
		return organisationDetails;
	}

	public void setOrganisationDetails(String organisationDetails) {
		this.organisationDetails = organisationDetails;
	}

	public ArrayList<GrantsEntity> getGrantsList() {
		return grantsList;
	}

	public void setGrantsList(ArrayList<GrantsEntity> grantsList) {
		this.grantsList = grantsList;
	}

	public OrganisationTypesEntity getOrganisationTypesEntity() {
		return organisationTypesEntity;
	}

	public void setOrganisationTypesEntity(OrganisationTypesEntity organisationTypesEntity) {
		this.organisationTypesEntity = organisationTypesEntity;
	}

	public ArrayList<ProjectsEntity> getProjectsList() {
		return projectsList;
	}

	public void setProjectsList(ArrayList<ProjectsEntity> projectsList) {
		this.projectsList = projectsList;
	}

	public ArrayList<ResearchStaffEntity> getResearchStaffList() {
		return researchStaffList;
	}

	public void setResearchStaffList(ArrayList<ResearchStaffEntity> researchStaffList) {
		this.researchStaffList = researchStaffList;
	}

	@Override
	public String toString() {
		return "OrganisationsEntity{" +
			(organisationId != 0 ? "organisationId=" + organisationId + "," : "") +
			(organisationType != null ? " organisationType=" + organisationType + "," : "") +
			(organisationDetails != null ? " organisationDetails=" + organisationDetails + "," : "") +
			(grantsList != null ? " grantsList=" + grantsList + "," : "") +
			(organisationTypesEntity != null ? " organisationTypesEntity=" + organisationTypesEntity + "," : "") +
			(projectsList != null ? " projectsList=" + projectsList + "," : "") +
			(researchStaffList != null ? " researchStaffList=" + researchStaffList + "," : "") +
			"}";
	}

}