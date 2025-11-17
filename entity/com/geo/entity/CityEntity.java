package com.geo.entity;

import java.io.Serializable;

public class CityEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String cityName;

	private int population;

	private String countryName;

	private String stateName;

	private StateEntity stateEntity;

	public String getCityName() {
		return cityName;
	}

	public void setCityName(String cityName) {
		this.cityName = cityName;
	}

	public int getPopulation() {
		return population;
	}

	public void setPopulation(int population) {
		this.population = population;
	}

	public String getCountryName() {
		return countryName;
	}

	public void setCountryName(String countryName) {
		this.countryName = countryName;
	}

	public String getStateName() {
		return stateName;
	}

	public void setStateName(String stateName) {
		this.stateName = stateName;
	}

	public StateEntity getStateEntity() {
		return stateEntity;
	}

	public void setStateEntity(StateEntity stateEntity) {
		this.stateEntity = stateEntity;
	}

	@Override
	public String toString() {
		return "CityEntity{" +
			(cityName != null ? " cityName=" + cityName + "," : "") +
			(population != 0 ? "population=" + population + "," : "") +
			(countryName != null ? " countryName=" + countryName + "," : "") +
			(stateName != null ? " stateName=" + stateName + "," : "") +
			(stateEntity != null ? " stateEntity=" + stateEntity + "," : "") +
			"}";
	}

}