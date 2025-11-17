package com.gascompany.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CompanyEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int companyId;

	private int rank;

	private String company;

	private String headquarters;

	private String mainIndustry;

	private Double salesBillion;

	private Double profitsBillion;

	private Double assetsBillion;

	private Double marketValue;

	private ArrayList<StationCompanyEntity> stationCompanyList;

	public int getCompanyId() {
		return companyId;
	}

	public void setCompanyId(int companyId) {
		this.companyId = companyId;
	}

	public int getRank() {
		return rank;
	}

	public void setRank(int rank) {
		this.rank = rank;
	}

	public String getCompany() {
		return company;
	}

	public void setCompany(String company) {
		this.company = company;
	}

	public String getHeadquarters() {
		return headquarters;
	}

	public void setHeadquarters(String headquarters) {
		this.headquarters = headquarters;
	}

	public String getMainIndustry() {
		return mainIndustry;
	}

	public void setMainIndustry(String mainIndustry) {
		this.mainIndustry = mainIndustry;
	}

	public Double getSalesBillion() {
		return salesBillion;
	}

	public void setSalesBillion(Double salesBillion) {
		this.salesBillion = salesBillion;
	}

	public Double getProfitsBillion() {
		return profitsBillion;
	}

	public void setProfitsBillion(Double profitsBillion) {
		this.profitsBillion = profitsBillion;
	}

	public Double getAssetsBillion() {
		return assetsBillion;
	}

	public void setAssetsBillion(Double assetsBillion) {
		this.assetsBillion = assetsBillion;
	}

	public Double getMarketValue() {
		return marketValue;
	}

	public void setMarketValue(Double marketValue) {
		this.marketValue = marketValue;
	}

	public ArrayList<StationCompanyEntity> getStationCompanyList() {
		return stationCompanyList;
	}

	public void setStationCompanyList(ArrayList<StationCompanyEntity> stationCompanyList) {
		this.stationCompanyList = stationCompanyList;
	}

	@Override
	public String toString() {
		return "CompanyEntity{" +
			(companyId != 0 ? "companyId=" + companyId + "," : "") +
			(rank != 0 ? "rank=" + rank + "," : "") +
			(company != null ? " company=" + company + "," : "") +
			(headquarters != null ? " headquarters=" + headquarters + "," : "") +
			(mainIndustry != null ? " mainIndustry=" + mainIndustry + "," : "") +
			(salesBillion != null ? " salesBillion=" + salesBillion + "," : "") +
			(profitsBillion != null ? " profitsBillion=" + profitsBillion + "," : "") +
			(assetsBillion != null ? " assetsBillion=" + assetsBillion + "," : "") +
			(marketValue != null ? " marketValue=" + marketValue + "," : "") +
			(stationCompanyList != null ? " stationCompanyList=" + stationCompanyList + "," : "") +
			"}";
	}

}