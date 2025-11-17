package com.employeehireevaluation.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ShopEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int shopId;

	private String name;

	private String location;

	private String district;

	private int numberProducts;

	private String managerName;

	private ArrayList<HiringEntity> hiringList;

	public int getShopId() {
		return shopId;
	}

	public void setShopId(int shopId) {
		this.shopId = shopId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getDistrict() {
		return district;
	}

	public void setDistrict(String district) {
		this.district = district;
	}

	public int getNumberProducts() {
		return numberProducts;
	}

	public void setNumberProducts(int numberProducts) {
		this.numberProducts = numberProducts;
	}

	public String getManagerName() {
		return managerName;
	}

	public void setManagerName(String managerName) {
		this.managerName = managerName;
	}

	public ArrayList<HiringEntity> getHiringList() {
		return hiringList;
	}

	public void setHiringList(ArrayList<HiringEntity> hiringList) {
		this.hiringList = hiringList;
	}

	@Override
	public String toString() {
		return "ShopEntity{" +
			(shopId != 0 ? "shopId=" + shopId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(location != null ? " location=" + location + "," : "") +
			(district != null ? " district=" + district + "," : "") +
			(numberProducts != 0 ? "numberProducts=" + numberProducts + "," : "") +
			(managerName != null ? " managerName=" + managerName + "," : "") +
			(hiringList != null ? " hiringList=" + hiringList + "," : "") +
			"}";
	}

}