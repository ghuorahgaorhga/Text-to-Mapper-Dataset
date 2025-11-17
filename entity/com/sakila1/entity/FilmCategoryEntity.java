package com.sakila1.entity;

import java.io.Serializable;

public class FilmCategoryEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int filmId;

	private int categoryId;

	private String lastUpdate;

	private CategoryEntity categoryEntity;

	private FilmEntity filmEntity;

	public int getFilmId() {
		return filmId;
	}

	public void setFilmId(int filmId) {
		this.filmId = filmId;
	}

	public int getCategoryId() {
		return categoryId;
	}

	public void setCategoryId(int categoryId) {
		this.categoryId = categoryId;
	}

	public String getLastUpdate() {
		return lastUpdate;
	}

	public void setLastUpdate(String lastUpdate) {
		this.lastUpdate = lastUpdate;
	}

	public CategoryEntity getCategoryEntity() {
		return categoryEntity;
	}

	public void setCategoryEntity(CategoryEntity categoryEntity) {
		this.categoryEntity = categoryEntity;
	}

	public FilmEntity getFilmEntity() {
		return filmEntity;
	}

	public void setFilmEntity(FilmEntity filmEntity) {
		this.filmEntity = filmEntity;
	}

	@Override
	public String toString() {
		return "FilmCategoryEntity{" +
			(filmId != 0 ? "filmId=" + filmId + "," : "") +
			(categoryId != 0 ? " categoryId=" + categoryId + "," : "") +
			(lastUpdate != null ? " lastUpdate=" + lastUpdate + "," : "") +
			(categoryEntity != null ? " categoryEntity=" + categoryEntity + "," : "") +
			(filmEntity != null ? " filmEntity=" + filmEntity + "," : "") +
			"}";
	}

}