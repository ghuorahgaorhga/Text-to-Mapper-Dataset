package com.geo.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class StateEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String stateName;

	private int population;

	private Double area;

	private String countryName;

	private String capital;

	private Double density;

	private ArrayList<CityEntity> cityList;

	private ArrayList<StateEntity> stateList;

	private ArrayList<HighlowEntity> highlowList;

	private ArrayList<MountainEntity> mountainList;

	private ArrayList<RiverEntity> riverList;

	public String getStateName() {
		return stateName;
	}

	public void setStateName(String stateName) {
		this.stateName = stateName;
	}

	public int getPopulation() {
		return population;
	}

	public void setPopulation(int population) {
		this.population = population;
	}

	public Double getArea() {
		return area;
	}

	public void setArea(Double area) {
		this.area = area;
	}

	public String getCountryName() {
		return countryName;
	}

	public void setCountryName(String countryName) {
		this.countryName = countryName;
	}

	public String getCapital() {
		return capital;
	}

	public void setCapital(String capital) {
		this.capital = capital;
	}

	public Double getDensity() {
		return density;
	}

	public void setDensity(Double density) {
		this.density = density;
	}

	public ArrayList<CityEntity> getCityList() {
		return cityList;
	}

	public void setCityList(ArrayList<CityEntity> cityList) {
		this.cityList = cityList;
	}

	public ArrayList<StateEntity> getStateList() {
		return stateList;
	}

	public void setStateList(ArrayList<StateEntity> stateList) {
		this.stateList = stateList;
	}

	public ArrayList<HighlowEntity> getHighlowList() {
		return highlowList;
	}

	public void setHighlowList(ArrayList<HighlowEntity> highlowList) {
		this.highlowList = highlowList;
	}

	public ArrayList<MountainEntity> getMountainList() {
		return mountainList;
	}

	public void setMountainList(ArrayList<MountainEntity> mountainList) {
		this.mountainList = mountainList;
	}

	public ArrayList<RiverEntity> getRiverList() {
		return riverList;
	}

	public void setRiverList(ArrayList<RiverEntity> riverList) {
		this.riverList = riverList;
	}

	@Override
	public String toString() {
		return "StateEntity{" +
			(stateName != null ? " stateName=" + stateName + "," : "") +
			(population != 0 ? "population=" + population + "," : "") +
			(area != null ? " area=" + area + "," : "") +
			(countryName != null ? " countryName=" + countryName + "," : "") +
			(capital != null ? " capital=" + capital + "," : "") +
			(density != null ? " density=" + density + "," : "") +
			(cityList != null ? " cityList=" + cityList + "," : "") +
			(stateList != null ? " stateList=" + stateList + "," : "") +
			(highlowList != null ? " highlowList=" + highlowList + "," : "") +
			(mountainList != null ? " mountainList=" + mountainList + "," : "") +
			(riverList != null ? " riverList=" + riverList + "," : "") +
			"}";
	}

}