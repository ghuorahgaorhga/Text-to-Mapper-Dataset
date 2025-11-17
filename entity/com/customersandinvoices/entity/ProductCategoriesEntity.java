package com.customersandinvoices.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ProductCategoriesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String productionTypeCode;

	private String productTypeDescription;

	private Double vatRating;

	private ArrayList<ProductsEntity> productsList;

	public String getProductionTypeCode() {
		return productionTypeCode;
	}

	public void setProductionTypeCode(String productionTypeCode) {
		this.productionTypeCode = productionTypeCode;
	}

	public String getProductTypeDescription() {
		return productTypeDescription;
	}

	public void setProductTypeDescription(String productTypeDescription) {
		this.productTypeDescription = productTypeDescription;
	}

	public Double getVatRating() {
		return vatRating;
	}

	public void setVatRating(Double vatRating) {
		this.vatRating = vatRating;
	}

	public ArrayList<ProductsEntity> getProductsList() {
		return productsList;
	}

	public void setProductsList(ArrayList<ProductsEntity> productsList) {
		this.productsList = productsList;
	}

	@Override
	public String toString() {
		return "ProductCategoriesEntity{" +
			(productionTypeCode != null ? " productionTypeCode=" + productionTypeCode + "," : "") +
			(productTypeDescription != null ? " productTypeDescription=" + productTypeDescription + "," : "") +
			(vatRating != null ? " vatRating=" + vatRating + "," : "") +
			(productsList != null ? " productsList=" + productsList + "," : "") +
			"}";
	}

}