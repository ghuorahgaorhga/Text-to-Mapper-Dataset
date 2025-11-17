package com.ship1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ShipEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int shipId;

	private String name;

	private String type;

	private Double builtYear;

	private String clazz;

	private String flag;

	private ArrayList<CaptainEntity> captainList;

	public int getShipId() {
		return shipId;
	}

	public void setShipId(int shipId) {
		this.shipId = shipId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public Double getBuiltYear() {
		return builtYear;
	}

	public void setBuiltYear(Double builtYear) {
		this.builtYear = builtYear;
	}

	public String getClazz() {
		return clazz;
	}

	public void setClazz(String clazz) {
		this.clazz = clazz;
	}

	public String getFlag() {
		return flag;
	}

	public void setFlag(String flag) {
		this.flag = flag;
	}

	public ArrayList<CaptainEntity> getCaptainList() {
		return captainList;
	}

	public void setCaptainList(ArrayList<CaptainEntity> captainList) {
		this.captainList = captainList;
	}

	@Override
	public String toString() {
		return "ShipEntity{" +
			(shipId != 0 ? "shipId=" + shipId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(type != null ? " type=" + type + "," : "") +
			(builtYear != null ? " builtYear=" + builtYear + "," : "") +
			(clazz != null ? " clazz=" + clazz + "," : "") +
			(flag != null ? " flag=" + flag + "," : "") +
			(captainList != null ? " captainList=" + captainList + "," : "") +
			"}";
	}

}