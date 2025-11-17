package com.sakila1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CountryEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int countryId;

	private String country;

	private String lastUpdate;

	private ArrayList<CityEntity> cityList;

	public int getCountryId() {
		return countryId;
	}

	public void setCountryId(int countryId) {
		this.countryId = countryId;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public String getLastUpdate() {
		return lastUpdate;
	}

	public void setLastUpdate(String lastUpdate) {
		this.lastUpdate = lastUpdate;
	}

	public ArrayList<CityEntity> getCityList() {
		return cityList;
	}

	public void setCityList(ArrayList<CityEntity> cityList) {
		this.cityList = cityList;
	}

	@Override
	public String toString() {
		return "CountryEntity{" +
			(countryId != 0 ? "countryId=" + countryId + "," : "") +
			(country != null ? " country=" + country + "," : "") +
			(lastUpdate != null ? " lastUpdate=" + lastUpdate + "," : "") +
			(cityList != null ? " cityList=" + cityList + "," : "") +
			"}";
	}

}