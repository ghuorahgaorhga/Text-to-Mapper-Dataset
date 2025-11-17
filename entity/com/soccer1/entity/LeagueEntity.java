package com.soccer1.entity;

import java.io.Serializable;

public class LeagueEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int id;

	private int countryId;

	private String name;

	private CountryEntity countryEntity;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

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

	public CountryEntity getCountryEntity() {
		return countryEntity;
	}

	public void setCountryEntity(CountryEntity countryEntity) {
		this.countryEntity = countryEntity;
	}

	@Override
	public String toString() {
		return "LeagueEntity{" +
			(id != 0 ? "id=" + id + "," : "") +
			(countryId != 0 ? "countryId=" + countryId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(countryEntity != null ? " countryEntity=" + countryEntity + "," : "") +
			"}";
	}

}