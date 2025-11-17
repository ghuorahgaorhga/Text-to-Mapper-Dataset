package com.ecommerce.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class OrderItemsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int orderItemId;

	private int productId;

	private int orderId;

	private String orderItemStatusCode;

	private OrdersEntity ordersEntity;

	private ProductsEntity productsEntity;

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

	public String getOrderItemStatusCode() {
		return orderItemStatusCode;
	}

	public void setOrderItemStatusCode(String orderItemStatusCode) {
		this.orderItemStatusCode = orderItemStatusCode;
	}

	public OrdersEntity getOrdersEntity() {
		return ordersEntity;
	}

	public void setOrdersEntity(OrdersEntity ordersEntity) {
		this.ordersEntity = ordersEntity;
	}

	public ProductsEntity getProductsEntity() {
		return productsEntity;
	}

	public void setProductsEntity(ProductsEntity productsEntity) {
		this.productsEntity = productsEntity;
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
			(orderItemStatusCode != null ? " orderItemStatusCode=" + orderItemStatusCode + "," : "") +
			(ordersEntity != null ? " ordersEntity=" + ordersEntity + "," : "") +
			(productsEntity != null ? " productsEntity=" + productsEntity + "," : "") +
			(shipmentsList != null ? " shipmentsList=" + shipmentsList + "," : "") +
			"}";
	}

}