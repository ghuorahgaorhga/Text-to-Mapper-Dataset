package com.customerdeliveries.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ProductsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int productId;

	private String productName;

	private Double productPrice;

	private String productDescription;

	private ArrayList<RegularOrdersEntity> regularOrdersList;

	private ArrayList<ActualOrdersEntity> actualOrdersList;

	public int getProductId() {
		return productId;
	}

	public void setProductId(int productId) {
		this.productId = productId;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public Double getProductPrice() {
		return productPrice;
	}

	public void setProductPrice(Double productPrice) {
		this.productPrice = productPrice;
	}

	public String getProductDescription() {
		return productDescription;
	}

	public void setProductDescription(String productDescription) {
		this.productDescription = productDescription;
	}

	public ArrayList<RegularOrdersEntity> getRegularOrdersList() {
		return regularOrdersList;
	}

	public void setRegularOrdersList(ArrayList<RegularOrdersEntity> regularOrdersList) {
		this.regularOrdersList = regularOrdersList;
	}

	public ArrayList<ActualOrdersEntity> getActualOrdersList() {
		return actualOrdersList;
	}

	public void setActualOrdersList(ArrayList<ActualOrdersEntity> actualOrdersList) {
		this.actualOrdersList = actualOrdersList;
	}

	@Override
	public String toString() {
		return "ProductsEntity{" +
			(productId != 0 ? "productId=" + productId + "," : "") +
			(productName != null ? " productName=" + productName + "," : "") +
			(productPrice != null ? " productPrice=" + productPrice + "," : "") +
			(productDescription != null ? " productDescription=" + productDescription + "," : "") +
			(regularOrdersList != null ? " regularOrdersList=" + regularOrdersList + "," : "") +
			(actualOrdersList != null ? " actualOrdersList=" + actualOrdersList + "," : "") +
			"}";
	}

}