package com.sakila1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CategoryEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int categoryId;

	private String name;

	private String lastUpdate;

	private ArrayList<FilmCategoryEntity> filmCategoryList;

	public int getCategoryId() {
		return categoryId;
	}

	public void setCategoryId(int categoryId) {
		this.categoryId = categoryId;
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

	public ArrayList<FilmCategoryEntity> getFilmCategoryList() {
		return filmCategoryList;
	}

	public void setFilmCategoryList(ArrayList<FilmCategoryEntity> filmCategoryList) {
		this.filmCategoryList = filmCategoryList;
	}

	@Override
	public String toString() {
		return "CategoryEntity{" +
			(categoryId != 0 ? " categoryId=" + categoryId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(lastUpdate != null ? " lastUpdate=" + lastUpdate + "," : "") +
			(filmCategoryList != null ? " filmCategoryList=" + filmCategoryList + "," : "") +
			"}";
	}

}