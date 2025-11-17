package com.egovernment.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class IndividualsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int individualId;

	private String individualFirstName;

	private String individualMiddleName;

	private String inidividualPhone;

	private String individualEmail;

	private String individualAddress;

	private String individualLastName;

	private ArrayList<OrganizationContactIndividualsEntity> organizationContactIndividualsList;

	public int getIndividualId() {
		return individualId;
	}

	public void setIndividualId(int individualId) {
		this.individualId = individualId;
	}

	public String getIndividualFirstName() {
		return individualFirstName;
	}

	public void setIndividualFirstName(String individualFirstName) {
		this.individualFirstName = individualFirstName;
	}

	public String getIndividualMiddleName() {
		return individualMiddleName;
	}

	public void setIndividualMiddleName(String individualMiddleName) {
		this.individualMiddleName = individualMiddleName;
	}

	public String getInidividualPhone() {
		return inidividualPhone;
	}

	public void setInidividualPhone(String inidividualPhone) {
		this.inidividualPhone = inidividualPhone;
	}

	public String getIndividualEmail() {
		return individualEmail;
	}

	public void setIndividualEmail(String individualEmail) {
		this.individualEmail = individualEmail;
	}

	public String getIndividualAddress() {
		return individualAddress;
	}

	public void setIndividualAddress(String individualAddress) {
		this.individualAddress = individualAddress;
	}

	public String getIndividualLastName() {
		return individualLastName;
	}

	public void setIndividualLastName(String individualLastName) {
		this.individualLastName = individualLastName;
	}

	public ArrayList<OrganizationContactIndividualsEntity> getOrganizationContactIndividualsList() {
		return organizationContactIndividualsList;
	}

	public void setOrganizationContactIndividualsList(ArrayList<OrganizationContactIndividualsEntity> organizationContactIndividualsList) {
		this.organizationContactIndividualsList = organizationContactIndividualsList;
	}

	@Override
	public String toString() {
		return "IndividualsEntity{" +
			(individualId != 0 ? "individualId=" + individualId + "," : "") +
			(individualFirstName != null ? " individualFirstName=" + individualFirstName + "," : "") +
			(individualMiddleName != null ? " individualMiddleName=" + individualMiddleName + "," : "") +
			(inidividualPhone != null ? " inidividualPhone=" + inidividualPhone + "," : "") +
			(individualEmail != null ? " individualEmail=" + individualEmail + "," : "") +
			(individualAddress != null ? " individualAddress=" + individualAddress + "," : "") +
			(individualLastName != null ? " individualLastName=" + individualLastName + "," : "") +
			(organizationContactIndividualsList != null ? " organizationContactIndividualsList=" + organizationContactIndividualsList + "," : "") +
			"}";
	}

}