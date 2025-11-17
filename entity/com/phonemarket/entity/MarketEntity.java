package com.phonemarket.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class MarketEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int marketId;

	private String district;

	private int numOfEmployees;

	private Double numOfShops;

	private int ranking;

	private ArrayList<PhoneMarketEntity> phoneMarketList;

	public int getMarketId() {
		return marketId;
	}

	public void setMarketId(int marketId) {
		this.marketId = marketId;
	}

	public String getDistrict() {
		return district;
	}

	public void setDistrict(String district) {
		this.district = district;
	}

	public int getNumOfEmployees() {
		return numOfEmployees;
	}

	public void setNumOfEmployees(int numOfEmployees) {
		this.numOfEmployees = numOfEmployees;
	}

	public Double getNumOfShops() {
		return numOfShops;
	}

	public void setNumOfShops(Double numOfShops) {
		this.numOfShops = numOfShops;
	}

	public int getRanking() {
		return ranking;
	}

	public void setRanking(int ranking) {
		this.ranking = ranking;
	}

	public ArrayList<PhoneMarketEntity> getPhoneMarketList() {
		return phoneMarketList;
	}

	public void setPhoneMarketList(ArrayList<PhoneMarketEntity> phoneMarketList) {
		this.phoneMarketList = phoneMarketList;
	}

	@Override
	public String toString() {
		return "MarketEntity{" +
			(marketId != 0 ? "marketId=" + marketId + "," : "") +
			(district != null ? " district=" + district + "," : "") +
			(numOfEmployees != 0 ? "numOfEmployees=" + numOfEmployees + "," : "") +
			(numOfShops != null ? " numOfShops=" + numOfShops + "," : "") +
			(ranking != 0 ? "ranking=" + ranking + "," : "") +
			(phoneMarketList != null ? " phoneMarketList=" + phoneMarketList + "," : "") +
			"}";
	}

}