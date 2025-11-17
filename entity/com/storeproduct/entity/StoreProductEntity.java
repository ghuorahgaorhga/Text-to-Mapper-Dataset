package com.storeproduct.entity;

import java.io.Serializable;

public class StoreProductEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int storeId;

	private int productId;

	public int getStoreId() {
		return storeId;
	}

	public void setStoreId(int storeId) {
		this.storeId = storeId;
	}

	public int getProductId() {
		return productId;
	}

	public void setProductId(int productId) {
		this.productId = productId;
	}

	@Override
	public String toString() {
		return "StoreProductEntity{" +
			(storeId != 0 ? "storeId=" + storeId + "," : "") +
			(productId != 0 ? "productId=" + productId + "," : "") +
			"}";
	}

}