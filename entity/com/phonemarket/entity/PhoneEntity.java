package com.phonemarket.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class PhoneEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String name;

	private int phoneId;

	private int memoryInG;

	private String carrier;

	private Double price;

	private ArrayList<PhoneMarketEntity> phoneMarketList;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getPhoneId() {
		return phoneId;
	}

	public void setPhoneId(int phoneId) {
		this.phoneId = phoneId;
	}

	public int getMemoryInG() {
		return memoryInG;
	}

	public void setMemoryInG(int memoryInG) {
		this.memoryInG = memoryInG;
	}

	public String getCarrier() {
		return carrier;
	}

	public void setCarrier(String carrier) {
		this.carrier = carrier;
	}

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}

	public ArrayList<PhoneMarketEntity> getPhoneMarketList() {
		return phoneMarketList;
	}

	public void setPhoneMarketList(ArrayList<PhoneMarketEntity> phoneMarketList) {
		this.phoneMarketList = phoneMarketList;
	}

	@Override
	public String toString() {
		return "PhoneEntity{" +
			(name != null ? " name=" + name + "," : "") +
			(phoneId != 0 ? "phoneId=" + phoneId + "," : "") +
			(memoryInG != 0 ? "memoryInG=" + memoryInG + "," : "") +
			(carrier != null ? " carrier=" + carrier + "," : "") +
			(price != null ? " price=" + price + "," : "") +
			(phoneMarketList != null ? " phoneMarketList=" + phoneMarketList + "," : "") +
			"}";
	}

}