package com.gascompany.entity;

import java.io.Serializable;

public class StationCompanyEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int stationId;

	private int companyId;

	private int rankOfTheYear;

	private CompanyEntity companyEntity;

	private GasStationEntity gasStationEntity;

	public int getStationId() {
		return stationId;
	}

	public void setStationId(int stationId) {
		this.stationId = stationId;
	}

	public int getCompanyId() {
		return companyId;
	}

	public void setCompanyId(int companyId) {
		this.companyId = companyId;
	}

	public int getRankOfTheYear() {
		return rankOfTheYear;
	}

	public void setRankOfTheYear(int rankOfTheYear) {
		this.rankOfTheYear = rankOfTheYear;
	}

	public CompanyEntity getCompanyEntity() {
		return companyEntity;
	}

	public void setCompanyEntity(CompanyEntity companyEntity) {
		this.companyEntity = companyEntity;
	}

	public GasStationEntity getGasStationEntity() {
		return gasStationEntity;
	}

	public void setGasStationEntity(GasStationEntity gasStationEntity) {
		this.gasStationEntity = gasStationEntity;
	}

	@Override
	public String toString() {
		return "StationCompanyEntity{" +
			(stationId != 0 ? "stationId=" + stationId + "," : "") +
			(companyId != 0 ? "companyId=" + companyId + "," : "") +
			(rankOfTheYear != 0 ? "rankOfTheYear=" + rankOfTheYear + "," : "") +
			(companyEntity != null ? " companyEntity=" + companyEntity + "," : "") +
			(gasStationEntity != null ? " gasStationEntity=" + gasStationEntity + "," : "") +
			"}";
	}

}