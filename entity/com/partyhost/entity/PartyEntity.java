package com.partyhost.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class PartyEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int partyId;

	private String partyTheme;

	private String location;

	private String firstYear;

	private String lastYear;

	private int numberOfHosts;

	private ArrayList<PartyHostEntity> partyHostList;

	public int getPartyId() {
		return partyId;
	}

	public void setPartyId(int partyId) {
		this.partyId = partyId;
	}

	public String getPartyTheme() {
		return partyTheme;
	}

	public void setPartyTheme(String partyTheme) {
		this.partyTheme = partyTheme;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getFirstYear() {
		return firstYear;
	}

	public void setFirstYear(String firstYear) {
		this.firstYear = firstYear;
	}

	public String getLastYear() {
		return lastYear;
	}

	public void setLastYear(String lastYear) {
		this.lastYear = lastYear;
	}

	public int getNumberOfHosts() {
		return numberOfHosts;
	}

	public void setNumberOfHosts(int numberOfHosts) {
		this.numberOfHosts = numberOfHosts;
	}

	public ArrayList<PartyHostEntity> getPartyHostList() {
		return partyHostList;
	}

	public void setPartyHostList(ArrayList<PartyHostEntity> partyHostList) {
		this.partyHostList = partyHostList;
	}

	@Override
	public String toString() {
		return "PartyEntity{" +
			(partyId != 0 ? "partyId=" + partyId + "," : "") +
			(partyTheme != null ? " partyTheme=" + partyTheme + "," : "") +
			(location != null ? " location=" + location + "," : "") +
			(firstYear != null ? " firstYear=" + firstYear + "," : "") +
			(lastYear != null ? " lastYear=" + lastYear + "," : "") +
			(numberOfHosts != 0 ? "numberOfHosts=" + numberOfHosts + "," : "") +
			(partyHostList != null ? " partyHostList=" + partyHostList + "," : "") +
			"}";
	}

}