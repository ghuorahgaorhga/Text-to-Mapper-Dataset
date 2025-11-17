package com.solvencyii.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ProductsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int productId;

	private String productTypeCode;

	private String productName;

	private Double productPrice;

	private ArrayList<ProductsInEventsEntity> productsInEventsList;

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

	public ArrayList<ProductsInEventsEntity> getProductsInEventsList() {
		return productsInEventsList;
	}

	public void setProductsInEventsList(ArrayList<ProductsInEventsEntity> productsInEventsList) {
		this.productsInEventsList = productsInEventsList;
	}

	@Override
	public String toString() {
		return "ProductsEntity{" +
			(productId != 0 ? "productId=" + productId + "," : "") +
			(productTypeCode != null ? " productTypeCode=" + productTypeCode + "," : "") +
			(productName != null ? " productName=" + productName + "," : "") +
			(productPrice != null ? " productPrice=" + productPrice + "," : "") +
			(productsInEventsList != null ? " productsInEventsList=" + productsInEventsList + "," : "") +
			"}";
	}

}