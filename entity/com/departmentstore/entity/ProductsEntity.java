package com.departmentstore.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ProductsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int productId;

	private String productTypeCode;

	private String productName;

	private Double productPrice;

	private ArrayList<OrderItemsEntity> orderItemsList;

	private ArrayList<ProductSuppliersEntity> productSuppliersList;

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

	public ArrayList<OrderItemsEntity> getOrderItemsList() {
		return orderItemsList;
	}

	public void setOrderItemsList(ArrayList<OrderItemsEntity> orderItemsList) {
		this.orderItemsList = orderItemsList;
	}

	public ArrayList<ProductSuppliersEntity> getProductSuppliersList() {
		return productSuppliersList;
	}

	public void setProductSuppliersList(ArrayList<ProductSuppliersEntity> productSuppliersList) {
		this.productSuppliersList = productSuppliersList;
	}

	@Override
	public String toString() {
		return "ProductsEntity{" +
			(productId != 0 ? "productId=" + productId + "," : "") +
			(productTypeCode != null ? " productTypeCode=" + productTypeCode + "," : "") +
			(productName != null ? " productName=" + productName + "," : "") +
			(productPrice != null ? " productPrice=" + productPrice + "," : "") +
			(orderItemsList != null ? " orderItemsList=" + orderItemsList + "," : "") +
			(productSuppliersList != null ? " productSuppliersList=" + productSuppliersList + "," : "") +
			"}";
	}

}