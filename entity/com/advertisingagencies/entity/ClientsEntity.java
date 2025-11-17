package com.advertisingagencies.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ClientsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int clientId;

	private int agencyId;

	private String sicCode;

	private String clientDetails;

	private AgenciesEntity agenciesEntity;

	private ArrayList<InvoicesEntity> invoicesList;

	private ArrayList<MeetingsEntity> meetingsList;

	public int getClientId() {
		return clientId;
	}

	public void setClientId(int clientId) {
		this.clientId = clientId;
	}

	public int getAgencyId() {
		return agencyId;
	}

	public void setAgencyId(int agencyId) {
		this.agencyId = agencyId;
	}

	public String getSicCode() {
		return sicCode;
	}

	public void setSicCode(String sicCode) {
		this.sicCode = sicCode;
	}

	public String getClientDetails() {
		return clientDetails;
	}

	public void setClientDetails(String clientDetails) {
		this.clientDetails = clientDetails;
	}

	public AgenciesEntity getAgenciesEntity() {
		return agenciesEntity;
	}

	public void setAgenciesEntity(AgenciesEntity agenciesEntity) {
		this.agenciesEntity = agenciesEntity;
	}

	public ArrayList<InvoicesEntity> getInvoicesList() {
		return invoicesList;
	}

	public void setInvoicesList(ArrayList<InvoicesEntity> invoicesList) {
		this.invoicesList = invoicesList;
	}

	public ArrayList<MeetingsEntity> getMeetingsList() {
		return meetingsList;
	}

	public void setMeetingsList(ArrayList<MeetingsEntity> meetingsList) {
		this.meetingsList = meetingsList;
	}

	@Override
	public String toString() {
		return "ClientsEntity{" +
			(clientId != 0 ? "clientId=" + clientId + "," : "") +
			(agencyId != 0 ? "agencyId=" + agencyId + "," : "") +
			(sicCode != null ? " sicCode=" + sicCode + "," : "") +
			(clientDetails != null ? " clientDetails=" + clientDetails + "," : "") +
			(agenciesEntity != null ? " agenciesEntity=" + agenciesEntity + "," : "") +
			(invoicesList != null ? " invoicesList=" + invoicesList + "," : "") +
			(meetingsList != null ? " meetingsList=" + meetingsList + "," : "") +
			"}";
	}

}