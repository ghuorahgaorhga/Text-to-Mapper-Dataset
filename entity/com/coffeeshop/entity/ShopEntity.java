package com.coffeeshop.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ShopEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int shopId;

	private String address;

	private String numOfStaff;

	private Double score;

	private String openYear;

	private ArrayList<HappyHourEntity> happyHourList;

	public int getShopId() {
		return shopId;
	}

	public void setShopId(int shopId) {
		this.shopId = shopId;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getNumOfStaff() {
		return numOfStaff;
	}

	public void setNumOfStaff(String numOfStaff) {
		this.numOfStaff = numOfStaff;
	}

	public Double getScore() {
		return score;
	}

	public void setScore(Double score) {
		this.score = score;
	}

	public String getOpenYear() {
		return openYear;
	}

	public void setOpenYear(String openYear) {
		this.openYear = openYear;
	}

	public ArrayList<HappyHourEntity> getHappyHourList() {
		return happyHourList;
	}

	public void setHappyHourList(ArrayList<HappyHourEntity> happyHourList) {
		this.happyHourList = happyHourList;
	}

	@Override
	public String toString() {
		return "ShopEntity{" +
			(shopId != 0 ? "shopId=" + shopId + "," : "") +
			(address != null ? " address=" + address + "," : "") +
			(numOfStaff != null ? " numOfStaff=" + numOfStaff + "," : "") +
			(score != null ? " score=" + score + "," : "") +
			(openYear != null ? " openYear=" + openYear + "," : "") +
			(happyHourList != null ? " happyHourList=" + happyHourList + "," : "") +
			"}";
	}

}