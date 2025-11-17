package com.departmentstore.entity;

import java.io.Serializable;

public class ProductSuppliersEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int productId;

	private int supplierId;

	private String dateSuppliedFrom;

	private String dateSuppliedTo;

	private String totalAmountPurchased;

	private Double totalValuePurchased;

	private ProductsEntity productsEntity;

	private SuppliersEntity suppliersEntity;

	public int getProductId() {
		return productId;
	}

	public void setProductId(int productId) {
		this.productId = productId;
	}

	public int getSupplierId() {
		return supplierId;
	}

	public void setSupplierId(int supplierId) {
		this.supplierId = supplierId;
	}

	public String getDateSuppliedFrom() {
		return dateSuppliedFrom;
	}

	public void setDateSuppliedFrom(String dateSuppliedFrom) {
		this.dateSuppliedFrom = dateSuppliedFrom;
	}

	public String getDateSuppliedTo() {
		return dateSuppliedTo;
	}

	public void setDateSuppliedTo(String dateSuppliedTo) {
		this.dateSuppliedTo = dateSuppliedTo;
	}

	public String getTotalAmountPurchased() {
		return totalAmountPurchased;
	}

	public void setTotalAmountPurchased(String totalAmountPurchased) {
		this.totalAmountPurchased = totalAmountPurchased;
	}

	public Double getTotalValuePurchased() {
		return totalValuePurchased;
	}

	public void setTotalValuePurchased(Double totalValuePurchased) {
		this.totalValuePurchased = totalValuePurchased;
	}

	public ProductsEntity getProductsEntity() {
		return productsEntity;
	}

	public void setProductsEntity(ProductsEntity productsEntity) {
		this.productsEntity = productsEntity;
	}

	public SuppliersEntity getSuppliersEntity() {
		return suppliersEntity;
	}

	public void setSuppliersEntity(SuppliersEntity suppliersEntity) {
		this.suppliersEntity = suppliersEntity;
	}

	@Override
	public String toString() {
		return "ProductSuppliersEntity{" +
			(productId != 0 ? "productId=" + productId + "," : "") +
			(supplierId != 0 ? "supplierId=" + supplierId + "," : "") +
			(dateSuppliedFrom != null ? " dateSuppliedFrom=" + dateSuppliedFrom + "," : "") +
			(dateSuppliedTo != null ? " dateSuppliedTo=" + dateSuppliedTo + "," : "") +
			(totalAmountPurchased != null ? " totalAmountPurchased=" + totalAmountPurchased + "," : "") +
			(totalValuePurchased != null ? " totalValuePurchased=" + totalValuePurchased + "," : "") +
			(productsEntity != null ? " productsEntity=" + productsEntity + "," : "") +
			(suppliersEntity != null ? " suppliersEntity=" + suppliersEntity + "," : "") +
			"}";
	}

}