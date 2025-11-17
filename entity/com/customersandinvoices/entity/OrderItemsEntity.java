package com.customersandinvoices.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class OrderItemsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int orderItemId;

	private int orderId;

	private int productId;

	private String productQuantity;

	private String otherOrderItemDetails;

	private OrdersEntity ordersEntity;

	private ProductsEntity productsEntity;

	private ArrayList<InvoiceLineItemsEntity> invoiceLineItemsList;

	public int getOrderItemId() {
		return orderItemId;
	}

	public void setOrderItemId(int orderItemId) {
		this.orderItemId = orderItemId;
	}

	public int getOrderId() {
		return orderId;
	}

	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}

	public int getProductId() {
		return productId;
	}

	public void setProductId(int productId) {
		this.productId = productId;
	}

	public String getProductQuantity() {
		return productQuantity;
	}

	public void setProductQuantity(String productQuantity) {
		this.productQuantity = productQuantity;
	}

	public String getOtherOrderItemDetails() {
		return otherOrderItemDetails;
	}

	public void setOtherOrderItemDetails(String otherOrderItemDetails) {
		this.otherOrderItemDetails = otherOrderItemDetails;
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

	public ArrayList<InvoiceLineItemsEntity> getInvoiceLineItemsList() {
		return invoiceLineItemsList;
	}

	public void setInvoiceLineItemsList(ArrayList<InvoiceLineItemsEntity> invoiceLineItemsList) {
		this.invoiceLineItemsList = invoiceLineItemsList;
	}

	@Override
	public String toString() {
		return "OrderItemsEntity{" +
			(orderItemId != 0 ? "orderItemId=" + orderItemId + "," : "") +
			(orderId != 0 ? "orderId=" + orderId + "," : "") +
			(productId != 0 ? "productId=" + productId + "," : "") +
			(productQuantity != null ? " productQuantity=" + productQuantity + "," : "") +
			(otherOrderItemDetails != null ? " otherOrderItemDetails=" + otherOrderItemDetails + "," : "") +
			(ordersEntity != null ? " ordersEntity=" + ordersEntity + "," : "") +
			(productsEntity != null ? " productsEntity=" + productsEntity + "," : "") +
			(invoiceLineItemsList != null ? " invoiceLineItemsList=" + invoiceLineItemsList + "," : "") +
			"}";
	}

}