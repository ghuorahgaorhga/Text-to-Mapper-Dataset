package com.countrylanguage.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class LanguagesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int id;

	private String name;

	private ArrayList<CountriesEntity> countriesList;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public ArrayList<CountriesEntity> getCountriesList() {
		return countriesList;
	}

	public void setCountriesList(ArrayList<CountriesEntity> countriesList) {
		this.countriesList = countriesList;
	}

	@Override
	public String toString() {
		return "LanguagesEntity{" +
			(id != 0 ? "id=" + id + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(countriesList != null ? " countriesList=" + countriesList + "," : "") +
			"}";
	}

}