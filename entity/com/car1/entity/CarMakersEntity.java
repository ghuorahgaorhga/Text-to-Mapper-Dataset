package com.car1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CarMakersEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int id;

	private String maker;

	private String fullName;

	private String country;

	private CountriesEntity countriesEntity;

	private ArrayList<ModelListEntity> modelListList;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getMaker() {
		return maker;
	}

	public void setMaker(String maker) {
		this.maker = maker;
	}

	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public CountriesEntity getCountriesEntity() {
		return countriesEntity;
	}

	public void setCountriesEntity(CountriesEntity countriesEntity) {
		this.countriesEntity = countriesEntity;
	}

	public ArrayList<ModelListEntity> getModelListList() {
		return modelListList;
	}

	public void setModelListList(ArrayList<ModelListEntity> modelListList) {
		this.modelListList = modelListList;
	}

	@Override
	public String toString() {
		return "CarMakersEntity{" +
			(id != 0 ? "id=" + id + "," : "") +
			(maker != null ? " maker=" + maker + "," : "") +
			(fullName != null ? " fullName=" + fullName + "," : "") +
			(country != null ? " country=" + country + "," : "") +
			(countriesEntity != null ? " countriesEntity=" + countriesEntity + "," : "") +
			(modelListList != null ? " modelListList=" + modelListList + "," : "") +
			"}";
	}

}