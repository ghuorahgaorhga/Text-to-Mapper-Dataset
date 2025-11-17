package com.car1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CountriesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int countryId;

	private String countryName;

	private int continent;

	private ContinentsEntity continentsEntity;

	private ArrayList<CarMakersEntity> carMakersList;

	public int getCountryId() {
		return countryId;
	}

	public void setCountryId(int countryId) {
		this.countryId = countryId;
	}

	public String getCountryName() {
		return countryName;
	}

	public void setCountryName(String countryName) {
		this.countryName = countryName;
	}

	public int getContinent() {
		return continent;
	}

	public void setContinent(int continent) {
		this.continent = continent;
	}

	public ContinentsEntity getContinentsEntity() {
		return continentsEntity;
	}

	public void setContinentsEntity(ContinentsEntity continentsEntity) {
		this.continentsEntity = continentsEntity;
	}

	public ArrayList<CarMakersEntity> getCarMakersList() {
		return carMakersList;
	}

	public void setCarMakersList(ArrayList<CarMakersEntity> carMakersList) {
		this.carMakersList = carMakersList;
	}

	@Override
	public String toString() {
		return "CountriesEntity{" +
			(countryId != 0 ? "countryId=" + countryId + "," : "") +
			(countryName != null ? " countryName=" + countryName + "," : "") +
			(continent != 0 ? "continent=" + continent + "," : "") +
			(continentsEntity != null ? " continentsEntity=" + continentsEntity + "," : "") +
			(carMakersList != null ? " carMakersList=" + carMakersList + "," : "") +
			"}";
	}

}