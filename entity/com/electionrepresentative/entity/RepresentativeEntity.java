package com.electionrepresentative.entity;

import java.io.Serializable;

public class RepresentativeEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int representativeId;

	private String name;

	private String state;

	private String party;

	private String lifespan;

	private ElectionEntity electionEntity;

	public int getRepresentativeId() {
		return representativeId;
	}

	public void setRepresentativeId(int representativeId) {
		this.representativeId = representativeId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getParty() {
		return party;
	}

	public void setParty(String party) {
		this.party = party;
	}

	public String getLifespan() {
		return lifespan;
	}

	public void setLifespan(String lifespan) {
		this.lifespan = lifespan;
	}

	public ElectionEntity getElectionEntity() {
		return electionEntity;
	}

	public void setElectionEntity(ElectionEntity electionEntity) {
		this.electionEntity = electionEntity;
	}

	@Override
	public String toString() {
		return "RepresentativeEntity{" +
			(representativeId != 0 ? "representativeId=" + representativeId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(state != null ? " state=" + state + "," : "") +
			(party != null ? " party=" + party + "," : "") +
			(lifespan != null ? " lifespan=" + lifespan + "," : "") +
			(electionEntity != null ? " electionEntity=" + electionEntity + "," : "") +
			"}";
	}

}