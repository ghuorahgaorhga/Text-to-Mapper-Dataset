package com.customerdeliveries.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class RegularOrdersEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int regularOrderId;

	private int distributerId;

	private CustomersEntity customersEntity;

	private ArrayList<ProductsEntity> productsList;

	private ArrayList<ActualOrdersEntity> actualOrdersList;

	public int getRegularOrderId() {
		return regularOrderId;
	}

	public void setRegularOrderId(int regularOrderId) {
		this.regularOrderId = regularOrderId;
	}

	public int getDistributerId() {
		return distributerId;
	}

	public void setDistributerId(int distributerId) {
		this.distributerId = distributerId;
	}

	public CustomersEntity getCustomersEntity() {
		return customersEntity;
	}

	public void setCustomersEntity(CustomersEntity customersEntity) {
		this.customersEntity = customersEntity;
	}

	public ArrayList<ProductsEntity> getProductsList() {
		return productsList;
	}

	public void setProductsList(ArrayList<ProductsEntity> productsList) {
		this.productsList = productsList;
	}

	public ArrayList<ActualOrdersEntity> getActualOrdersList() {
		return actualOrdersList;
	}

	public void setActualOrdersList(ArrayList<ActualOrdersEntity> actualOrdersList) {
		this.actualOrdersList = actualOrdersList;
	}

	@Override
	public String toString() {
		return "RegularOrdersEntity{" +
			(regularOrderId != 0 ? "regularOrderId=" + regularOrderId + "," : "") +
			(distributerId != 0 ? "distributerId=" + distributerId + "," : "") +
			(customersEntity != null ? " customersEntity=" + customersEntity + "," : "") +
			(productsList != null ? " productsList=" + productsList + "," : "") +
			(actualOrdersList != null ? " actualOrdersList=" + actualOrdersList + "," : "") +
			"}";
	}

}