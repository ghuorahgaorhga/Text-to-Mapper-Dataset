package com.customersandinvoices.entity;

import java.io.Serializable;

public class InvoiceLineItemsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int orderItemId;

	private int invoiceNumber;

	private int productId;

	private String productTitle;

	private String productQuantity;

	private Double productPrice;

	private Double derivedProductCost;

	private Double derivedVatPayable;

	private Double derivedTotalCost;

	private ProductsEntity productsEntity;

	private InvoicesEntity invoicesEntity;

	private OrderItemsEntity orderItemsEntity;

	public int getOrderItemId() {
		return orderItemId;
	}

	public void setOrderItemId(int orderItemId) {
		this.orderItemId = orderItemId;
	}

	public int getInvoiceNumber() {
		return invoiceNumber;
	}

	public void setInvoiceNumber(int invoiceNumber) {
		this.invoiceNumber = invoiceNumber;
	}

	public int getProductId() {
		return productId;
	}

	public void setProductId(int productId) {
		this.productId = productId;
	}

	public String getProductTitle() {
		return productTitle;
	}

	public void setProductTitle(String productTitle) {
		this.productTitle = productTitle;
	}

	public String getProductQuantity() {
		return productQuantity;
	}

	public void setProductQuantity(String productQuantity) {
		this.productQuantity = productQuantity;
	}

	public Double getProductPrice() {
		return productPrice;
	}

	public void setProductPrice(Double productPrice) {
		this.productPrice = productPrice;
	}

	public Double getDerivedProductCost() {
		return derivedProductCost;
	}

	public void setDerivedProductCost(Double derivedProductCost) {
		this.derivedProductCost = derivedProductCost;
	}

	public Double getDerivedVatPayable() {
		return derivedVatPayable;
	}

	public void setDerivedVatPayable(Double derivedVatPayable) {
		this.derivedVatPayable = derivedVatPayable;
	}

	public Double getDerivedTotalCost() {
		return derivedTotalCost;
	}

	public void setDerivedTotalCost(Double derivedTotalCost) {
		this.derivedTotalCost = derivedTotalCost;
	}

	public ProductsEntity getProductsEntity() {
		return productsEntity;
	}

	public void setProductsEntity(ProductsEntity productsEntity) {
		this.productsEntity = productsEntity;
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
		return "InvoiceLineItemsEntity{" +
			(orderItemId != 0 ? "orderItemId=" + orderItemId + "," : "") +
			(invoiceNumber != 0 ? "invoiceNumber=" + invoiceNumber + "," : "") +
			(productId != 0 ? "productId=" + productId + "," : "") +
			(productTitle != null ? " productTitle=" + productTitle + "," : "") +
			(productQuantity != null ? " productQuantity=" + productQuantity + "," : "") +
			(productPrice != null ? " productPrice=" + productPrice + "," : "") +
			(derivedProductCost != null ? " derivedProductCost=" + derivedProductCost + "," : "") +
			(derivedVatPayable != null ? " derivedVatPayable=" + derivedVatPayable + "," : "") +
			(derivedTotalCost != null ? " derivedTotalCost=" + derivedTotalCost + "," : "") +
			(productsEntity != null ? " productsEntity=" + productsEntity + "," : "") +
			(invoicesEntity != null ? " invoicesEntity=" + invoicesEntity + "," : "") +
			(orderItemsEntity != null ? " orderItemsEntity=" + orderItemsEntity + "," : "") +
			"}";
	}

}