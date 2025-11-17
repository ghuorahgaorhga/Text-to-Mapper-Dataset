package com.device.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ShopEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int shopId;

	private String shopName;

	private String location;

	private String openDate;

	private int openYear;

	private ArrayList<StockEntity> stockList;

	public int getShopId() {
		return shopId;
	}

	public void setShopId(int shopId) {
		this.shopId = shopId;
	}

	public String getShopName() {
		return shopName;
	}

	public void setShopName(String shopName) {
		this.shopName = shopName;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getOpenDate() {
		return openDate;
	}

	public void setOpenDate(String openDate) {
		this.openDate = openDate;
	}

	public int getOpenYear() {
		return openYear;
	}

	public void setOpenYear(int openYear) {
		this.openYear = openYear;
	}

	public ArrayList<StockEntity> getStockList() {
		return stockList;
	}

	public void setStockList(ArrayList<StockEntity> stockList) {
		this.stockList = stockList;
	}

	@Override
	public String toString() {
		return "ShopEntity{" +
			(shopId != 0 ? "shopId=" + shopId + "," : "") +
			(shopName != null ? " shopName=" + shopName + "," : "") +
			(location != null ? " location=" + location + "," : "") +
			(openDate != null ? " openDate=" + openDate + "," : "") +
			(openYear != 0 ? "openYear=" + openYear + "," : "") +
			(stockList != null ? " stockList=" + stockList + "," : "") +
			"}";
	}

}