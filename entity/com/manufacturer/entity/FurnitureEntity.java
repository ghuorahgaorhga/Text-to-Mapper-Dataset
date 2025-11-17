package com.manufacturer.entity;

import java.io.Serializable;

public class FurnitureEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int furnitureId;

	private String name;

	private int numOfComponent;

	private Double marketRate;

	private FurnitureManufacteEntity furnitureManufacteEntity;

	public int getFurnitureId() {
		return furnitureId;
	}

	public void setFurnitureId(int furnitureId) {
		this.furnitureId = furnitureId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getNumOfComponent() {
		return numOfComponent;
	}

	public void setNumOfComponent(int numOfComponent) {
		this.numOfComponent = numOfComponent;
	}

	public Double getMarketRate() {
		return marketRate;
	}

	public void setMarketRate(Double marketRate) {
		this.marketRate = marketRate;
	}

	public FurnitureManufacteEntity getFurnitureManufacteEntity() {
		return furnitureManufacteEntity;
	}

	public void setFurnitureManufacteEntity(FurnitureManufacteEntity furnitureManufacteEntity) {
		this.furnitureManufacteEntity = furnitureManufacteEntity;
	}

	@Override
	public String toString() {
		return "FurnitureEntity{" +
			(furnitureId != 0 ? "furnitureId=" + furnitureId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(numOfComponent != 0 ? "numOfComponent=" + numOfComponent + "," : "") +
			(marketRate != null ? " marketRate=" + marketRate + "," : "") +
			(furnitureManufacteEntity != null ? " furnitureManufacteEntity=" + furnitureManufacteEntity + "," : "") +
			"}";
	}

}