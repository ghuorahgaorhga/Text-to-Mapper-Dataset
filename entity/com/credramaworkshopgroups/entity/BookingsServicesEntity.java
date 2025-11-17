package com.credramaworkshopgroups.entity;

import java.io.Serializable;

public class BookingsServicesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int orderId;

	private int productId;

	private InvoiceItemsEntity invoiceItemsEntity;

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

	public InvoiceItemsEntity getInvoiceItemsEntity() {
		return invoiceItemsEntity;
	}

	public void setInvoiceItemsEntity(InvoiceItemsEntity invoiceItemsEntity) {
		this.invoiceItemsEntity = invoiceItemsEntity;
	}

	@Override
	public String toString() {
		return "BookingsServicesEntity{" +
			(orderId != 0 ? "orderId=" + orderId + "," : "") +
			(productId != 0 ? "productId=" + productId + "," : "") +
			(invoiceItemsEntity != null ? " invoiceItemsEntity=" + invoiceItemsEntity + "," : "") +
			"}";
	}

}