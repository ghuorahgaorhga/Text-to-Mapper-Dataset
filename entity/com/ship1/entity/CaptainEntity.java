package com.ship1.entity;

import java.io.Serializable;

public class CaptainEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int captainId;

	private String name;

	private int shipId;

	private String age;

	private String clazz;

	private String rank;

	private ShipEntity shipEntity;

	public int getCaptainId() {
		return captainId;
	}

	public void setCaptainId(int captainId) {
		this.captainId = captainId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getShipId() {
		return shipId;
	}

	public void setShipId(int shipId) {
		this.shipId = shipId;
	}

	public String getAge() {
		return age;
	}

	public void setAge(String age) {
		this.age = age;
	}

	public String getClazz() {
		return clazz;
	}

	public void setClazz(String clazz) {
		this.clazz = clazz;
	}

	public String getRank() {
		return rank;
	}

	public void setRank(String rank) {
		this.rank = rank;
	}

	public ShipEntity getShipEntity() {
		return shipEntity;
	}

	public void setShipEntity(ShipEntity shipEntity) {
		this.shipEntity = shipEntity;
	}

	@Override
	public String toString() {
		return "CaptainEntity{" +
			(captainId != 0 ? "captainId=" + captainId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(shipId != 0 ? "shipId=" + shipId + "," : "") +
			(age != null ? " age=" + age + "," : "") +
			(clazz != null ? " clazz=" + clazz + "," : "") +
			(rank != null ? " rank=" + rank + "," : "") +
			(shipEntity != null ? " shipEntity=" + shipEntity + "," : "") +
			"}";
	}

}