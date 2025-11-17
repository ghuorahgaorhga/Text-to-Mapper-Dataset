package com.egovernment.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class PartiesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int partyId;

	private String paymentMethodCode;

	private String partyPhone;

	private String partyEmail;

	private ArrayList<PartyAddressesEntity> partyAddressesList;

	private ArrayList<PartyFormsEntity> partyFormsList;

	private ArrayList<PartyServicesEntity> partyServicesList;

	public int getPartyId() {
		return partyId;
	}

	public void setPartyId(int partyId) {
		this.partyId = partyId;
	}

	public String getPaymentMethodCode() {
		return paymentMethodCode;
	}

	public void setPaymentMethodCode(String paymentMethodCode) {
		this.paymentMethodCode = paymentMethodCode;
	}

	public String getPartyPhone() {
		return partyPhone;
	}

	public void setPartyPhone(String partyPhone) {
		this.partyPhone = partyPhone;
	}

	public String getPartyEmail() {
		return partyEmail;
	}

	public void setPartyEmail(String partyEmail) {
		this.partyEmail = partyEmail;
	}

	public ArrayList<PartyAddressesEntity> getPartyAddressesList() {
		return partyAddressesList;
	}

	public void setPartyAddressesList(ArrayList<PartyAddressesEntity> partyAddressesList) {
		this.partyAddressesList = partyAddressesList;
	}

	public ArrayList<PartyFormsEntity> getPartyFormsList() {
		return partyFormsList;
	}

	public void setPartyFormsList(ArrayList<PartyFormsEntity> partyFormsList) {
		this.partyFormsList = partyFormsList;
	}

	public ArrayList<PartyServicesEntity> getPartyServicesList() {
		return partyServicesList;
	}

	public void setPartyServicesList(ArrayList<PartyServicesEntity> partyServicesList) {
		this.partyServicesList = partyServicesList;
	}

	@Override
	public String toString() {
		return "PartiesEntity{" +
			(partyId != 0 ? "partyId=" + partyId + "," : "") +
			(paymentMethodCode != null ? " paymentMethodCode=" + paymentMethodCode + "," : "") +
			(partyPhone != null ? " partyPhone=" + partyPhone + "," : "") +
			(partyEmail != null ? " partyEmail=" + partyEmail + "," : "") +
			(partyAddressesList != null ? " partyAddressesList=" + partyAddressesList + "," : "") +
			(partyFormsList != null ? " partyFormsList=" + partyFormsList + "," : "") +
			(partyServicesList != null ? " partyServicesList=" + partyServicesList + "," : "") +
			"}";
	}

}