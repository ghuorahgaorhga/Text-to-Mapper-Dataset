package com.countypublicsafety.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CountyPublicSafetyEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int countyId;

	private String name;

	private int population;

	private int policeOfficers;

	private int residentsPerOfficer;

	private int caseBurden;

	private Double crimeRate;

	private String policeForce;

	private String location;

	private ArrayList<CityEntity> cityList;

	public int getCountyId() {
		return countyId;
	}

	public void setCountyId(int countyId) {
		this.countyId = countyId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getPopulation() {
		return population;
	}

	public void setPopulation(int population) {
		this.population = population;
	}

	public int getPoliceOfficers() {
		return policeOfficers;
	}

	public void setPoliceOfficers(int policeOfficers) {
		this.policeOfficers = policeOfficers;
	}

	public int getResidentsPerOfficer() {
		return residentsPerOfficer;
	}

	public void setResidentsPerOfficer(int residentsPerOfficer) {
		this.residentsPerOfficer = residentsPerOfficer;
	}

	public int getCaseBurden() {
		return caseBurden;
	}

	public void setCaseBurden(int caseBurden) {
		this.caseBurden = caseBurden;
	}

	public Double getCrimeRate() {
		return crimeRate;
	}

	public void setCrimeRate(Double crimeRate) {
		this.crimeRate = crimeRate;
	}

	public String getPoliceForce() {
		return policeForce;
	}

	public void setPoliceForce(String policeForce) {
		this.policeForce = policeForce;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public ArrayList<CityEntity> getCityList() {
		return cityList;
	}

	public void setCityList(ArrayList<CityEntity> cityList) {
		this.cityList = cityList;
	}

	@Override
	public String toString() {
		return "CountyPublicSafetyEntity{" +
			(countyId != 0 ? "countyId=" + countyId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(population != 0 ? "population=" + population + "," : "") +
			(policeOfficers != 0 ? "policeOfficers=" + policeOfficers + "," : "") +
			(residentsPerOfficer != 0 ? "residentsPerOfficer=" + residentsPerOfficer + "," : "") +
			(caseBurden != 0 ? "caseBurden=" + caseBurden + "," : "") +
			(crimeRate != null ? " crimeRate=" + crimeRate + "," : "") +
			(policeForce != null ? " policeForce=" + policeForce + "," : "") +
			(location != null ? " location=" + location + "," : "") +
			(cityList != null ? " cityList=" + cityList + "," : "") +
			"}";
	}

}