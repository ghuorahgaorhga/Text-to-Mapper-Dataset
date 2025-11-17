package com.world1.entity;

import java.io.Serializable;

public class CountrylanguageEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String countryCode;

	private String language;

	private String isOfficial;

	private float percentage;

	private CountryEntity countryEntity;

	public String getCountryCode() {
		return countryCode;
	}

	public void setCountryCode(String countryCode) {
		this.countryCode = countryCode;
	}

	public String getLanguage() {
		return language;
	}

	public void setLanguage(String language) {
		this.language = language;
	}

	public String getIsOfficial() {
		return isOfficial;
	}

	public void setIsOfficial(String isOfficial) {
		this.isOfficial = isOfficial;
	}

	public float getPercentage() {
		return percentage;
	}

	public void setPercentage(float percentage) {
		this.percentage = percentage;
	}

	public CountryEntity getCountryEntity() {
		return countryEntity;
	}

	public void setCountryEntity(CountryEntity countryEntity) {
		this.countryEntity = countryEntity;
	}

	@Override
	public String toString() {
		return "CountrylanguageEntity{" +
			(countryCode != null ? " countryCode=" + countryCode + "," : "") +
			(language != null ? " language=" + language + "," : "") +
			(isOfficial != null ? " isOfficial=" + isOfficial + "," : "") +
			(percentage != 0.0 ? "percentage=" + percentage + "," : "") +
			(countryEntity != null ? " countryEntity=" + countryEntity + "," : "") +
			"}";
	}

}