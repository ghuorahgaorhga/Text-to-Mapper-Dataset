package com.shipmission.entity;

import java.io.Serializable;

public class ShipEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int shipId;

	private String name;

	private String type;

	private String nationality;

	private int tonnage;

	private MissionEntity missionEntity;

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

	public String getNationality() {
		return nationality;
	}

	public void setNationality(String nationality) {
		this.nationality = nationality;
	}

	public int getTonnage() {
		return tonnage;
	}

	public void setTonnage(int tonnage) {
		this.tonnage = tonnage;
	}

	public MissionEntity getMissionEntity() {
		return missionEntity;
	}

	public void setMissionEntity(MissionEntity missionEntity) {
		this.missionEntity = missionEntity;
	}

	@Override
	public String toString() {
		return "ShipEntity{" +
			(shipId != 0 ? "shipId=" + shipId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(type != null ? " type=" + type + "," : "") +
			(nationality != null ? " nationality=" + nationality + "," : "") +
			(tonnage != 0 ? "tonnage=" + tonnage + "," : "") +
			(missionEntity != null ? " missionEntity=" + missionEntity + "," : "") +
			"}";
	}

}