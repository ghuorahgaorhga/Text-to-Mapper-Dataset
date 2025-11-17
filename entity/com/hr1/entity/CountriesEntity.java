package com.hr1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CountriesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String countryId;

	private String countryName;

	private Double regionId;

	private RegionsEntity regionsEntity;

	private ArrayList<LocationsEntity> locationsList;

	public String getCountryId() {
		return countryId;
	}

	public void setCountryId(String countryId) {
		this.countryId = countryId;
	}

	public String getCountryName() {
		return countryName;
	}

	public void setCountryName(String countryName) {
		this.countryName = countryName;
	}

	public Double getRegionId() {
		return regionId;
	}

	public void setRegionId(Double regionId) {
		this.regionId = regionId;
	}

	public RegionsEntity getRegionsEntity() {
		return regionsEntity;
	}

	public void setRegionsEntity(RegionsEntity regionsEntity) {
		this.regionsEntity = regionsEntity;
	}

	public ArrayList<LocationsEntity> getLocationsList() {
		return locationsList;
	}

	public void setLocationsList(ArrayList<LocationsEntity> locationsList) {
		this.locationsList = locationsList;
	}

	@Override
	public String toString() {
		return "CountriesEntity{" +
			(countryId != null ? " countryId=" + countryId + "," : "") +
			(countryName != null ? " countryName=" + countryName + "," : "") +
			(regionId != null ? " regionId=" + regionId + "," : "") +
			(regionsEntity != null ? " regionsEntity=" + regionsEntity + "," : "") +
			(locationsList != null ? " locationsList=" + locationsList + "," : "") +
			"}";
	}

}