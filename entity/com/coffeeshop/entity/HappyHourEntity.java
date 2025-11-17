package com.coffeeshop.entity;

import java.io.Serializable;

public class HappyHourEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int hHId;

	private int shopId;

	private String month;

	private int numOfShaffInCharge;

	private ShopEntity shopEntity;

	public int getHHId() {
		return hHId;
	}

	public void setHHId(int hHId) {
		this.hHId = hHId;
	}

	public int getShopId() {
		return shopId;
	}

	public void setShopId(int shopId) {
		this.shopId = shopId;
	}

	public String getMonth() {
		return month;
	}

	public void setMonth(String month) {
		this.month = month;
	}

	public int getNumOfShaffInCharge() {
		return numOfShaffInCharge;
	}

	public void setNumOfShaffInCharge(int numOfShaffInCharge) {
		this.numOfShaffInCharge = numOfShaffInCharge;
	}

	public ShopEntity getShopEntity() {
		return shopEntity;
	}

	public void setShopEntity(ShopEntity shopEntity) {
		this.shopEntity = shopEntity;
	}

	@Override
	public String toString() {
		return "HappyHourEntity{" +
			(hHId != 0 ? "hHId=" + hHId + "," : "") +
			(shopId != 0 ? "shopId=" + shopId + "," : "") +
			(month != null ? " month=" + month + "," : "") +
			(numOfShaffInCharge != 0 ? "numOfShaffInCharge=" + numOfShaffInCharge + "," : "") +
			(shopEntity != null ? " shopEntity=" + shopEntity + "," : "") +
			"}";
	}

}