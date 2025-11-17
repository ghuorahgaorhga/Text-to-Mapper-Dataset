package com.productsgencharacteristics.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class RefProductCategoriesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String productCategoryCode;

	private String productCategoryDescription;

	private String unitOfMeasure;

	private ArrayList<ProductsEntity> productsList;

	public String getProductCategoryCode() {
		return productCategoryCode;
	}

	public void setProductCategoryCode(String productCategoryCode) {
		this.productCategoryCode = productCategoryCode;
	}

	public String getProductCategoryDescription() {
		return productCategoryDescription;
	}

	public void setProductCategoryDescription(String productCategoryDescription) {
		this.productCategoryDescription = productCategoryDescription;
	}

	public String getUnitOfMeasure() {
		return unitOfMeasure;
	}

	public void setUnitOfMeasure(String unitOfMeasure) {
		this.unitOfMeasure = unitOfMeasure;
	}

	public ArrayList<ProductsEntity> getProductsList() {
		return productsList;
	}

	public void setProductsList(ArrayList<ProductsEntity> productsList) {
		this.productsList = productsList;
	}

	@Override
	public String toString() {
		return "RefProductCategoriesEntity{" +
			(productCategoryCode != null ? " productCategoryCode=" + productCategoryCode + "," : "") +
			(productCategoryDescription != null ? " productCategoryDescription=" + productCategoryDescription + "," : "") +
			(unitOfMeasure != null ? " unitOfMeasure=" + unitOfMeasure + "," : "") +
			(productsList != null ? " productsList=" + productsList + "," : "") +
			"}";
	}

}