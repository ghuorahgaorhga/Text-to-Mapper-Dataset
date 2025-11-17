package com.world1.entity;

import java.io.Serializable;

public class CityEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int iD;

	private String name;

	private String countryCode;

	private String district;

	private int population;

	private CountryEntity countryEntity;

	public int getID() {
		return iD;
	}

	public void setID(int iD) {
		this.iD = iD;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getCountryCode() {
		return countryCode;
	}

	public void setCountryCode(String countryCode) {
		this.countryCode = countryCode;
	}

	public String getDistrict() {
		return district;
	}

	public void setDistrict(String district) {
		this.district = district;
	}

	public int getPopulation() {
		return population;
	}

	public void setPopulation(int population) {
		this.population = population;
	}

	public CountryEntity getCountryEntity() {
		return countryEntity;
	}

	public void setCountryEntity(CountryEntity countryEntity) {
		this.countryEntity = countryEntity;
	}

	@Override
	public String toString() {
		return "CityEntity{" +
			(iD != 0 ? "iD=" + iD + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(countryCode != null ? " countryCode=" + countryCode + "," : "") +
			(district != null ? " district=" + district + "," : "") +
			(population != 0 ? "population=" + population + "," : "") +
			(countryEntity != null ? " countryEntity=" + countryEntity + "," : "") +
			"}";
	}

}