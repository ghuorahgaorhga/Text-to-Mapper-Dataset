package com.election.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class PartyEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int partyId;

	private Double year;

	private String party;

	private String governor;

	private String lieutenantGovernor;

	private String comptroller;

	private String attorneyGeneral;

	private String uSSenate;

	private ArrayList<ElectionEntity> electionList;

	public int getPartyId() {
		return partyId;
	}

	public void setPartyId(int partyId) {
		this.partyId = partyId;
	}

	public Double getYear() {
		return year;
	}

	public void setYear(Double year) {
		this.year = year;
	}

	public String getParty() {
		return party;
	}

	public void setParty(String party) {
		this.party = party;
	}

	public String getGovernor() {
		return governor;
	}

	public void setGovernor(String governor) {
		this.governor = governor;
	}

	public String getLieutenantGovernor() {
		return lieutenantGovernor;
	}

	public void setLieutenantGovernor(String lieutenantGovernor) {
		this.lieutenantGovernor = lieutenantGovernor;
	}

	public String getComptroller() {
		return comptroller;
	}

	public void setComptroller(String comptroller) {
		this.comptroller = comptroller;
	}

	public String getAttorneyGeneral() {
		return attorneyGeneral;
	}

	public void setAttorneyGeneral(String attorneyGeneral) {
		this.attorneyGeneral = attorneyGeneral;
	}

	public String getUSSenate() {
		return uSSenate;
	}

	public void setUSSenate(String uSSenate) {
		this.uSSenate = uSSenate;
	}

	public ArrayList<ElectionEntity> getElectionList() {
		return electionList;
	}

	public void setElectionList(ArrayList<ElectionEntity> electionList) {
		this.electionList = electionList;
	}

	@Override
	public String toString() {
		return "PartyEntity{" +
			(partyId != 0 ? "partyId=" + partyId + "," : "") +
			(year != null ? " year=" + year + "," : "") +
			(party != null ? " party=" + party + "," : "") +
			(governor != null ? " governor=" + governor + "," : "") +
			(lieutenantGovernor != null ? " lieutenantGovernor=" + lieutenantGovernor + "," : "") +
			(comptroller != null ? " comptroller=" + comptroller + "," : "") +
			(attorneyGeneral != null ? " attorneyGeneral=" + attorneyGeneral + "," : "") +
			(uSSenate != null ? " uSSenate=" + uSSenate + "," : "") +
			(electionList != null ? " electionList=" + electionList + "," : "") +
			"}";
	}

}