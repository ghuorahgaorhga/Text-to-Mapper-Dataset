package com.countrylanguage.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CountriesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int id;

	private String name;

	private Double overallScore;

	private Double justiceScore;

	private Double healthScore;

	private Double educationScore;

	private Double economicsScore;

	private Double politicsScore;

	private ArrayList<LanguagesEntity> languagesList;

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

	public Double getOverallScore() {
		return overallScore;
	}

	public void setOverallScore(Double overallScore) {
		this.overallScore = overallScore;
	}

	public Double getJusticeScore() {
		return justiceScore;
	}

	public void setJusticeScore(Double justiceScore) {
		this.justiceScore = justiceScore;
	}

	public Double getHealthScore() {
		return healthScore;
	}

	public void setHealthScore(Double healthScore) {
		this.healthScore = healthScore;
	}

	public Double getEducationScore() {
		return educationScore;
	}

	public void setEducationScore(Double educationScore) {
		this.educationScore = educationScore;
	}

	public Double getEconomicsScore() {
		return economicsScore;
	}

	public void setEconomicsScore(Double economicsScore) {
		this.economicsScore = economicsScore;
	}

	public Double getPoliticsScore() {
		return politicsScore;
	}

	public void setPoliticsScore(Double politicsScore) {
		this.politicsScore = politicsScore;
	}

	public ArrayList<LanguagesEntity> getLanguagesList() {
		return languagesList;
	}

	public void setLanguagesList(ArrayList<LanguagesEntity> languagesList) {
		this.languagesList = languagesList;
	}

	@Override
	public String toString() {
		return "CountriesEntity{" +
			(id != 0 ? "id=" + id + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(overallScore != null ? " overallScore=" + overallScore + "," : "") +
			(justiceScore != null ? " justiceScore=" + justiceScore + "," : "") +
			(healthScore != null ? " healthScore=" + healthScore + "," : "") +
			(educationScore != null ? " educationScore=" + educationScore + "," : "") +
			(economicsScore != null ? " economicsScore=" + economicsScore + "," : "") +
			(politicsScore != null ? " politicsScore=" + politicsScore + "," : "") +
			(languagesList != null ? " languagesList=" + languagesList + "," : "") +
			"}";
	}

}