package com.productsforhire.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ProductsForHireEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int productId;

	private String productTypeCode;

	private Double dailyHireCost;

	private String productName;

	private String productDescription;

	private ArrayList<ProductsBookedEntity> productsBookedList;

	private ViewProductAvailabilityEntity viewProductAvailabilityEntity;

	public int getProductId() {
		return productId;
	}

	public void setProductId(int productId) {
		this.productId = productId;
	}

	public String getProductTypeCode() {
		return productTypeCode;
	}

	public void setProductTypeCode(String productTypeCode) {
		this.productTypeCode = productTypeCode;
	}

	public Double getDailyHireCost() {
		return dailyHireCost;
	}

	public void setDailyHireCost(Double dailyHireCost) {
		this.dailyHireCost = dailyHireCost;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public String getProductDescription() {
		return productDescription;
	}

	public void setProductDescription(String productDescription) {
		this.productDescription = productDescription;
	}

	public ArrayList<ProductsBookedEntity> getProductsBookedList() {
		return productsBookedList;
	}

	public void setProductsBookedList(ArrayList<ProductsBookedEntity> productsBookedList) {
		this.productsBookedList = productsBookedList;
	}

	public ViewProductAvailabilityEntity getViewProductAvailabilityEntity() {
		return viewProductAvailabilityEntity;
	}

	public void setViewProductAvailabilityEntity(ViewProductAvailabilityEntity viewProductAvailabilityEntity) {
		this.viewProductAvailabilityEntity = viewProductAvailabilityEntity;
	}

	@Override
	public String toString() {
		return "ProductsForHireEntity{" +
			(productId != 0 ? "productId=" + productId + "," : "") +
			(productTypeCode != null ? " productTypeCode=" + productTypeCode + "," : "") +
			(dailyHireCost != null ? " dailyHireCost=" + dailyHireCost + "," : "") +
			(productName != null ? " productName=" + productName + "," : "") +
			(productDescription != null ? " productDescription=" + productDescription + "," : "") +
			(productsBookedList != null ? " productsBookedList=" + productsBookedList + "," : "") +
			(viewProductAvailabilityEntity != null ? " viewProductAvailabilityEntity=" + viewProductAvailabilityEntity + "," : "") +
			"}";
	}

}