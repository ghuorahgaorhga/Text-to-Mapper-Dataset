package com.sportscompetition.entity;

import java.io.Serializable;

public class CompetitionEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int competitionId;

	private Double year;

	private String competitionType;

	private String country;

	private CompetitionResultEntity competitionResultEntity;

	public int getCompetitionId() {
		return competitionId;
	}

	public void setCompetitionId(int competitionId) {
		this.competitionId = competitionId;
	}

	public Double getYear() {
		return year;
	}

	public void setYear(Double year) {
		this.year = year;
	}

	public String getCompetitionType() {
		return competitionType;
	}

	public void setCompetitionType(String competitionType) {
		this.competitionType = competitionType;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public CompetitionResultEntity getCompetitionResultEntity() {
		return competitionResultEntity;
	}

	public void setCompetitionResultEntity(CompetitionResultEntity competitionResultEntity) {
		this.competitionResultEntity = competitionResultEntity;
	}

	@Override
	public String toString() {
		return "CompetitionEntity{" +
			(competitionId != 0 ? "competitionId=" + competitionId + "," : "") +
			(year != null ? " year=" + year + "," : "") +
			(competitionType != null ? " competitionType=" + competitionType + "," : "") +
			(country != null ? " country=" + country + "," : "") +
			(competitionResultEntity != null ? " competitionResultEntity=" + competitionResultEntity + "," : "") +
			"}";
	}

}