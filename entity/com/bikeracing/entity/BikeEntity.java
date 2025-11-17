package com.bikeracing.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class BikeEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int id;

	private String productName;

	private int weight;

	private Double price;

	private String material;

	private ArrayList<CyclistsOwnBikesEntity> cyclistsOwnBikesList;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public int getWeight() {
		return weight;
	}

	public void setWeight(int weight) {
		this.weight = weight;
	}

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}

	public String getMaterial() {
		return material;
	}

	public void setMaterial(String material) {
		this.material = material;
	}

	public ArrayList<CyclistsOwnBikesEntity> getCyclistsOwnBikesList() {
		return cyclistsOwnBikesList;
	}

	public void setCyclistsOwnBikesList(ArrayList<CyclistsOwnBikesEntity> cyclistsOwnBikesList) {
		this.cyclistsOwnBikesList = cyclistsOwnBikesList;
	}

	@Override
	public String toString() {
		return "BikeEntity{" +
			(id != 0 ? "id=" + id + "," : "") +
			(productName != null ? " productName=" + productName + "," : "") +
			(weight != 0 ? "weight=" + weight + "," : "") +
			(price != null ? " price=" + price + "," : "") +
			(material != null ? " material=" + material + "," : "") +
			(cyclistsOwnBikesList != null ? " cyclistsOwnBikesList=" + cyclistsOwnBikesList + "," : "") +
			"}";
	}

}