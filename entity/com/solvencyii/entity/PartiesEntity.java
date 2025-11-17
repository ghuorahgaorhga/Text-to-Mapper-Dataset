package com.solvencyii.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class PartiesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int partyId;

	private String partyDetails;

	private ArrayList<PartiesInEventsEntity> partiesInEventsList;

	public int getPartyId() {
		return partyId;
	}

	public void setPartyId(int partyId) {
		this.partyId = partyId;
	}

	public String getPartyDetails() {
		return partyDetails;
	}

	public void setPartyDetails(String partyDetails) {
		this.partyDetails = partyDetails;
	}

	public ArrayList<PartiesInEventsEntity> getPartiesInEventsList() {
		return partiesInEventsList;
	}

	public void setPartiesInEventsList(ArrayList<PartiesInEventsEntity> partiesInEventsList) {
		this.partiesInEventsList = partiesInEventsList;
	}

	@Override
	public String toString() {
		return "PartiesEntity{" +
			(partyId != 0 ? "partyId=" + partyId + "," : "") +
			(partyDetails != null ? " partyDetails=" + partyDetails + "," : "") +
			(partiesInEventsList != null ? " partiesInEventsList=" + partiesInEventsList + "," : "") +
			"}";
	}

}