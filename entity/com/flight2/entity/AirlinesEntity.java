package com.flight2.entity;

import java.io.Serializable;

public class AirlinesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int uid;

	private String airline;

	private String abbreviation;

	private String country;

	public int getUid() {
		return uid;
	}

	public void setUid(int uid) {
		this.uid = uid;
	}

	public String getAirline() {
		return airline;
	}

	public void setAirline(String airline) {
		this.airline = airline;
	}

	public String getAbbreviation() {
		return abbreviation;
	}

	public void setAbbreviation(String abbreviation) {
		this.abbreviation = abbreviation;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	@Override
	public String toString() {
		return "AirlinesEntity{" +
			(uid != 0 ? "uid=" + uid + "," : "") +
			(airline != null ? " airline=" + airline + "," : "") +
			(abbreviation != null ? " abbreviation=" + abbreviation + "," : "") +
			(country != null ? " country=" + country + "," : "") +
			"}";
	}

}