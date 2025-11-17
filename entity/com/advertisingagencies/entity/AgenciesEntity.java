package com.advertisingagencies.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class AgenciesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int agencyId;

	private String agencyDetails;

	private ArrayList<ClientsEntity> clientsList;

	public int getAgencyId() {
		return agencyId;
	}

	public void setAgencyId(int agencyId) {
		this.agencyId = agencyId;
	}

	public String getAgencyDetails() {
		return agencyDetails;
	}

	public void setAgencyDetails(String agencyDetails) {
		this.agencyDetails = agencyDetails;
	}

	public ArrayList<ClientsEntity> getClientsList() {
		return clientsList;
	}

	public void setClientsList(ArrayList<ClientsEntity> clientsList) {
		this.clientsList = clientsList;
	}

	@Override
	public String toString() {
		return "AgenciesEntity{" +
			(agencyId != 0 ? "agencyId=" + agencyId + "," : "") +
			(agencyDetails != null ? " agencyDetails=" + agencyDetails + "," : "") +
			(clientsList != null ? " clientsList=" + clientsList + "," : "") +
			"}";
	}

}