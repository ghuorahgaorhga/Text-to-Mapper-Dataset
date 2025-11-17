package com.institutionsports.entity;

import java.io.Serializable;

public class InstitutionEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int institutionId;

	private String name;

	private String team;

	private String city;

	private String province;

	private Double founded;

	private String affiliation;

	private Double enrollment;

	private String endowment;

	private String stadium;

	private Double capacity;

	private ChampionshipEntity championshipEntity;

	public int getInstitutionId() {
		return institutionId;
	}

	public void setInstitutionId(int institutionId) {
		this.institutionId = institutionId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getTeam() {
		return team;
	}

	public void setTeam(String team) {
		this.team = team;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getProvince() {
		return province;
	}

	public void setProvince(String province) {
		this.province = province;
	}

	public Double getFounded() {
		return founded;
	}

	public void setFounded(Double founded) {
		this.founded = founded;
	}

	public String getAffiliation() {
		return affiliation;
	}

	public void setAffiliation(String affiliation) {
		this.affiliation = affiliation;
	}

	public Double getEnrollment() {
		return enrollment;
	}

	public void setEnrollment(Double enrollment) {
		this.enrollment = enrollment;
	}

	public String getEndowment() {
		return endowment;
	}

	public void setEndowment(String endowment) {
		this.endowment = endowment;
	}

	public String getStadium() {
		return stadium;
	}

	public void setStadium(String stadium) {
		this.stadium = stadium;
	}

	public Double getCapacity() {
		return capacity;
	}

	public void setCapacity(Double capacity) {
		this.capacity = capacity;
	}

	public ChampionshipEntity getChampionshipEntity() {
		return championshipEntity;
	}

	public void setChampionshipEntity(ChampionshipEntity championshipEntity) {
		this.championshipEntity = championshipEntity;
	}

	@Override
	public String toString() {
		return "InstitutionEntity{" +
			(institutionId != 0 ? "institutionId=" + institutionId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(team != null ? " team=" + team + "," : "") +
			(city != null ? " city=" + city + "," : "") +
			(province != null ? " province=" + province + "," : "") +
			(founded != null ? " founded=" + founded + "," : "") +
			(affiliation != null ? " affiliation=" + affiliation + "," : "") +
			(enrollment != null ? " enrollment=" + enrollment + "," : "") +
			(endowment != null ? " endowment=" + endowment + "," : "") +
			(stadium != null ? " stadium=" + stadium + "," : "") +
			(capacity != null ? " capacity=" + capacity + "," : "") +
			(championshipEntity != null ? " championshipEntity=" + championshipEntity + "," : "") +
			"}";
	}

}