package com.election.entity;

import java.io.Serializable;

public class ElectionEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int electionId;

	private String countiesRepresented;

	private int district;

	private String delegate;

	private int party;

	private Double firstElected;

	private String committee;

	private CountyEntity countyEntity;

	private PartyEntity partyEntity;

	public int getElectionId() {
		return electionId;
	}

	public void setElectionId(int electionId) {
		this.electionId = electionId;
	}

	public String getCountiesRepresented() {
		return countiesRepresented;
	}

	public void setCountiesRepresented(String countiesRepresented) {
		this.countiesRepresented = countiesRepresented;
	}

	public int getDistrict() {
		return district;
	}

	public void setDistrict(int district) {
		this.district = district;
	}

	public String getDelegate() {
		return delegate;
	}

	public void setDelegate(String delegate) {
		this.delegate = delegate;
	}

	public int getParty() {
		return party;
	}

	public void setParty(int party) {
		this.party = party;
	}

	public Double getFirstElected() {
		return firstElected;
	}

	public void setFirstElected(Double firstElected) {
		this.firstElected = firstElected;
	}

	public String getCommittee() {
		return committee;
	}

	public void setCommittee(String committee) {
		this.committee = committee;
	}

	public CountyEntity getCountyEntity() {
		return countyEntity;
	}

	public void setCountyEntity(CountyEntity countyEntity) {
		this.countyEntity = countyEntity;
	}

	public PartyEntity getPartyEntity() {
		return partyEntity;
	}

	public void setPartyEntity(PartyEntity partyEntity) {
		this.partyEntity = partyEntity;
	}

	@Override
	public String toString() {
		return "ElectionEntity{" +
			(electionId != 0 ? "electionId=" + electionId + "," : "") +
			(countiesRepresented != null ? " countiesRepresented=" + countiesRepresented + "," : "") +
			(district != 0 ? "district=" + district + "," : "") +
			(delegate != null ? " delegate=" + delegate + "," : "") +
			(party != 0 ? "party=" + party + "," : "") +
			(firstElected != null ? " firstElected=" + firstElected + "," : "") +
			(committee != null ? " committee=" + committee + "," : "") +
			(countyEntity != null ? " countyEntity=" + countyEntity + "," : "") +
			(partyEntity != null ? " partyEntity=" + partyEntity + "," : "") +
			"}";
	}

}