package com.sakila1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class LanguageEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int languageId;

	private String name;

	private String lastUpdate;

	private ArrayList<FilmEntity> filmList;

	public int getLanguageId() {
		return languageId;
	}

	public void setLanguageId(int languageId) {
		this.languageId = languageId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getLastUpdate() {
		return lastUpdate;
	}

	public void setLastUpdate(String lastUpdate) {
		this.lastUpdate = lastUpdate;
	}

	public ArrayList<FilmEntity> getFilmList() {
		return filmList;
	}

	public void setFilmList(ArrayList<FilmEntity> filmList) {
		this.filmList = filmList;
	}

	@Override
	public String toString() {
		return "LanguageEntity{" +
			(languageId != 0 ? " languageId=" + languageId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(lastUpdate != null ? " lastUpdate=" + lastUpdate + "," : "") +
			(filmList != null ? " filmList=" + filmList + "," : "") +
			"}";
	}

}