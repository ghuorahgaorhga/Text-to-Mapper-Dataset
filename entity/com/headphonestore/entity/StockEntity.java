package com.headphonestore.entity;

import java.io.Serializable;

public class StockEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int storeId;

	private int headphoneId;

	private int quantity;

	private HeadphoneEntity headphoneEntity;

	private StoreEntity storeEntity;

	public int getStoreId() {
		return storeId;
	}

	public void setStoreId(int storeId) {
		this.storeId = storeId;
	}

	public int getHeadphoneId() {
		return headphoneId;
	}

	public void setHeadphoneId(int headphoneId) {
		this.headphoneId = headphoneId;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public HeadphoneEntity getHeadphoneEntity() {
		return headphoneEntity;
	}

	public void setHeadphoneEntity(HeadphoneEntity headphoneEntity) {
		this.headphoneEntity = headphoneEntity;
	}

	public StoreEntity getStoreEntity() {
		return storeEntity;
	}

	public void setStoreEntity(StoreEntity storeEntity) {
		this.storeEntity = storeEntity;
	}

	@Override
	public String toString() {
		return "StockEntity{" +
			(storeId != 0 ? "storeId=" + storeId + "," : "") +
			(headphoneId != 0 ? "headphoneId=" + headphoneId + "," : "") +
			(quantity != 0 ? "quantity=" + quantity + "," : "") +
			(headphoneEntity != null ? " headphoneEntity=" + headphoneEntity + "," : "") +
			(storeEntity != null ? " storeEntity=" + storeEntity + "," : "") +
			"}";
	}

}