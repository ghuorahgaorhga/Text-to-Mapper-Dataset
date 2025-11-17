package com.customercomplaints.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ProductsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int productId;

	private int parentProductId;

	private String productCategoryCode;

	private String dateProductFirstAvailable;

	private String dateProductDiscontinued;

	private String productName;

	private String productDescription;

	private Double productPrice;

	private ArrayList<ComplaintsEntity> complaintsList;

	public int getProductId() {
		return productId;
	}

	public void setProductId(int productId) {
		this.productId = productId;
	}

	public int getParentProductId() {
		return parentProductId;
	}

	public void setParentProductId(int parentProductId) {
		this.parentProductId = parentProductId;
	}

	public String getProductCategoryCode() {
		return productCategoryCode;
	}

	public void setProductCategoryCode(String productCategoryCode) {
		this.productCategoryCode = productCategoryCode;
	}

	public String getDateProductFirstAvailable() {
		return dateProductFirstAvailable;
	}

	public void setDateProductFirstAvailable(String dateProductFirstAvailable) {
		this.dateProductFirstAvailable = dateProductFirstAvailable;
	}

	public String getDateProductDiscontinued() {
		return dateProductDiscontinued;
	}

	public void setDateProductDiscontinued(String dateProductDiscontinued) {
		this.dateProductDiscontinued = dateProductDiscontinued;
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

	public Double getProductPrice() {
		return productPrice;
	}

	public void setProductPrice(Double productPrice) {
		this.productPrice = productPrice;
	}

	public ArrayList<ComplaintsEntity> getComplaintsList() {
		return complaintsList;
	}

	public void setComplaintsList(ArrayList<ComplaintsEntity> complaintsList) {
		this.complaintsList = complaintsList;
	}

	@Override
	public String toString() {
		return "ProductsEntity{" +
			(productId != 0 ? "productId=" + productId + "," : "") +
			(parentProductId != 0 ? "parentProductId=" + parentProductId + "," : "") +
			(productCategoryCode != null ? " productCategoryCode=" + productCategoryCode + "," : "") +
			(dateProductFirstAvailable != null ? " dateProductFirstAvailable=" + dateProductFirstAvailable + "," : "") +
			(dateProductDiscontinued != null ? " dateProductDiscontinued=" + dateProductDiscontinued + "," : "") +
			(productName != null ? " productName=" + productName + "," : "") +
			(productDescription != null ? " productDescription=" + productDescription + "," : "") +
			(productPrice != null ? " productPrice=" + productPrice + "," : "") +
			(complaintsList != null ? " complaintsList=" + complaintsList + "," : "") +
			"}";
	}

}