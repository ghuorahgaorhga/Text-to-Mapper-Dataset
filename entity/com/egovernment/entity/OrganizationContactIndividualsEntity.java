package com.egovernment.entity;

import java.io.Serializable;

public class OrganizationContactIndividualsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int individualId;

	private int organizationId;

	private String dateContactFrom;

	private String dateContactTo;

	private IndividualsEntity individualsEntity;

	private OrganizationsEntity organizationsEntity;

	public int getIndividualId() {
		return individualId;
	}

	public void setIndividualId(int individualId) {
		this.individualId = individualId;
	}

	public int getOrganizationId() {
		return organizationId;
	}

	public void setOrganizationId(int organizationId) {
		this.organizationId = organizationId;
	}

	public String getDateContactFrom() {
		return dateContactFrom;
	}

	public void setDateContactFrom(String dateContactFrom) {
		this.dateContactFrom = dateContactFrom;
	}

	public String getDateContactTo() {
		return dateContactTo;
	}

	public void setDateContactTo(String dateContactTo) {
		this.dateContactTo = dateContactTo;
	}

	public IndividualsEntity getIndividualsEntity() {
		return individualsEntity;
	}

	public void setIndividualsEntity(IndividualsEntity individualsEntity) {
		this.individualsEntity = individualsEntity;
	}

	public OrganizationsEntity getOrganizationsEntity() {
		return organizationsEntity;
	}

	public void setOrganizationsEntity(OrganizationsEntity organizationsEntity) {
		this.organizationsEntity = organizationsEntity;
	}

	@Override
	public String toString() {
		return "OrganizationContactIndividualsEntity{" +
			(individualId != 0 ? "individualId=" + individualId + "," : "") +
			(organizationId != 0 ? "organizationId=" + organizationId + "," : "") +
			(dateContactFrom != null ? " dateContactFrom=" + dateContactFrom + "," : "") +
			(dateContactTo != null ? " dateContactTo=" + dateContactTo + "," : "") +
			(individualsEntity != null ? " individualsEntity=" + individualsEntity + "," : "") +
			(organizationsEntity != null ? " organizationsEntity=" + organizationsEntity + "," : "") +
			"}";
	}

}