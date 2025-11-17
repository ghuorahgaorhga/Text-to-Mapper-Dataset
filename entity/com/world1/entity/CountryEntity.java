package com.world1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CountryEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String code;

	private String name;

	private String continent;

	private String region;

	private float surfaceArea;

	private int indepYear;

	private int population;

	private float lifeExpectancy;

	private float gNP;

	private float gNPOld;

	private String localName;

	private String governmentForm;

	private String headOfState;

	private int capital;

	private String code2;

	private ArrayList<CityEntity> cityList;

	private ArrayList<CountrylanguageEntity> countrylanguageList;

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getContinent() {
		return continent;
	}

	public void setContinent(String continent) {
		this.continent = continent;
	}

	public String getRegion() {
		return region;
	}

	public void setRegion(String region) {
		this.region = region;
	}

	public float getSurfaceArea() {
		return surfaceArea;
	}

	public void setSurfaceArea(float surfaceArea) {
		this.surfaceArea = surfaceArea;
	}

	public int getIndepYear() {
		return indepYear;
	}

	public void setIndepYear(int indepYear) {
		this.indepYear = indepYear;
	}

	public int getPopulation() {
		return population;
	}

	public void setPopulation(int population) {
		this.population = population;
	}

	public float getLifeExpectancy() {
		return lifeExpectancy;
	}

	public void setLifeExpectancy(float lifeExpectancy) {
		this.lifeExpectancy = lifeExpectancy;
	}

	public float getGNP() {
		return gNP;
	}

	public void setGNP(float gNP) {
		this.gNP = gNP;
	}

	public float getGNPOld() {
		return gNPOld;
	}

	public void setGNPOld(float gNPOld) {
		this.gNPOld = gNPOld;
	}

	public String getLocalName() {
		return localName;
	}

	public void setLocalName(String localName) {
		this.localName = localName;
	}

	public String getGovernmentForm() {
		return governmentForm;
	}

	public void setGovernmentForm(String governmentForm) {
		this.governmentForm = governmentForm;
	}

	public String getHeadOfState() {
		return headOfState;
	}

	public void setHeadOfState(String headOfState) {
		this.headOfState = headOfState;
	}

	public int getCapital() {
		return capital;
	}

	public void setCapital(int capital) {
		this.capital = capital;
	}

	public String getCode2() {
		return code2;
	}

	public void setCode2(String code2) {
		this.code2 = code2;
	}

	public ArrayList<CityEntity> getCityList() {
		return cityList;
	}

	public void setCityList(ArrayList<CityEntity> cityList) {
		this.cityList = cityList;
	}

	public ArrayList<CountrylanguageEntity> getCountrylanguageList() {
		return countrylanguageList;
	}

	public void setCountrylanguageList(ArrayList<CountrylanguageEntity> countrylanguageList) {
		this.countrylanguageList = countrylanguageList;
	}

	@Override
	public String toString() {
		return "CountryEntity{" +
			(code != null ? " code=" + code + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(continent != null ? " continent=" + continent + "," : "") +
			(region != null ? " region=" + region + "," : "") +
			(surfaceArea != 0.0 ? "surfaceArea=" + surfaceArea + "," : "") +
			(indepYear != 0 ? "indepYear=" + indepYear + "," : "") +
			(population != 0 ? "population=" + population + "," : "") +
			(lifeExpectancy != 0.0 ? "lifeExpectancy=" + lifeExpectancy + "," : "") +
			(gNP != 0.0 ? "gNP=" + gNP + "," : "") +
			(gNPOld != 0.0 ? "gNPOld=" + gNPOld + "," : "") +
			(localName != null ? " localName=" + localName + "," : "") +
			(governmentForm != null ? " governmentForm=" + governmentForm + "," : "") +
			(headOfState != null ? " headOfState=" + headOfState + "," : "") +
			(capital != 0 ? "capital=" + capital + "," : "") +
			(code2 != null ? " code2=" + code2 + "," : "") +
			(cityList != null ? " cityList=" + cityList + "," : "") +
			(countrylanguageList != null ? " countrylanguageList=" + countrylanguageList + "," : "") +
			"}";
	}

}