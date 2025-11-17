package com.trackinggrantsforresearch.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class OrganisationTypesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String organisationType;

	private String organisationTypeDescription;

	private ArrayList<OrganisationsEntity> organisationsList;

	public String getOrganisationType() {
		return organisationType;
	}

	public void setOrganisationType(String organisationType) {
		this.organisationType = organisationType;
	}

	public String getOrganisationTypeDescription() {
		return organisationTypeDescription;
	}

	public void setOrganisationTypeDescription(String organisationTypeDescription) {
		this.organisationTypeDescription = organisationTypeDescription;
	}

	public ArrayList<OrganisationsEntity> getOrganisationsList() {
		return organisationsList;
	}

	public void setOrganisationsList(ArrayList<OrganisationsEntity> organisationsList) {
		this.organisationsList = organisationsList;
	}

	@Override
	public String toString() {
		return "OrganisationTypesEntity{" +
			(organisationType != null ? " organisationType=" + organisationType + "," : "") +
			(organisationTypeDescription != null ? " organisationTypeDescription=" + organisationTypeDescription + "," : "") +
			(organisationsList != null ? " organisationsList=" + organisationsList + "," : "") +
			"}";
	}

}