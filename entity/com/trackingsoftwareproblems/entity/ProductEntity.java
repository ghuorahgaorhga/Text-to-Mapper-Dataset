package com.trackingsoftwareproblems.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ProductEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int productId;

	private String productName;

	private String productDetails;

	private ArrayList<ProblemsEntity> problemsList;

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

	public String getProductDetails() {
		return productDetails;
	}

	public void setProductDetails(String productDetails) {
		this.productDetails = productDetails;
	}

	public ArrayList<ProblemsEntity> getProblemsList() {
		return problemsList;
	}

	public void setProblemsList(ArrayList<ProblemsEntity> problemsList) {
		this.problemsList = problemsList;
	}

	@Override
	public String toString() {
		return "ProductEntity{" +
			(productId != 0 ? "productId=" + productId + "," : "") +
			(productName != null ? " productName=" + productName + "," : "") +
			(productDetails != null ? " productDetails=" + productDetails + "," : "") +
			(problemsList != null ? " problemsList=" + problemsList + "," : "") +
			"}";
	}

}