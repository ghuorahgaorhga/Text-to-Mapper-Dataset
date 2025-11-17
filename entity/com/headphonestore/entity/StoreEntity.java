package com.headphonestore.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class StoreEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int storeId;

	private String name;

	private String neighborhood;

	private String parking;

	private String dateOpened;

	private ArrayList<StockEntity> stockList;

	public int getStoreId() {
		return storeId;
	}

	public void setStoreId(int storeId) {
		this.storeId = storeId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getNeighborhood() {
		return neighborhood;
	}

	public void setNeighborhood(String neighborhood) {
		this.neighborhood = neighborhood;
	}

	public String getParking() {
		return parking;
	}

	public void setParking(String parking) {
		this.parking = parking;
	}

	public String getDateOpened() {
		return dateOpened;
	}

	public void setDateOpened(String dateOpened) {
		this.dateOpened = dateOpened;
	}

	public ArrayList<StockEntity> getStockList() {
		return stockList;
	}

	public void setStockList(ArrayList<StockEntity> stockList) {
		this.stockList = stockList;
	}

	@Override
	public String toString() {
		return "StoreEntity{" +
			(storeId != 0 ? "storeId=" + storeId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(neighborhood != null ? " neighborhood=" + neighborhood + "," : "") +
			(parking != null ? " parking=" + parking + "," : "") +
			(dateOpened != null ? " dateOpened=" + dateOpened + "," : "") +
			(stockList != null ? " stockList=" + stockList + "," : "") +
			"}";
	}

}