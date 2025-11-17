package com.sakila1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class FilmEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int filmId;

	private String title;

	private String description;

	private int releaseYear;

	private int languageId;

	private int originalLanguageId;

	private int rentalDuration;

	private Double rentalRate;

	private int length;

	private Double replacementCost;

	private String rating;

	private String specialFeatures;

	private String lastUpdate;

	private LanguageEntity languageEntity;

	private ArrayList<FilmActorEntity> filmActorList;

	private FilmCategoryEntity filmCategoryEntity;

	private ArrayList<InventoryEntity> inventoryList;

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

	public int getReleaseYear() {
		return releaseYear;
	}

	public void setReleaseYear(int releaseYear) {
		this.releaseYear = releaseYear;
	}

	public int getLanguageId() {
		return languageId;
	}

	public void setLanguageId(int languageId) {
		this.languageId = languageId;
	}

	public int getOriginalLanguageId() {
		return originalLanguageId;
	}

	public void setOriginalLanguageId(int originalLanguageId) {
		this.originalLanguageId = originalLanguageId;
	}

	public int getRentalDuration() {
		return rentalDuration;
	}

	public void setRentalDuration(int rentalDuration) {
		this.rentalDuration = rentalDuration;
	}

	public Double getRentalRate() {
		return rentalRate;
	}

	public void setRentalRate(Double rentalRate) {
		this.rentalRate = rentalRate;
	}

	public int getLength() {
		return length;
	}

	public void setLength(int length) {
		this.length = length;
	}

	public Double getReplacementCost() {
		return replacementCost;
	}

	public void setReplacementCost(Double replacementCost) {
		this.replacementCost = replacementCost;
	}

	public String getRating() {
		return rating;
	}

	public void setRating(String rating) {
		this.rating = rating;
	}

	public String getSpecialFeatures() {
		return specialFeatures;
	}

	public void setSpecialFeatures(String specialFeatures) {
		this.specialFeatures = specialFeatures;
	}

	public String getLastUpdate() {
		return lastUpdate;
	}

	public void setLastUpdate(String lastUpdate) {
		this.lastUpdate = lastUpdate;
	}

	public LanguageEntity getLanguageEntity() {
		return languageEntity;
	}

	public void setLanguageEntity(LanguageEntity languageEntity) {
		this.languageEntity = languageEntity;
	}

	public ArrayList<FilmActorEntity> getFilmActorList() {
		return filmActorList;
	}

	public void setFilmActorList(ArrayList<FilmActorEntity> filmActorList) {
		this.filmActorList = filmActorList;
	}

	public FilmCategoryEntity getFilmCategoryEntity() {
		return filmCategoryEntity;
	}

	public void setFilmCategoryEntity(FilmCategoryEntity filmCategoryEntity) {
		this.filmCategoryEntity = filmCategoryEntity;
	}

	public ArrayList<InventoryEntity> getInventoryList() {
		return inventoryList;
	}

	public void setInventoryList(ArrayList<InventoryEntity> inventoryList) {
		this.inventoryList = inventoryList;
	}

	@Override
	public String toString() {
		return "FilmEntity{" +
			(filmId != 0 ? "filmId=" + filmId + "," : "") +
			(title != null ? " title=" + title + "," : "") +
			(description != null ? " description=" + description + "," : "") +
			(releaseYear != 0 ? "releaseYear=" + releaseYear + "," : "") +
			(languageId != 0 ? " languageId=" + languageId + "," : "") +
			(originalLanguageId != 0 ? " originalLanguageId=" + originalLanguageId + "," : "") +
			(rentalDuration != 0 ? " rentalDuration=" + rentalDuration + "," : "") +
			(rentalRate != null ? " rentalRate=" + rentalRate + "," : "") +
			(length != 0 ? "length=" + length + "," : "") +
			(replacementCost != null ? " replacementCost=" + replacementCost + "," : "") +
			(rating != null ? " rating=" + rating + "," : "") +
			(specialFeatures != null ? " specialFeatures=" + specialFeatures + "," : "") +
			(lastUpdate != null ? " lastUpdate=" + lastUpdate + "," : "") +
			(languageEntity != null ? " languageEntity=" + languageEntity + "," : "") +
			(filmActorList != null ? " filmActorList=" + filmActorList + "," : "") +
			(filmCategoryEntity != null ? " filmCategoryEntity=" + filmCategoryEntity + "," : "") +
			(inventoryList != null ? " inventoryList=" + inventoryList + "," : "") +
			"}";
	}

}