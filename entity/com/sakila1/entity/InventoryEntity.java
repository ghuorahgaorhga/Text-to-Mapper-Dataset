package com.sakila1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class InventoryEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int inventoryId;

	private int filmId;

	private int storeId;

	private String lastUpdate;

	private FilmEntity filmEntity;

	private StoreEntity storeEntity;

	private ArrayList<RentalEntity> rentalList;

	public int getInventoryId() {
		return inventoryId;
	}

	public void setInventoryId(int inventoryId) {
		this.inventoryId = inventoryId;
	}

	public int getFilmId() {
		return filmId;
	}

	public void setFilmId(int filmId) {
		this.filmId = filmId;
	}

	public int getStoreId() {
		return storeId;
	}

	public void setStoreId(int storeId) {
		this.storeId = storeId;
	}

	public String getLastUpdate() {
		return lastUpdate;
	}

	public void setLastUpdate(String lastUpdate) {
		this.lastUpdate = lastUpdate;
	}

	public FilmEntity getFilmEntity() {
		return filmEntity;
	}

	public void setFilmEntity(FilmEntity filmEntity) {
		this.filmEntity = filmEntity;
	}

	public StoreEntity getStoreEntity() {
		return storeEntity;
	}

	public void setStoreEntity(StoreEntity storeEntity) {
		this.storeEntity = storeEntity;
	}

	public ArrayList<RentalEntity> getRentalList() {
		return rentalList;
	}

	public void setRentalList(ArrayList<RentalEntity> rentalList) {
		this.rentalList = rentalList;
	}

	@Override
	public String toString() {
		return "InventoryEntity{" +
			(inventoryId != 0 ? " inventoryId=" + inventoryId + "," : "") +
			(filmId != 0 ? "filmId=" + filmId + "," : "") +
			(storeId != 0 ? " storeId=" + storeId + "," : "") +
			(lastUpdate != null ? " lastUpdate=" + lastUpdate + "," : "") +
			(filmEntity != null ? " filmEntity=" + filmEntity + "," : "") +
			(storeEntity != null ? " storeEntity=" + storeEntity + "," : "") +
			(rentalList != null ? " rentalList=" + rentalList + "," : "") +
			"}";
	}

}