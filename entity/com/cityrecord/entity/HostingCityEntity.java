package com.cityrecord.entity;

import java.io.Serializable;

public class HostingCityEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int year;

	private int matchId;

	private String hostCity;

	private MatchEntity matchEntity;

	private CityEntity cityEntity;

	public int getYear() {
		return year;
	}

	public void setYear(int year) {
		this.year = year;
	}

	public int getMatchId() {
		return matchId;
	}

	public void setMatchId(int matchId) {
		this.matchId = matchId;
	}

	public String getHostCity() {
		return hostCity;
	}

	public void setHostCity(String hostCity) {
		this.hostCity = hostCity;
	}

	public MatchEntity getMatchEntity() {
		return matchEntity;
	}

	public void setMatchEntity(MatchEntity matchEntity) {
		this.matchEntity = matchEntity;
	}

	public CityEntity getCityEntity() {
		return cityEntity;
	}

	public void setCityEntity(CityEntity cityEntity) {
		this.cityEntity = cityEntity;
	}

	@Override
	public String toString() {
		return "HostingCityEntity{" +
			(year != 0 ? "year=" + year + "," : "") +
			(matchId != 0 ? "matchId=" + matchId + "," : "") +
			(hostCity != null ? " hostCity=" + hostCity + "," : "") +
			(matchEntity != null ? " matchEntity=" + matchEntity + "," : "") +
			(cityEntity != null ? " cityEntity=" + cityEntity + "," : "") +
			"}";
	}

}