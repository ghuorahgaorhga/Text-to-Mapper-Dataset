package com.customerdeliveries.entity;

import java.io.Serializable;

public class ActualOrderProductsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int actualOrderId;

	private int productId;

	public int getActualOrderId() {
		return actualOrderId;
	}

	public void setActualOrderId(int actualOrderId) {
		this.actualOrderId = actualOrderId;
	}

	public int getProductId() {
		return productId;
	}

	public void setProductId(int productId) {
		this.productId = productId;
	}

	@Override
	public String toString() {
		return "ActualOrderProductsEntity{" +
			(actualOrderId != 0 ? "actualOrderId=" + actualOrderId + "," : "") +
			(productId != 0 ? "productId=" + productId + "," : "") +
			"}";
	}

}