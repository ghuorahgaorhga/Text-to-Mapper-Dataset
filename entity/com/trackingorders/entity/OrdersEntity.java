package com.trackingorders.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class OrdersEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int orderId;

	private int customerId;

	private String orderStatus;

	private String dateOrderPlaced;

	private String orderDetails;

	private CustomersEntity customersEntity;

	private ArrayList<OrderItemsEntity> orderItemsList;

	private ArrayList<ShipmentsEntity> shipmentsList;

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

	public String getDateOrderPlaced() {
		return dateOrderPlaced;
	}

	public void setDateOrderPlaced(String dateOrderPlaced) {
		this.dateOrderPlaced = dateOrderPlaced;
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

	public ArrayList<ShipmentsEntity> getShipmentsList() {
		return shipmentsList;
	}

	public void setShipmentsList(ArrayList<ShipmentsEntity> shipmentsList) {
		this.shipmentsList = shipmentsList;
	}

	@Override
	public String toString() {
		return "OrdersEntity{" +
			(orderId != 0 ? "orderId=" + orderId + "," : "") +
			(customerId != 0 ? "customerId=" + customerId + "," : "") +
			(orderStatus != null ? " orderStatus=" + orderStatus + "," : "") +
			(dateOrderPlaced != null ? " dateOrderPlaced=" + dateOrderPlaced + "," : "") +
			(orderDetails != null ? " orderDetails=" + orderDetails + "," : "") +
			(customersEntity != null ? " customersEntity=" + customersEntity + "," : "") +
			(orderItemsList != null ? " orderItemsList=" + orderItemsList + "," : "") +
			(shipmentsList != null ? " shipmentsList=" + shipmentsList + "," : "") +
			"}";
	}

}