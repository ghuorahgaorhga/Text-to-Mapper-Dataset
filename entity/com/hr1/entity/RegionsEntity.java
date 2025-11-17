package com.hr1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class RegionsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private Double regionId;

	private String regionName;

	private ArrayList<CountriesEntity> countriesList;

	public Double getRegionId() {
		return regionId;
	}

	public void setRegionId(Double regionId) {
		this.regionId = regionId;
	}

	public String getRegionName() {
		return regionName;
	}

	public void setRegionName(String regionName) {
		this.regionName = regionName;
	}

	public ArrayList<CountriesEntity> getCountriesList() {
		return countriesList;
	}

	public void setCountriesList(ArrayList<CountriesEntity> countriesList) {
		this.countriesList = countriesList;
	}

	@Override
	public String toString() {
		return "RegionsEntity{" +
			(regionId != null ? " regionId=" + regionId + "," : "") +
			(regionName != null ? " regionName=" + regionName + "," : "") +
			(countriesList != null ? " countriesList=" + countriesList + "," : "") +
			"}";
	}

}