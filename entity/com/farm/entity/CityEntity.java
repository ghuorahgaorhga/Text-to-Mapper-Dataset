package com.farm.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CityEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int cityId;

	private String officialName;

	private String status;

	private Double areaKm2;

	private Double population;

	private String censusRanking;

	private ArrayList<FarmCompetitionEntity> farmCompetitionList;

	public int getCityId() {
		return cityId;
	}

	public void setCityId(int cityId) {
		this.cityId = cityId;
	}

	public String getOfficialName() {
		return officialName;
	}

	public void setOfficialName(String officialName) {
		this.officialName = officialName;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Double getAreaKm2() {
		return areaKm2;
	}

	public void setAreaKm2(Double areaKm2) {
		this.areaKm2 = areaKm2;
	}

	public Double getPopulation() {
		return population;
	}

	public void setPopulation(Double population) {
		this.population = population;
	}

	public String getCensusRanking() {
		return censusRanking;
	}

	public void setCensusRanking(String censusRanking) {
		this.censusRanking = censusRanking;
	}

	public ArrayList<FarmCompetitionEntity> getFarmCompetitionList() {
		return farmCompetitionList;
	}

	public void setFarmCompetitionList(ArrayList<FarmCompetitionEntity> farmCompetitionList) {
		this.farmCompetitionList = farmCompetitionList;
	}

	@Override
	public String toString() {
		return "CityEntity{" +
			(cityId != 0 ? "cityId=" + cityId + "," : "") +
			(officialName != null ? " officialName=" + officialName + "," : "") +
			(status != null ? " status=" + status + "," : "") +
			(areaKm2 != null ? " areaKm2=" + areaKm2 + "," : "") +
			(population != null ? " population=" + population + "," : "") +
			(censusRanking != null ? " censusRanking=" + censusRanking + "," : "") +
			(farmCompetitionList != null ? " farmCompetitionList=" + farmCompetitionList + "," : "") +
			"}";
	}

}