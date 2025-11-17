package com.credramaworkshopgroups.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ProductsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String productId;

	private String productName;

	private Double productPrice;

	private String productDescription;

	private String otherProductServiceDetails;

	private ArrayList<OrderItemsEntity> orderItemsList;

	public String getProductId() {
		return productId;
	}

	public void setProductId(String productId) {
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

	public String getOtherProductServiceDetails() {
		return otherProductServiceDetails;
	}

	public void setOtherProductServiceDetails(String otherProductServiceDetails) {
		this.otherProductServiceDetails = otherProductServiceDetails;
	}

	public ArrayList<OrderItemsEntity> getOrderItemsList() {
		return orderItemsList;
	}

	public void setOrderItemsList(ArrayList<OrderItemsEntity> orderItemsList) {
		this.orderItemsList = orderItemsList;
	}

	@Override
	public String toString() {
		return "ProductsEntity{" +
			(productId != null ? " productId=" + productId + "," : "") +
			(productName != null ? " productName=" + productName + "," : "") +
			(productPrice != null ? " productPrice=" + productPrice + "," : "") +
			(productDescription != null ? " productDescription=" + productDescription + "," : "") +
			(otherProductServiceDetails != null ? " otherProductServiceDetails=" + otherProductServiceDetails + "," : "") +
			(orderItemsList != null ? " orderItemsList=" + orderItemsList + "," : "") +
			"}";
	}

}