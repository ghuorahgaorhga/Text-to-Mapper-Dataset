package com.customersandinvoices.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ProductsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int productId;

	private int parentProductId;

	private String productionTypeCode;

	private Double unitPrice;

	private String productName;

	private String productColor;

	private String productSize;

	private ProductCategoriesEntity productCategoriesEntity;

	private ArrayList<OrderItemsEntity> orderItemsList;

	private ArrayList<InvoiceLineItemsEntity> invoiceLineItemsList;

	public int getProductId() {
		return productId;
	}

	public void setProductId(int productId) {
		this.productId = productId;
	}

	public int getParentProductId() {
		return parentProductId;
	}

	public void setParentProductId(int parentProductId) {
		this.parentProductId = parentProductId;
	}

	public String getProductionTypeCode() {
		return productionTypeCode;
	}

	public void setProductionTypeCode(String productionTypeCode) {
		this.productionTypeCode = productionTypeCode;
	}

	public Double getUnitPrice() {
		return unitPrice;
	}

	public void setUnitPrice(Double unitPrice) {
		this.unitPrice = unitPrice;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public String getProductColor() {
		return productColor;
	}

	public void setProductColor(String productColor) {
		this.productColor = productColor;
	}

	public String getProductSize() {
		return productSize;
	}

	public void setProductSize(String productSize) {
		this.productSize = productSize;
	}

	public ProductCategoriesEntity getProductCategoriesEntity() {
		return productCategoriesEntity;
	}

	public void setProductCategoriesEntity(ProductCategoriesEntity productCategoriesEntity) {
		this.productCategoriesEntity = productCategoriesEntity;
	}

	public ArrayList<OrderItemsEntity> getOrderItemsList() {
		return orderItemsList;
	}

	public void setOrderItemsList(ArrayList<OrderItemsEntity> orderItemsList) {
		this.orderItemsList = orderItemsList;
	}

	public ArrayList<InvoiceLineItemsEntity> getInvoiceLineItemsList() {
		return invoiceLineItemsList;
	}

	public void setInvoiceLineItemsList(ArrayList<InvoiceLineItemsEntity> invoiceLineItemsList) {
		this.invoiceLineItemsList = invoiceLineItemsList;
	}

	@Override
	public String toString() {
		return "ProductsEntity{" +
			(productId != 0 ? "productId=" + productId + "," : "") +
			(parentProductId != 0 ? "parentProductId=" + parentProductId + "," : "") +
			(productionTypeCode != null ? " productionTypeCode=" + productionTypeCode + "," : "") +
			(unitPrice != null ? " unitPrice=" + unitPrice + "," : "") +
			(productName != null ? " productName=" + productName + "," : "") +
			(productColor != null ? " productColor=" + productColor + "," : "") +
			(productSize != null ? " productSize=" + productSize + "," : "") +
			(productCategoriesEntity != null ? " productCategoriesEntity=" + productCategoriesEntity + "," : "") +
			(orderItemsList != null ? " orderItemsList=" + orderItemsList + "," : "") +
			(invoiceLineItemsList != null ? " invoiceLineItemsList=" + invoiceLineItemsList + "," : "") +
			"}";
	}

}