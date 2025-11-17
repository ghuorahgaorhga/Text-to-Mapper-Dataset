package com.imdb.entity;

import java.io.Serializable;

public class CompanyEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int id;

	private String name;

	private String countryCode;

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

	public String getCountryCode() {
		return countryCode;
	}

	public void setCountryCode(String countryCode) {
		this.countryCode = countryCode;
	}

	@Override
	public String toString() {
		return "CompanyEntity{" +
			(id != 0 ? "id=" + id + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(countryCode != null ? " countryCode=" + countryCode + "," : "") +
			"}";
	}

}