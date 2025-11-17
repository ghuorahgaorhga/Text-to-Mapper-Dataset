package com.egovernment.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class OrganizationsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int organizationId;

	private String dateFormed;

	private String organizationName;

	private String ukVatNumber;

	private ArrayList<OrganizationContactIndividualsEntity> organizationContactIndividualsList;

	public int getOrganizationId() {
		return organizationId;
	}

	public void setOrganizationId(int organizationId) {
		this.organizationId = organizationId;
	}

	public String getDateFormed() {
		return dateFormed;
	}

	public void setDateFormed(String dateFormed) {
		this.dateFormed = dateFormed;
	}

	public String getOrganizationName() {
		return organizationName;
	}

	public void setOrganizationName(String organizationName) {
		this.organizationName = organizationName;
	}

	public String getUkVatNumber() {
		return ukVatNumber;
	}

	public void setUkVatNumber(String ukVatNumber) {
		this.ukVatNumber = ukVatNumber;
	}

	public ArrayList<OrganizationContactIndividualsEntity> getOrganizationContactIndividualsList() {
		return organizationContactIndividualsList;
	}

	public void setOrganizationContactIndividualsList(ArrayList<OrganizationContactIndividualsEntity> organizationContactIndividualsList) {
		this.organizationContactIndividualsList = organizationContactIndividualsList;
	}

	@Override
	public String toString() {
		return "OrganizationsEntity{" +
			(organizationId != 0 ? "organizationId=" + organizationId + "," : "") +
			(dateFormed != null ? " dateFormed=" + dateFormed + "," : "") +
			(organizationName != null ? " organizationName=" + organizationName + "," : "") +
			(ukVatNumber != null ? " ukVatNumber=" + ukVatNumber + "," : "") +
			(organizationContactIndividualsList != null ? " organizationContactIndividualsList=" + organizationContactIndividualsList + "," : "") +
			"}";
	}

}