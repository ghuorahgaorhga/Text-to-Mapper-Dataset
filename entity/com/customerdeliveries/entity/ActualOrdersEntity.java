package com.customerdeliveries.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ActualOrdersEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int actualOrderId;

	private String orderStatusCode;

	private int regularOrderId;

	private String actualOrderDate;

	private RegularOrdersEntity regularOrdersEntity;

	private ArrayList<ProductsEntity> productsList;

	private ArrayList<OrderDeliveriesEntity> orderDeliveriesList;

	public int getActualOrderId() {
		return actualOrderId;
	}

	public void setActualOrderId(int actualOrderId) {
		this.actualOrderId = actualOrderId;
	}

	public String getOrderStatusCode() {
		return orderStatusCode;
	}

	public void setOrderStatusCode(String orderStatusCode) {
		this.orderStatusCode = orderStatusCode;
	}

	public int getRegularOrderId() {
		return regularOrderId;
	}

	public void setRegularOrderId(int regularOrderId) {
		this.regularOrderId = regularOrderId;
	}

	public String getActualOrderDate() {
		return actualOrderDate;
	}

	public void setActualOrderDate(String actualOrderDate) {
		this.actualOrderDate = actualOrderDate;
	}

	public RegularOrdersEntity getRegularOrdersEntity() {
		return regularOrdersEntity;
	}

	public void setRegularOrdersEntity(RegularOrdersEntity regularOrdersEntity) {
		this.regularOrdersEntity = regularOrdersEntity;
	}

	public ArrayList<ProductsEntity> getProductsList() {
		return productsList;
	}

	public void setProductsList(ArrayList<ProductsEntity> productsList) {
		this.productsList = productsList;
	}

	public ArrayList<OrderDeliveriesEntity> getOrderDeliveriesList() {
		return orderDeliveriesList;
	}

	public void setOrderDeliveriesList(ArrayList<OrderDeliveriesEntity> orderDeliveriesList) {
		this.orderDeliveriesList = orderDeliveriesList;
	}

	@Override
	public String toString() {
		return "ActualOrdersEntity{" +
			(actualOrderId != 0 ? "actualOrderId=" + actualOrderId + "," : "") +
			(orderStatusCode != null ? " orderStatusCode=" + orderStatusCode + "," : "") +
			(regularOrderId != 0 ? "regularOrderId=" + regularOrderId + "," : "") +
			(actualOrderDate != null ? " actualOrderDate=" + actualOrderDate + "," : "") +
			(regularOrdersEntity != null ? " regularOrdersEntity=" + regularOrdersEntity + "," : "") +
			(productsList != null ? " productsList=" + productsList + "," : "") +
			(orderDeliveriesList != null ? " orderDeliveriesList=" + orderDeliveriesList + "," : "") +
			"}";
	}

}