package com.storeproduct.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class StoreEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int storeId;

	private String storeName;

	private String type;

	private Double areaSize;

	private Double numberOfProductCategory;

	private int ranking;

	private ArrayList<ProductEntity> productList;

	private ArrayList<DistrictEntity> districtList;

	public int getStoreId() {
		return storeId;
	}

	public void setStoreId(int storeId) {
		this.storeId = storeId;
	}

	public String getStoreName() {
		return storeName;
	}

	public void setStoreName(String storeName) {
		this.storeName = storeName;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public Double getAreaSize() {
		return areaSize;
	}

	public void setAreaSize(Double areaSize) {
		this.areaSize = areaSize;
	}

	public Double getNumberOfProductCategory() {
		return numberOfProductCategory;
	}

	public void setNumberOfProductCategory(Double numberOfProductCategory) {
		this.numberOfProductCategory = numberOfProductCategory;
	}

	public int getRanking() {
		return ranking;
	}

	public void setRanking(int ranking) {
		this.ranking = ranking;
	}

	public ArrayList<ProductEntity> getProductList() {
		return productList;
	}

	public void setProductList(ArrayList<ProductEntity> productList) {
		this.productList = productList;
	}

	public ArrayList<DistrictEntity> getDistrictList() {
		return districtList;
	}

	public void setDistrictList(ArrayList<DistrictEntity> districtList) {
		this.districtList = districtList;
	}

	@Override
	public String toString() {
		return "StoreEntity{" +
			(storeId != 0 ? "storeId=" + storeId + "," : "") +
			(storeName != null ? " storeName=" + storeName + "," : "") +
			(type != null ? " type=" + type + "," : "") +
			(areaSize != null ? " areaSize=" + areaSize + "," : "") +
			(numberOfProductCategory != null ? " numberOfProductCategory=" + numberOfProductCategory + "," : "") +
			(ranking != 0 ? "ranking=" + ranking + "," : "") +
			(productList != null ? " productList=" + productList + "," : "") +
			(districtList != null ? " districtList=" + districtList + "," : "") +
			"}";
	}

}