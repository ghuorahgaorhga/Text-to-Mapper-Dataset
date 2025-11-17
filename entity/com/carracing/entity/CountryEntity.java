package com.carracing.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CountryEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int countryId;

	private String country;

	private String capital;

	private String officialNativeLanguage;

	private String regoin;

	private ArrayList<DriverEntity> driverList;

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

	public String getCapital() {
		return capital;
	}

	public void setCapital(String capital) {
		this.capital = capital;
	}

	public String getOfficialNativeLanguage() {
		return officialNativeLanguage;
	}

	public void setOfficialNativeLanguage(String officialNativeLanguage) {
		this.officialNativeLanguage = officialNativeLanguage;
	}

	public String getRegoin() {
		return regoin;
	}

	public void setRegoin(String regoin) {
		this.regoin = regoin;
	}

	public ArrayList<DriverEntity> getDriverList() {
		return driverList;
	}

	public void setDriverList(ArrayList<DriverEntity> driverList) {
		this.driverList = driverList;
	}

	@Override
	public String toString() {
		return "CountryEntity{" +
			(countryId != 0 ? "countryId=" + countryId + "," : "") +
			(country != null ? " country=" + country + "," : "") +
			(capital != null ? " capital=" + capital + "," : "") +
			(officialNativeLanguage != null ? " officialNativeLanguage=" + officialNativeLanguage + "," : "") +
			(regoin != null ? " regoin=" + regoin + "," : "") +
			(driverList != null ? " driverList=" + driverList + "," : "") +
			"}";
	}

}