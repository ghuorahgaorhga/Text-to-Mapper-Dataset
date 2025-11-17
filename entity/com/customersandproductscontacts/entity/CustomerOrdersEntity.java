package com.customersandproductscontacts.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CustomerOrdersEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int orderId;

	private int customerId;

	private String orderDate;

	private String orderStatusCode;

	private CustomersEntity customersEntity;

	private ArrayList<OrderItemsEntity> orderItemsList;

	public int getOrderId() {
		return orderId;
	}

	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public String getOrderDate() {
		return orderDate;
	}

	public void setOrderDate(String orderDate) {
		this.orderDate = orderDate;
	}

	public String getOrderStatusCode() {
		return orderStatusCode;
	}

	public void setOrderStatusCode(String orderStatusCode) {
		this.orderStatusCode = orderStatusCode;
	}

	public CustomersEntity getCustomersEntity() {
		return customersEntity;
	}

	public void setCustomersEntity(CustomersEntity customersEntity) {
		this.customersEntity = customersEntity;
	}

	public ArrayList<OrderItemsEntity> getOrderItemsList() {
		return orderItemsList;
	}

	public void setOrderItemsList(ArrayList<OrderItemsEntity> orderItemsList) {
		this.orderItemsList = orderItemsList;
	}

	@Override
	public String toString() {
		return "CustomerOrdersEntity{" +
			(orderId != 0 ? "orderId=" + orderId + "," : "") +
			(customerId != 0 ? "customerId=" + customerId + "," : "") +
			(orderDate != null ? " orderDate=" + orderDate + "," : "") +
			(orderStatusCode != null ? " orderStatusCode=" + orderStatusCode + "," : "") +
			(customersEntity != null ? " customersEntity=" + customersEntity + "," : "") +
			(orderItemsList != null ? " orderItemsList=" + orderItemsList + "," : "") +
			"}";
	}

}