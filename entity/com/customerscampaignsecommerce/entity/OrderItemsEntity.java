package com.customerscampaignsecommerce.entity;

import java.io.Serializable;

public class OrderItemsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int itemId;

	private String orderItemStatusCode;

	private int orderId;

	private int productId;

	private String itemStatusCode;

	private String itemDeliveredDatetime;

	private String itemOrderQuantity;

	private CustomerOrdersEntity customerOrdersEntity;

	private ProductsEntity productsEntity;

	public int getItemId() {
		return itemId;
	}

	public void setItemId(int itemId) {
		this.itemId = itemId;
	}

	public String getOrderItemStatusCode() {
		return orderItemStatusCode;
	}

	public void setOrderItemStatusCode(String orderItemStatusCode) {
		this.orderItemStatusCode = orderItemStatusCode;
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

	public String getItemStatusCode() {
		return itemStatusCode;
	}

	public void setItemStatusCode(String itemStatusCode) {
		this.itemStatusCode = itemStatusCode;
	}

	public String getItemDeliveredDatetime() {
		return itemDeliveredDatetime;
	}

	public void setItemDeliveredDatetime(String itemDeliveredDatetime) {
		this.itemDeliveredDatetime = itemDeliveredDatetime;
	}

	public String getItemOrderQuantity() {
		return itemOrderQuantity;
	}

	public void setItemOrderQuantity(String itemOrderQuantity) {
		this.itemOrderQuantity = itemOrderQuantity;
	}

	public CustomerOrdersEntity getCustomerOrdersEntity() {
		return customerOrdersEntity;
	}

	public void setCustomerOrdersEntity(CustomerOrdersEntity customerOrdersEntity) {
		this.customerOrdersEntity = customerOrdersEntity;
	}

	public ProductsEntity getProductsEntity() {
		return productsEntity;
	}

	public void setProductsEntity(ProductsEntity productsEntity) {
		this.productsEntity = productsEntity;
	}

	@Override
	public String toString() {
		return "OrderItemsEntity{" +
			(itemId != 0 ? "itemId=" + itemId + "," : "") +
			(orderItemStatusCode != null ? " orderItemStatusCode=" + orderItemStatusCode + "," : "") +
			(orderId != 0 ? "orderId=" + orderId + "," : "") +
			(productId != 0 ? "productId=" + productId + "," : "") +
			(itemStatusCode != null ? " itemStatusCode=" + itemStatusCode + "," : "") +
			(itemDeliveredDatetime != null ? " itemDeliveredDatetime=" + itemDeliveredDatetime + "," : "") +
			(itemOrderQuantity != null ? " itemOrderQuantity=" + itemOrderQuantity + "," : "") +
			(customerOrdersEntity != null ? " customerOrdersEntity=" + customerOrdersEntity + "," : "") +
			(productsEntity != null ? " productsEntity=" + productsEntity + "," : "") +
			"}";
	}

}