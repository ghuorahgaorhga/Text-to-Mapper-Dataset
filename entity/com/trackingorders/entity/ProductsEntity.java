package com.trackingorders.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ProductsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int productId;

	private String productName;

	private String productDetails;

	private ArrayList<OrderItemsEntity> orderItemsList;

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

	public ArrayList<OrderItemsEntity> getOrderItemsList() {
		return orderItemsList;
	}

	public void setOrderItemsList(ArrayList<OrderItemsEntity> orderItemsList) {
		this.orderItemsList = orderItemsList;
	}

	@Override
	public String toString() {
		return "ProductsEntity{" +
			(productId != 0 ? "productId=" + productId + "," : "") +
			(productName != null ? " productName=" + productName + "," : "") +
			(productDetails != null ? " productDetails=" + productDetails + "," : "") +
			(orderItemsList != null ? " orderItemsList=" + orderItemsList + "," : "") +
			"}";
	}

}