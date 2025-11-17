package com.manufacturer.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ManufacturerEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int manufacturerId;

	private Double openYear;

	private String name;

	private int numOfFactories;

	private int numOfShops;

	private ArrayList<FurnitureManufacteEntity> furnitureManufacteList;

	public int getManufacturerId() {
		return manufacturerId;
	}

	public void setManufacturerId(int manufacturerId) {
		this.manufacturerId = manufacturerId;
	}

	public Double getOpenYear() {
		return openYear;
	}

	public void setOpenYear(Double openYear) {
		this.openYear = openYear;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getNumOfFactories() {
		return numOfFactories;
	}

	public void setNumOfFactories(int numOfFactories) {
		this.numOfFactories = numOfFactories;
	}

	public int getNumOfShops() {
		return numOfShops;
	}

	public void setNumOfShops(int numOfShops) {
		this.numOfShops = numOfShops;
	}

	public ArrayList<FurnitureManufacteEntity> getFurnitureManufacteList() {
		return furnitureManufacteList;
	}

	public void setFurnitureManufacteList(ArrayList<FurnitureManufacteEntity> furnitureManufacteList) {
		this.furnitureManufacteList = furnitureManufacteList;
	}

	@Override
	public String toString() {
		return "ManufacturerEntity{" +
			(manufacturerId != 0 ? "manufacturerId=" + manufacturerId + "," : "") +
			(openYear != null ? " openYear=" + openYear + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(numOfFactories != 0 ? "numOfFactories=" + numOfFactories + "," : "") +
			(numOfShops != 0 ? "numOfShops=" + numOfShops + "," : "") +
			(furnitureManufacteList != null ? " furnitureManufacteList=" + furnitureManufacteList + "," : "") +
			"}";
	}

}