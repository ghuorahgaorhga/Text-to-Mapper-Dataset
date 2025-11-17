package com.singcontest.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class SongsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int id;

	private String language;

	private String originalArtist;

	private String name;

	private String englishTranslation;

	private ArrayList<PerformanceScoreEntity> performanceScoreList;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getLanguage() {
		return language;
	}

	public void setLanguage(String language) {
		this.language = language;
	}

	public String getOriginalArtist() {
		return originalArtist;
	}

	public void setOriginalArtist(String originalArtist) {
		this.originalArtist = originalArtist;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEnglishTranslation() {
		return englishTranslation;
	}

	public void setEnglishTranslation(String englishTranslation) {
		this.englishTranslation = englishTranslation;
	}

	public ArrayList<PerformanceScoreEntity> getPerformanceScoreList() {
		return performanceScoreList;
	}

	public void setPerformanceScoreList(ArrayList<PerformanceScoreEntity> performanceScoreList) {
		this.performanceScoreList = performanceScoreList;
	}

	@Override
	public String toString() {
		return "SongsEntity{" +
			(id != 0 ? "id=" + id + "," : "") +
			(language != null ? " language=" + language + "," : "") +
			(originalArtist != null ? " originalArtist=" + originalArtist + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(englishTranslation != null ? " englishTranslation=" + englishTranslation + "," : "") +
			(performanceScoreList != null ? " performanceScoreList=" + performanceScoreList + "," : "") +
			"}";
	}

}