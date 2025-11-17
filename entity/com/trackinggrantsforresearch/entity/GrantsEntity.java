package com.trackinggrantsforresearch.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class GrantsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int grantId;

	private int organisationId;

	private Double grantAmount;

	private String grantStartDate;

	private String grantEndDate;

	private String otherDetails;

	private ArrayList<DocumentsEntity> documentsList;

	private OrganisationsEntity organisationsEntity;

	public int getGrantId() {
		return grantId;
	}

	public void setGrantId(int grantId) {
		this.grantId = grantId;
	}

	public int getOrganisationId() {
		return organisationId;
	}

	public void setOrganisationId(int organisationId) {
		this.organisationId = organisationId;
	}

	public Double getGrantAmount() {
		return grantAmount;
	}

	public void setGrantAmount(Double grantAmount) {
		this.grantAmount = grantAmount;
	}

	public String getGrantStartDate() {
		return grantStartDate;
	}

	public void setGrantStartDate(String grantStartDate) {
		this.grantStartDate = grantStartDate;
	}

	public String getGrantEndDate() {
		return grantEndDate;
	}

	public void setGrantEndDate(String grantEndDate) {
		this.grantEndDate = grantEndDate;
	}

	public String getOtherDetails() {
		return otherDetails;
	}

	public void setOtherDetails(String otherDetails) {
		this.otherDetails = otherDetails;
	}

	public ArrayList<DocumentsEntity> getDocumentsList() {
		return documentsList;
	}

	public void setDocumentsList(ArrayList<DocumentsEntity> documentsList) {
		this.documentsList = documentsList;
	}

	public OrganisationsEntity getOrganisationsEntity() {
		return organisationsEntity;
	}

	public void setOrganisationsEntity(OrganisationsEntity organisationsEntity) {
		this.organisationsEntity = organisationsEntity;
	}

	@Override
	public String toString() {
		return "GrantsEntity{" +
			(grantId != 0 ? "grantId=" + grantId + "," : "") +
			(organisationId != 0 ? "organisationId=" + organisationId + "," : "") +
			(grantAmount != null ? " grantAmount=" + grantAmount + "," : "") +
			(grantStartDate != null ? " grantStartDate=" + grantStartDate + "," : "") +
			(grantEndDate != null ? " grantEndDate=" + grantEndDate + "," : "") +
			(otherDetails != null ? " otherDetails=" + otherDetails + "," : "") +
			(documentsList != null ? " documentsList=" + documentsList + "," : "") +
			(organisationsEntity != null ? " organisationsEntity=" + organisationsEntity + "," : "") +
			"}";
	}

}