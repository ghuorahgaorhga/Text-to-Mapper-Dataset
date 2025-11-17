package com.companyoffice.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CompaniesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int id;

	private String name;

	private String headquarters;

	private String industry;

	private Double salesBillion;

	private Double profitsBillion;

	private Double assetsBillion;

	private String marketValueBillion;

	private ArrayList<OfficeLocationsEntity> officeLocationsList;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getHeadquarters() {
		return headquarters;
	}

	public void setHeadquarters(String headquarters) {
		this.headquarters = headquarters;
	}

	public String getIndustry() {
		return industry;
	}

	public void setIndustry(String industry) {
		this.industry = industry;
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

	public String getMarketValueBillion() {
		return marketValueBillion;
	}

	public void setMarketValueBillion(String marketValueBillion) {
		this.marketValueBillion = marketValueBillion;
	}

	public ArrayList<OfficeLocationsEntity> getOfficeLocationsList() {
		return officeLocationsList;
	}

	public void setOfficeLocationsList(ArrayList<OfficeLocationsEntity> officeLocationsList) {
		this.officeLocationsList = officeLocationsList;
	}

	@Override
	public String toString() {
		return "CompaniesEntity{" +
			(id != 0 ? "id=" + id + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(headquarters != null ? " headquarters=" + headquarters + "," : "") +
			(industry != null ? " industry=" + industry + "," : "") +
			(salesBillion != null ? " salesBillion=" + salesBillion + "," : "") +
			(profitsBillion != null ? " profitsBillion=" + profitsBillion + "," : "") +
			(assetsBillion != null ? " assetsBillion=" + assetsBillion + "," : "") +
			(marketValueBillion != null ? " marketValueBillion=" + marketValueBillion + "," : "") +
			(officeLocationsList != null ? " officeLocationsList=" + officeLocationsList + "," : "") +
			"}";
	}

}