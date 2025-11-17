package com.trackingorders.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class OrderItemsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int orderItemId;

	private int productId;

	private int orderId;

	private String orderItemStatus;

	private String orderItemDetails;

	private ProductsEntity productsEntity;

	private OrdersEntity ordersEntity;

	private ArrayList<ShipmentsEntity> shipmentsList;

	public int getOrderItemId() {
		return orderItemId;
	}

	public void setOrderItemId(int orderItemId) {
		this.orderItemId = orderItemId;
	}

	public int getProductId() {
		return productId;
	}

	public void setProductId(int productId) {
		this.productId = productId;
	}

	public int getOrderId() {
		return orderId;
	}

	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}

	public String getOrderItemStatus() {
		return orderItemStatus;
	}

	public void setOrderItemStatus(String orderItemStatus) {
		this.orderItemStatus = orderItemStatus;
	}

	public String getOrderItemDetails() {
		return orderItemDetails;
	}

	public void setOrderItemDetails(String orderItemDetails) {
		this.orderItemDetails = orderItemDetails;
	}

	public ProductsEntity getProductsEntity() {
		return productsEntity;
	}

	public void setProductsEntity(ProductsEntity productsEntity) {
		this.productsEntity = productsEntity;
	}

	public OrdersEntity getOrdersEntity() {
		return ordersEntity;
	}

	public void setOrdersEntity(OrdersEntity ordersEntity) {
		this.ordersEntity = ordersEntity;
	}

	public ArrayList<ShipmentsEntity> getShipmentsList() {
		return shipmentsList;
	}

	public void setShipmentsList(ArrayList<ShipmentsEntity> shipmentsList) {
		this.shipmentsList = shipmentsList;
	}

	@Override
	public String toString() {
		return "OrderItemsEntity{" +
			(orderItemId != 0 ? "orderItemId=" + orderItemId + "," : "") +
			(productId != 0 ? "productId=" + productId + "," : "") +
			(orderId != 0 ? "orderId=" + orderId + "," : "") +
			(orderItemStatus != null ? " orderItemStatus=" + orderItemStatus + "," : "") +
			(orderItemDetails != null ? " orderItemDetails=" + orderItemDetails + "," : "") +
			(productsEntity != null ? " productsEntity=" + productsEntity + "," : "") +
			(ordersEntity != null ? " ordersEntity=" + ordersEntity + "," : "") +
			(shipmentsList != null ? " shipmentsList=" + shipmentsList + "," : "") +
			"}";
	}

}