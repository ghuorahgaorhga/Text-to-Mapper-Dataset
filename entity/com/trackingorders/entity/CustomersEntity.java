package com.trackingorders.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CustomersEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int customerId;

	private String customerName;

	private String customerDetails;

	private ArrayList<OrdersEntity> ordersList;

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getCustomerDetails() {
		return customerDetails;
	}

	public void setCustomerDetails(String customerDetails) {
		this.customerDetails = customerDetails;
	}

	public ArrayList<OrdersEntity> getOrdersList() {
		return ordersList;
	}

	public void setOrdersList(ArrayList<OrdersEntity> ordersList) {
		this.ordersList = ordersList;
	}

	@Override
	public String toString() {
		return "CustomersEntity{" +
			(customerId != 0 ? "customerId=" + customerId + "," : "") +
			(customerName != null ? " customerName=" + customerName + "," : "") +
			(customerDetails != null ? " customerDetails=" + customerDetails + "," : "") +
			(ordersList != null ? " ordersList=" + ordersList + "," : "") +
			"}";
	}

}