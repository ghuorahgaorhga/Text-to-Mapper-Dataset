package com.customerscampaignsecommerce.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CustomerOrdersEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int orderId;

	private int customerId;

	private String orderStatusCode;

	private String shippingMethodCode;

	private String orderPlacedDatetime;

	private String orderDeliveredDatetime;

	private String orderShippingCharges;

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

	public String getOrderStatusCode() {
		return orderStatusCode;
	}

	public void setOrderStatusCode(String orderStatusCode) {
		this.orderStatusCode = orderStatusCode;
	}

	public String getShippingMethodCode() {
		return shippingMethodCode;
	}

	public void setShippingMethodCode(String shippingMethodCode) {
		this.shippingMethodCode = shippingMethodCode;
	}

	public String getOrderPlacedDatetime() {
		return orderPlacedDatetime;
	}

	public void setOrderPlacedDatetime(String orderPlacedDatetime) {
		this.orderPlacedDatetime = orderPlacedDatetime;
	}

	public String getOrderDeliveredDatetime() {
		return orderDeliveredDatetime;
	}

	public void setOrderDeliveredDatetime(String orderDeliveredDatetime) {
		this.orderDeliveredDatetime = orderDeliveredDatetime;
	}

	public String getOrderShippingCharges() {
		return orderShippingCharges;
	}

	public void setOrderShippingCharges(String orderShippingCharges) {
		this.orderShippingCharges = orderShippingCharges;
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
			(orderStatusCode != null ? " orderStatusCode=" + orderStatusCode + "," : "") +
			(shippingMethodCode != null ? " shippingMethodCode=" + shippingMethodCode + "," : "") +
			(orderPlacedDatetime != null ? " orderPlacedDatetime=" + orderPlacedDatetime + "," : "") +
			(orderDeliveredDatetime != null ? " orderDeliveredDatetime=" + orderDeliveredDatetime + "," : "") +
			(orderShippingCharges != null ? " orderShippingCharges=" + orderShippingCharges + "," : "") +
			(customersEntity != null ? " customersEntity=" + customersEntity + "," : "") +
			(orderItemsList != null ? " orderItemsList=" + orderItemsList + "," : "") +
			"}";
	}

}