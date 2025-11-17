package com.customerdeliveries.entity;

import java.io.Serializable;

public class RegularOrderProductsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int regularOrderId;

	private int productId;

	public int getRegularOrderId() {
		return regularOrderId;
	}

	public void setRegularOrderId(int regularOrderId) {
		this.regularOrderId = regularOrderId;
	}

	public int getProductId() {
		return productId;
	}

	public void setProductId(int productId) {
		this.productId = productId;
	}

	@Override
	public String toString() {
		return "RegularOrderProductsEntity{" +
			(regularOrderId != 0 ? "regularOrderId=" + regularOrderId + "," : "") +
			(productId != 0 ? "productId=" + productId + "," : "") +
			"}";
	}

}