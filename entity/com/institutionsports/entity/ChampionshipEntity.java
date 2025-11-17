package com.institutionsports.entity;

import java.io.Serializable;

public class ChampionshipEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int institutionId;

	private String nickname;

	private Double joined;

	private Double numberOfChampionships;

	private InstitutionEntity institutionEntity;

	public int getInstitutionId() {
		return institutionId;
	}

	public void setInstitutionId(int institutionId) {
		this.institutionId = institutionId;
	}

	public String getNickname() {
		return nickname;
	}

	public void setNickname(String nickname) {
		this.nickname = nickname;
	}

	public Double getJoined() {
		return joined;
	}

	public void setJoined(Double joined) {
		this.joined = joined;
	}

	public Double getNumberOfChampionships() {
		return numberOfChampionships;
	}

	public void setNumberOfChampionships(Double numberOfChampionships) {
		this.numberOfChampionships = numberOfChampionships;
	}

	public InstitutionEntity getInstitutionEntity() {
		return institutionEntity;
	}

	public void setInstitutionEntity(InstitutionEntity institutionEntity) {
		this.institutionEntity = institutionEntity;
	}

	@Override
	public String toString() {
		return "ChampionshipEntity{" +
			(institutionId != 0 ? "institutionId=" + institutionId + "," : "") +
			(nickname != null ? " nickname=" + nickname + "," : "") +
			(joined != null ? " joined=" + joined + "," : "") +
			(numberOfChampionships != null ? " numberOfChampionships=" + numberOfChampionships + "," : "") +
			(institutionEntity != null ? " institutionEntity=" + institutionEntity + "," : "") +
			"}";
	}

}