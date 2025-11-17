package com.device.entity;

import java.io.Serializable;

public class StockEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int shopId;

	private int deviceId;

	private int quantity;

	private DeviceEntity deviceEntity;

	private ShopEntity shopEntity;

	public int getShopId() {
		return shopId;
	}

	public void setShopId(int shopId) {
		this.shopId = shopId;
	}

	public int getDeviceId() {
		return deviceId;
	}

	public void setDeviceId(int deviceId) {
		this.deviceId = deviceId;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public DeviceEntity getDeviceEntity() {
		return deviceEntity;
	}

	public void setDeviceEntity(DeviceEntity deviceEntity) {
		this.deviceEntity = deviceEntity;
	}

	public ShopEntity getShopEntity() {
		return shopEntity;
	}

	public void setShopEntity(ShopEntity shopEntity) {
		this.shopEntity = shopEntity;
	}

	@Override
	public String toString() {
		return "StockEntity{" +
			(shopId != 0 ? "shopId=" + shopId + "," : "") +
			(deviceId != 0 ? "deviceId=" + deviceId + "," : "") +
			(quantity != 0 ? "quantity=" + quantity + "," : "") +
			(deviceEntity != null ? " deviceEntity=" + deviceEntity + "," : "") +
			(shopEntity != null ? " shopEntity=" + shopEntity + "," : "") +
			"}";
	}

}