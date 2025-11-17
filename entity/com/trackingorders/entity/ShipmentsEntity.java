package com.trackingorders.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ShipmentsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int shipmentId;

	private int orderId;

	private int invoiceNumber;

	private String shipmentTrackingNumber;

	private String shipmentDate;

	private String otherShipmentDetails;

	private InvoicesEntity invoicesEntity;

	private OrdersEntity ordersEntity;

	private ArrayList<OrderItemsEntity> orderItemsList;

	public int getShipmentId() {
		return shipmentId;
	}

	public void setShipmentId(int shipmentId) {
		this.shipmentId = shipmentId;
	}

	public int getOrderId() {
		return orderId;
	}

	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}

	public int getInvoiceNumber() {
		return invoiceNumber;
	}

	public void setInvoiceNumber(int invoiceNumber) {
		this.invoiceNumber = invoiceNumber;
	}

	public String getShipmentTrackingNumber() {
		return shipmentTrackingNumber;
	}

	public void setShipmentTrackingNumber(String shipmentTrackingNumber) {
		this.shipmentTrackingNumber = shipmentTrackingNumber;
	}

	public String getShipmentDate() {
		return shipmentDate;
	}

	public void setShipmentDate(String shipmentDate) {
		this.shipmentDate = shipmentDate;
	}

	public String getOtherShipmentDetails() {
		return otherShipmentDetails;
	}

	public void setOtherShipmentDetails(String otherShipmentDetails) {
		this.otherShipmentDetails = otherShipmentDetails;
	}

	public InvoicesEntity getInvoicesEntity() {
		return invoicesEntity;
	}

	public void setInvoicesEntity(InvoicesEntity invoicesEntity) {
		this.invoicesEntity = invoicesEntity;
	}

	public OrdersEntity getOrdersEntity() {
		return ordersEntity;
	}

	public void setOrdersEntity(OrdersEntity ordersEntity) {
		this.ordersEntity = ordersEntity;
	}

	public ArrayList<OrderItemsEntity> getOrderItemsList() {
		return orderItemsList;
	}

	public void setOrderItemsList(ArrayList<OrderItemsEntity> orderItemsList) {
		this.orderItemsList = orderItemsList;
	}

	@Override
	public String toString() {
		return "ShipmentsEntity{" +
			(shipmentId != 0 ? "shipmentId=" + shipmentId + "," : "") +
			(orderId != 0 ? "orderId=" + orderId + "," : "") +
			(invoiceNumber != 0 ? "invoiceNumber=" + invoiceNumber + "," : "") +
			(shipmentTrackingNumber != null ? " shipmentTrackingNumber=" + shipmentTrackingNumber + "," : "") +
			(shipmentDate != null ? " shipmentDate=" + shipmentDate + "," : "") +
			(otherShipmentDetails != null ? " otherShipmentDetails=" + otherShipmentDetails + "," : "") +
			(invoicesEntity != null ? " invoicesEntity=" + invoicesEntity + "," : "") +
			(ordersEntity != null ? " ordersEntity=" + ordersEntity + "," : "") +
			(orderItemsList != null ? " orderItemsList=" + orderItemsList + "," : "") +
			"}";
	}

}