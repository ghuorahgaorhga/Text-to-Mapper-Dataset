package com.trackingorders.entity;

import java.io.Serializable;

public class ShipmentItemsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int shipmentId;

	private int orderItemId;

	public int getShipmentId() {
		return shipmentId;
	}

	public void setShipmentId(int shipmentId) {
		this.shipmentId = shipmentId;
	}

	public int getOrderItemId() {
		return orderItemId;
	}

	public void setOrderItemId(int orderItemId) {
		this.orderItemId = orderItemId;
	}

	@Override
	public String toString() {
		return "ShipmentItemsEntity{" +
			(shipmentId != 0 ? "shipmentId=" + shipmentId + "," : "") +
			(orderItemId != 0 ? "orderItemId=" + orderItemId + "," : "") +
			"}";
	}

}