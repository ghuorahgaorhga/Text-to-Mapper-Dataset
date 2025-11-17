package com.credramaworkshopgroups.entity;

import java.io.Serializable;

public class InvoiceItemsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int invoiceItemId;

	private int invoiceId;

	private int orderId;

	private int orderItemId;

	private int productId;

	private int orderQuantity;

	private String otherItemDetails;

	private BookingsServicesEntity bookingsServicesEntity;

	private InvoicesEntity invoicesEntity;

	private OrderItemsEntity orderItemsEntity;

	public int getInvoiceItemId() {
		return invoiceItemId;
	}

	public void setInvoiceItemId(int invoiceItemId) {
		this.invoiceItemId = invoiceItemId;
	}

	public int getInvoiceId() {
		return invoiceId;
	}

	public void setInvoiceId(int invoiceId) {
		this.invoiceId = invoiceId;
	}

	public int getOrderId() {
		return orderId;
	}

	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}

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

	public int getOrderQuantity() {
		return orderQuantity;
	}

	public void setOrderQuantity(int orderQuantity) {
		this.orderQuantity = orderQuantity;
	}

	public String getOtherItemDetails() {
		return otherItemDetails;
	}

	public void setOtherItemDetails(String otherItemDetails) {
		this.otherItemDetails = otherItemDetails;
	}

	public BookingsServicesEntity getBookingsServicesEntity() {
		return bookingsServicesEntity;
	}

	public void setBookingsServicesEntity(BookingsServicesEntity bookingsServicesEntity) {
		this.bookingsServicesEntity = bookingsServicesEntity;
	}

	public InvoicesEntity getInvoicesEntity() {
		return invoicesEntity;
	}

	public void setInvoicesEntity(InvoicesEntity invoicesEntity) {
		this.invoicesEntity = invoicesEntity;
	}

	public OrderItemsEntity getOrderItemsEntity() {
		return orderItemsEntity;
	}

	public void setOrderItemsEntity(OrderItemsEntity orderItemsEntity) {
		this.orderItemsEntity = orderItemsEntity;
	}

	@Override
	public String toString() {
		return "InvoiceItemsEntity{" +
			(invoiceItemId != 0 ? "invoiceItemId=" + invoiceItemId + "," : "") +
			(invoiceId != 0 ? "invoiceId=" + invoiceId + "," : "") +
			(orderId != 0 ? "orderId=" + orderId + "," : "") +
			(orderItemId != 0 ? "orderItemId=" + orderItemId + "," : "") +
			(productId != 0 ? "productId=" + productId + "," : "") +
			(orderQuantity != 0 ? "orderQuantity=" + orderQuantity + "," : "") +
			(otherItemDetails != null ? " otherItemDetails=" + otherItemDetails + "," : "") +
			(bookingsServicesEntity != null ? " bookingsServicesEntity=" + bookingsServicesEntity + "," : "") +
			(invoicesEntity != null ? " invoicesEntity=" + invoicesEntity + "," : "") +
			(orderItemsEntity != null ? " orderItemsEntity=" + orderItemsEntity + "," : "") +
			"}";
	}

}