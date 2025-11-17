package com.matchseason.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CountryEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int countryId;

	private String countryName;

	private String capital;

	private String officialNativeLanguage;

	private ArrayList<MatchSeasonEntity> matchSeasonList;

	public int getCountryId() {
		return countryId;
	}

	public void setCountryId(int countryId) {
		this.countryId = countryId;
	}

	public String getCountryName() {
		return countryName;
	}

	public void setCountryName(String countryName) {
		this.countryName = countryName;
	}

	public String getCapital() {
		return capital;
	}

	public void setCapital(String capital) {
		this.capital = capital;
	}

	public String getOfficialNativeLanguage() {
		return officialNativeLanguage;
	}

	public void setOfficialNativeLanguage(String officialNativeLanguage) {
		this.officialNativeLanguage = officialNativeLanguage;
	}

	public ArrayList<MatchSeasonEntity> getMatchSeasonList() {
		return matchSeasonList;
	}

	public void setMatchSeasonList(ArrayList<MatchSeasonEntity> matchSeasonList) {
		this.matchSeasonList = matchSeasonList;
	}

	@Override
	public String toString() {
		return "CountryEntity{" +
			(countryId != 0 ? "countryId=" + countryId + "," : "") +
			(countryName != null ? " countryName=" + countryName + "," : "") +
			(capital != null ? " capital=" + capital + "," : "") +
			(officialNativeLanguage != null ? " officialNativeLanguage=" + officialNativeLanguage + "," : "") +
			(matchSeasonList != null ? " matchSeasonList=" + matchSeasonList + "," : "") +
			"}";
	}

}