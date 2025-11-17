package com.storeproduct.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class DistrictEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int districtId;

	private String districtName;

	private String headquarteredCity;

	private Double cityPopulation;

	private Double cityArea;

	private ArrayList<StoreEntity> storeList;

	public int getDistrictId() {
		return districtId;
	}

	public void setDistrictId(int districtId) {
		this.districtId = districtId;
	}

	public String getDistrictName() {
		return districtName;
	}

	public void setDistrictName(String districtName) {
		this.districtName = districtName;
	}

	public String getHeadquarteredCity() {
		return headquarteredCity;
	}

	public void setHeadquarteredCity(String headquarteredCity) {
		this.headquarteredCity = headquarteredCity;
	}

	public Double getCityPopulation() {
		return cityPopulation;
	}

	public void setCityPopulation(Double cityPopulation) {
		this.cityPopulation = cityPopulation;
	}

	public Double getCityArea() {
		return cityArea;
	}

	public void setCityArea(Double cityArea) {
		this.cityArea = cityArea;
	}

	public ArrayList<StoreEntity> getStoreList() {
		return storeList;
	}

	public void setStoreList(ArrayList<StoreEntity> storeList) {
		this.storeList = storeList;
	}

	@Override
	public String toString() {
		return "DistrictEntity{" +
			(districtId != 0 ? "districtId=" + districtId + "," : "") +
			(districtName != null ? " districtName=" + districtName + "," : "") +
			(headquarteredCity != null ? " headquarteredCity=" + headquarteredCity + "," : "") +
			(cityPopulation != null ? " cityPopulation=" + cityPopulation + "," : "") +
			(cityArea != null ? " cityArea=" + cityArea + "," : "") +
			(storeList != null ? " storeList=" + storeList + "," : "") +
			"}";
	}

}