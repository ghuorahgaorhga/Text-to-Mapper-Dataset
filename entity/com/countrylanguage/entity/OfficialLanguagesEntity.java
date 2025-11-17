package com.countrylanguage.entity;

import java.io.Serializable;

public class OfficialLanguagesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int languageId;

	private int countryId;

	public int getLanguageId() {
		return languageId;
	}

	public void setLanguageId(int languageId) {
		this.languageId = languageId;
	}

	public int getCountryId() {
		return countryId;
	}

	public void setCountryId(int countryId) {
		this.countryId = countryId;
	}

	@Override
	public String toString() {
		return "OfficialLanguagesEntity{" +
			(languageId != 0 ? "languageId=" + languageId + "," : "") +
			(countryId != 0 ? "countryId=" + countryId + "," : "") +
			"}";
	}

}