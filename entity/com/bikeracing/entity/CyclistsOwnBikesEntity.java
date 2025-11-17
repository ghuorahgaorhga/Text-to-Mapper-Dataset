package com.bikeracing.entity;

import java.io.Serializable;

public class CyclistsOwnBikesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int cyclistId;

	private int bikeId;

	private int purchaseYear;

	private BikeEntity bikeEntity;

	private CyclistEntity cyclistEntity;

	public int getCyclistId() {
		return cyclistId;
	}

	public void setCyclistId(int cyclistId) {
		this.cyclistId = cyclistId;
	}

	public int getBikeId() {
		return bikeId;
	}

	public void setBikeId(int bikeId) {
		this.bikeId = bikeId;
	}

	public int getPurchaseYear() {
		return purchaseYear;
	}

	public void setPurchaseYear(int purchaseYear) {
		this.purchaseYear = purchaseYear;
	}

	public BikeEntity getBikeEntity() {
		return bikeEntity;
	}

	public void setBikeEntity(BikeEntity bikeEntity) {
		this.bikeEntity = bikeEntity;
	}

	public CyclistEntity getCyclistEntity() {
		return cyclistEntity;
	}

	public void setCyclistEntity(CyclistEntity cyclistEntity) {
		this.cyclistEntity = cyclistEntity;
	}

	@Override
	public String toString() {
		return "CyclistsOwnBikesEntity{" +
			(cyclistId != 0 ? "cyclistId=" + cyclistId + "," : "") +
			(bikeId != 0 ? "bikeId=" + bikeId + "," : "") +
			(purchaseYear != 0 ? "purchaseYear=" + purchaseYear + "," : "") +
			(bikeEntity != null ? " bikeEntity=" + bikeEntity + "," : "") +
			(cyclistEntity != null ? " cyclistEntity=" + cyclistEntity + "," : "") +
			"}";
	}

}