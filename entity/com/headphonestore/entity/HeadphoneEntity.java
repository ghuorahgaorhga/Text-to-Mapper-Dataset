package com.headphonestore.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class HeadphoneEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int headphoneId;

	private String model;

	private String clazz;

	private Double driverMatchedDb;

	private String construction;

	private String earpads;

	private int price;

	private ArrayList<StockEntity> stockList;

	public int getHeadphoneId() {
		return headphoneId;
	}

	public void setHeadphoneId(int headphoneId) {
		this.headphoneId = headphoneId;
	}

	public String getModel() {
		return model;
	}

	public void setModel(String model) {
		this.model = model;
	}

	public String getClazz() {
		return clazz;
	}

	public void setClazz(String clazz) {
		this.clazz = clazz;
	}

	public Double getDriverMatchedDb() {
		return driverMatchedDb;
	}

	public void setDriverMatchedDb(Double driverMatchedDb) {
		this.driverMatchedDb = driverMatchedDb;
	}

	public String getConstruction() {
		return construction;
	}

	public void setConstruction(String construction) {
		this.construction = construction;
	}

	public String getEarpads() {
		return earpads;
	}

	public void setEarpads(String earpads) {
		this.earpads = earpads;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	public ArrayList<StockEntity> getStockList() {
		return stockList;
	}

	public void setStockList(ArrayList<StockEntity> stockList) {
		this.stockList = stockList;
	}

	@Override
	public String toString() {
		return "HeadphoneEntity{" +
			(headphoneId != 0 ? "headphoneId=" + headphoneId + "," : "") +
			(model != null ? " model=" + model + "," : "") +
			(clazz != null ? " clazz=" + clazz + "," : "") +
			(driverMatchedDb != null ? " driverMatchedDb=" + driverMatchedDb + "," : "") +
			(construction != null ? " construction=" + construction + "," : "") +
			(earpads != null ? " earpads=" + earpads + "," : "") +
			(price != 0 ? "price=" + price + "," : "") +
			(stockList != null ? " stockList=" + stockList + "," : "") +
			"}";
	}

}