package com.rollercoaster.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CountryEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int countryId;

	private String name;

	private int population;

	private int area;

	private String languages;

	private ArrayList<RollerCoasterEntity> rollerCoasterList;

	public int getCountryId() {
		return countryId;
	}

	public void setCountryId(int countryId) {
		this.countryId = countryId;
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

	public int getArea() {
		return area;
	}

	public void setArea(int area) {
		this.area = area;
	}

	public String getLanguages() {
		return languages;
	}

	public void setLanguages(String languages) {
		this.languages = languages;
	}

	public ArrayList<RollerCoasterEntity> getRollerCoasterList() {
		return rollerCoasterList;
	}

	public void setRollerCoasterList(ArrayList<RollerCoasterEntity> rollerCoasterList) {
		this.rollerCoasterList = rollerCoasterList;
	}

	@Override
	public String toString() {
		return "CountryEntity{" +
			(countryId != 0 ? "countryId=" + countryId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(population != 0 ? "population=" + population + "," : "") +
			(area != 0 ? "area=" + area + "," : "") +
			(languages != null ? " languages=" + languages + "," : "") +
			(rollerCoasterList != null ? " rollerCoasterList=" + rollerCoasterList + "," : "") +
			"}";
	}

}