package com.proteininstitute.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class InstitutionEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String institutionId;

	private String institution;

	private String location;

	private Double founded;

	private String type;

	private int enrollment;

	private String team;

	private String primaryConference;

	private String buildingId;

	private BuildingEntity buildingEntity;

	private ArrayList<ProteinEntity> proteinList;

	public String getInstitutionId() {
		return institutionId;
	}

	public void setInstitutionId(String institutionId) {
		this.institutionId = institutionId;
	}

	public String getInstitution() {
		return institution;
	}

	public void setInstitution(String institution) {
		this.institution = institution;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public Double getFounded() {
		return founded;
	}

	public void setFounded(Double founded) {
		this.founded = founded;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public int getEnrollment() {
		return enrollment;
	}

	public void setEnrollment(int enrollment) {
		this.enrollment = enrollment;
	}

	public String getTeam() {
		return team;
	}

	public void setTeam(String team) {
		this.team = team;
	}

	public String getPrimaryConference() {
		return primaryConference;
	}

	public void setPrimaryConference(String primaryConference) {
		this.primaryConference = primaryConference;
	}

	public String getBuildingId() {
		return buildingId;
	}

	public void setBuildingId(String buildingId) {
		this.buildingId = buildingId;
	}

	public BuildingEntity getBuildingEntity() {
		return buildingEntity;
	}

	public void setBuildingEntity(BuildingEntity buildingEntity) {
		this.buildingEntity = buildingEntity;
	}

	public ArrayList<ProteinEntity> getProteinList() {
		return proteinList;
	}

	public void setProteinList(ArrayList<ProteinEntity> proteinList) {
		this.proteinList = proteinList;
	}

	@Override
	public String toString() {
		return "InstitutionEntity{" +
			(institutionId != null ? " institutionId=" + institutionId + "," : "") +
			(institution != null ? " institution=" + institution + "," : "") +
			(location != null ? " location=" + location + "," : "") +
			(founded != null ? " founded=" + founded + "," : "") +
			(type != null ? " type=" + type + "," : "") +
			(enrollment != 0 ? "enrollment=" + enrollment + "," : "") +
			(team != null ? " team=" + team + "," : "") +
			(primaryConference != null ? " primaryConference=" + primaryConference + "," : "") +
			(buildingId != null ? " buildingId=" + buildingId + "," : "") +
			(buildingEntity != null ? " buildingEntity=" + buildingEntity + "," : "") +
			(proteinList != null ? " proteinList=" + proteinList + "," : "") +
			"}";
	}

}