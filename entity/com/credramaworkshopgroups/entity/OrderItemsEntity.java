package com.credramaworkshopgroups.entity;

import java.io.Serializable;

public class OrderItemsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int orderItemId;

	private int orderId;

	private int productId;

	private String orderQuantity;

	private String otherItemDetails;

	private ProductsEntity productsEntity;

	private CustomerOrdersEntity customerOrdersEntity;

	private InvoiceItemsEntity invoiceItemsEntity;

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

	public String getOrderQuantity() {
		return orderQuantity;
	}

	public void setOrderQuantity(String orderQuantity) {
		this.orderQuantity = orderQuantity;
	}

	public String getOtherItemDetails() {
		return otherItemDetails;
	}

	public void setOtherItemDetails(String otherItemDetails) {
		this.otherItemDetails = otherItemDetails;
	}

	public ProductsEntity getProductsEntity() {
		return productsEntity;
	}

	public void setProductsEntity(ProductsEntity productsEntity) {
		this.productsEntity = productsEntity;
	}

	public CustomerOrdersEntity getCustomerOrdersEntity() {
		return customerOrdersEntity;
	}

	public void setCustomerOrdersEntity(CustomerOrdersEntity customerOrdersEntity) {
		this.customerOrdersEntity = customerOrdersEntity;
	}

	public InvoiceItemsEntity getInvoiceItemsEntity() {
		return invoiceItemsEntity;
	}

	public void setInvoiceItemsEntity(InvoiceItemsEntity invoiceItemsEntity) {
		this.invoiceItemsEntity = invoiceItemsEntity;
	}

	@Override
	public String toString() {
		return "OrderItemsEntity{" +
			(orderItemId != 0 ? "orderItemId=" + orderItemId + "," : "") +
			(orderId != 0 ? "orderId=" + orderId + "," : "") +
			(productId != 0 ? "productId=" + productId + "," : "") +
			(orderQuantity != null ? " orderQuantity=" + orderQuantity + "," : "") +
			(otherItemDetails != null ? " otherItemDetails=" + otherItemDetails + "," : "") +
			(productsEntity != null ? " productsEntity=" + productsEntity + "," : "") +
			(customerOrdersEntity != null ? " customerOrdersEntity=" + customerOrdersEntity + "," : "") +
			(invoiceItemsEntity != null ? " invoiceItemsEntity=" + invoiceItemsEntity + "," : "") +
			"}";
	}

}