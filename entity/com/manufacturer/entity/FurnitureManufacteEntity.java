package com.manufacturer.entity;

import java.io.Serializable;

public class FurnitureManufacteEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int manufacturerId;

	private int furnitureId;

	private Double priceInDollar;

	private FurnitureEntity furnitureEntity;

	private ManufacturerEntity manufacturerEntity;

	public int getManufacturerId() {
		return manufacturerId;
	}

	public void setManufacturerId(int manufacturerId) {
		this.manufacturerId = manufacturerId;
	}

	public int getFurnitureId() {
		return furnitureId;
	}

	public void setFurnitureId(int furnitureId) {
		this.furnitureId = furnitureId;
	}

	public Double getPriceInDollar() {
		return priceInDollar;
	}

	public void setPriceInDollar(Double priceInDollar) {
		this.priceInDollar = priceInDollar;
	}

	public FurnitureEntity getFurnitureEntity() {
		return furnitureEntity;
	}

	public void setFurnitureEntity(FurnitureEntity furnitureEntity) {
		this.furnitureEntity = furnitureEntity;
	}

	public ManufacturerEntity getManufacturerEntity() {
		return manufacturerEntity;
	}

	public void setManufacturerEntity(ManufacturerEntity manufacturerEntity) {
		this.manufacturerEntity = manufacturerEntity;
	}

	@Override
	public String toString() {
		return "FurnitureManufacteEntity{" +
			(manufacturerId != 0 ? "manufacturerId=" + manufacturerId + "," : "") +
			(furnitureId != 0 ? "furnitureId=" + furnitureId + "," : "") +
			(priceInDollar != null ? " priceInDollar=" + priceInDollar + "," : "") +
			(furnitureEntity != null ? " furnitureEntity=" + furnitureEntity + "," : "") +
			(manufacturerEntity != null ? " manufacturerEntity=" + manufacturerEntity + "," : "") +
			"}";
	}

}