package com.credramaworkshopgroups.entity;

import java.io.Serializable;

public class InvoicesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int invoiceId;

	private int orderId;

	private String paymentMethodCode;

	private int productId;

	private String orderQuantity;

	private String otherItemDetails;

	private int orderItemId;

	private RefPaymentMethodsEntity refPaymentMethodsEntity;

	private BookingsEntity bookingsEntity;

	private CustomerOrdersEntity customerOrdersEntity;

	private InvoiceItemsEntity invoiceItemsEntity;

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

	public String getPaymentMethodCode() {
		return paymentMethodCode;
	}

	public void setPaymentMethodCode(String paymentMethodCode) {
		this.paymentMethodCode = paymentMethodCode;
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

	public int getOrderItemId() {
		return orderItemId;
	}

	public void setOrderItemId(int orderItemId) {
		this.orderItemId = orderItemId;
	}

	public RefPaymentMethodsEntity getRefPaymentMethodsEntity() {
		return refPaymentMethodsEntity;
	}

	public void setRefPaymentMethodsEntity(RefPaymentMethodsEntity refPaymentMethodsEntity) {
		this.refPaymentMethodsEntity = refPaymentMethodsEntity;
	}

	public BookingsEntity getBookingsEntity() {
		return bookingsEntity;
	}

	public void setBookingsEntity(BookingsEntity bookingsEntity) {
		this.bookingsEntity = bookingsEntity;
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
		return "InvoicesEntity{" +
			(invoiceId != 0 ? "invoiceId=" + invoiceId + "," : "") +
			(orderId != 0 ? "orderId=" + orderId + "," : "") +
			(paymentMethodCode != null ? " paymentMethodCode=" + paymentMethodCode + "," : "") +
			(productId != 0 ? "productId=" + productId + "," : "") +
			(orderQuantity != null ? " orderQuantity=" + orderQuantity + "," : "") +
			(otherItemDetails != null ? " otherItemDetails=" + otherItemDetails + "," : "") +
			(orderItemId != 0 ? "orderItemId=" + orderItemId + "," : "") +
			(refPaymentMethodsEntity != null ? " refPaymentMethodsEntity=" + refPaymentMethodsEntity + "," : "") +
			(bookingsEntity != null ? " bookingsEntity=" + bookingsEntity + "," : "") +
			(customerOrdersEntity != null ? " customerOrdersEntity=" + customerOrdersEntity + "," : "") +
			(invoiceItemsEntity != null ? " invoiceItemsEntity=" + invoiceItemsEntity + "," : "") +
			"}";
	}

}