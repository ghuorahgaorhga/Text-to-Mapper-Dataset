package com.customersandaddresses.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CustomerOrdersEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int orderId;

	private int customerId;

	private String orderStatus;

	private String orderDate;

	private String orderDetails;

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

	public String getOrderStatus() {
		return orderStatus;
	}

	public void setOrderStatus(String orderStatus) {
		this.orderStatus = orderStatus;
	}

	public String getOrderDate() {
		return orderDate;
	}

	public void setOrderDate(String orderDate) {
		this.orderDate = orderDate;
	}

	public String getOrderDetails() {
		return orderDetails;
	}

	public void setOrderDetails(String orderDetails) {
		this.orderDetails = orderDetails;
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
			(orderStatus != null ? " orderStatus=" + orderStatus + "," : "") +
			(orderDate != null ? " orderDate=" + orderDate + "," : "") +
			(orderDetails != null ? " orderDetails=" + orderDetails + "," : "") +
			(customersEntity != null ? " customersEntity=" + customersEntity + "," : "") +
			(orderItemsList != null ? " orderItemsList=" + orderItemsList + "," : "") +
			"}";
	}

}