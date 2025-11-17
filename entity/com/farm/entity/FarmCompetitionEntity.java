package com.farm.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class FarmCompetitionEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int competitionId;

	private int year;

	private String theme;

	private int hostCityId;

	private String hosts;

	private CityEntity cityEntity;

	private ArrayList<CompetitionRecordEntity> competitionRecordList;

	public int getCompetitionId() {
		return competitionId;
	}

	public void setCompetitionId(int competitionId) {
		this.competitionId = competitionId;
	}

	public int getYear() {
		return year;
	}

	public void setYear(int year) {
		this.year = year;
	}

	public String getTheme() {
		return theme;
	}

	public void setTheme(String theme) {
		this.theme = theme;
	}

	public int getHostCityId() {
		return hostCityId;
	}

	public void setHostCityId(int hostCityId) {
		this.hostCityId = hostCityId;
	}

	public String getHosts() {
		return hosts;
	}

	public void setHosts(String hosts) {
		this.hosts = hosts;
	}

	public CityEntity getCityEntity() {
		return cityEntity;
	}

	public void setCityEntity(CityEntity cityEntity) {
		this.cityEntity = cityEntity;
	}

	public ArrayList<CompetitionRecordEntity> getCompetitionRecordList() {
		return competitionRecordList;
	}

	public void setCompetitionRecordList(ArrayList<CompetitionRecordEntity> competitionRecordList) {
		this.competitionRecordList = competitionRecordList;
	}

	@Override
	public String toString() {
		return "FarmCompetitionEntity{" +
			(competitionId != 0 ? "competitionId=" + competitionId + "," : "") +
			(year != 0 ? "year=" + year + "," : "") +
			(theme != null ? " theme=" + theme + "," : "") +
			(hostCityId != 0 ? "hostCityId=" + hostCityId + "," : "") +
			(hosts != null ? " hosts=" + hosts + "," : "") +
			(cityEntity != null ? " cityEntity=" + cityEntity + "," : "") +
			(competitionRecordList != null ? " competitionRecordList=" + competitionRecordList + "," : "") +
			"}";
	}

}