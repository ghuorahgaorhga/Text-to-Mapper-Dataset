package com.sakila1.entity;

import java.io.Serializable;

public class FilmTextEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int filmId;

	private String title;

	private String description;

	public int getFilmId() {
		return filmId;
	}

	public void setFilmId(int filmId) {
		this.filmId = filmId;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@Override
	public String toString() {
		return "FilmTextEntity{" +
			(filmId != 0 ? " filmId=" + filmId + "," : "") +
			(title != null ? " title=" + title + "," : "") +
			(description != null ? " description=" + description + "," : "") +
			"}";
	}

}