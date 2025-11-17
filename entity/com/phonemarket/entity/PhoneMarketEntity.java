package com.phonemarket.entity;

import java.io.Serializable;

public class PhoneMarketEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int marketId;

	private String phoneId;

	private int numOfStock;

	private PhoneEntity phoneEntity;

	private MarketEntity marketEntity;

	public int getMarketId() {
		return marketId;
	}

	public void setMarketId(int marketId) {
		this.marketId = marketId;
	}

	public String getPhoneId() {
		return phoneId;
	}

	public void setPhoneId(String phoneId) {
		this.phoneId = phoneId;
	}

	public int getNumOfStock() {
		return numOfStock;
	}

	public void setNumOfStock(int numOfStock) {
		this.numOfStock = numOfStock;
	}

	public PhoneEntity getPhoneEntity() {
		return phoneEntity;
	}

	public void setPhoneEntity(PhoneEntity phoneEntity) {
		this.phoneEntity = phoneEntity;
	}

	public MarketEntity getMarketEntity() {
		return marketEntity;
	}

	public void setMarketEntity(MarketEntity marketEntity) {
		this.marketEntity = marketEntity;
	}

	@Override
	public String toString() {
		return "PhoneMarketEntity{" +
			(marketId != 0 ? "marketId=" + marketId + "," : "") +
			(phoneId != null ? " phoneId=" + phoneId + "," : "") +
			(numOfStock != 0 ? "numOfStock=" + numOfStock + "," : "") +
			(phoneEntity != null ? " phoneEntity=" + phoneEntity + "," : "") +
			(marketEntity != null ? " marketEntity=" + marketEntity + "," : "") +
			"}";
	}

}