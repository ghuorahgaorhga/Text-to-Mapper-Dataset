package com.car1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ContinentsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int contId;

	private String continent;

	private ArrayList<CountriesEntity> countriesList;

	public int getContId() {
		return contId;
	}

	public void setContId(int contId) {
		this.contId = contId;
	}

	public String getContinent() {
		return continent;
	}

	public void setContinent(String continent) {
		this.continent = continent;
	}

	public ArrayList<CountriesEntity> getCountriesList() {
		return countriesList;
	}

	public void setCountriesList(ArrayList<CountriesEntity> countriesList) {
		this.countriesList = countriesList;
	}

	@Override
	public String toString() {
		return "ContinentsEntity{" +
			(contId != 0 ? "contId=" + contId + "," : "") +
			(continent != null ? " continent=" + continent + "," : "") +
			(countriesList != null ? " countriesList=" + countriesList + "," : "") +
			"}";
	}

}