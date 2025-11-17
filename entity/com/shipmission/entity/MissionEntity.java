package com.shipmission.entity;

import java.io.Serializable;

public class MissionEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int missionId;

	private int shipId;

	private String code;

	private int launchedYear;

	private String location;

	private int speedKnots;

	private String fate;

	private ShipEntity shipEntity;

	public int getMissionId() {
		return missionId;
	}

	public void setMissionId(int missionId) {
		this.missionId = missionId;
	}

	public int getShipId() {
		return shipId;
	}

	public void setShipId(int shipId) {
		this.shipId = shipId;
	}

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public int getLaunchedYear() {
		return launchedYear;
	}

	public void setLaunchedYear(int launchedYear) {
		this.launchedYear = launchedYear;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public int getSpeedKnots() {
		return speedKnots;
	}

	public void setSpeedKnots(int speedKnots) {
		this.speedKnots = speedKnots;
	}

	public String getFate() {
		return fate;
	}

	public void setFate(String fate) {
		this.fate = fate;
	}

	public ShipEntity getShipEntity() {
		return shipEntity;
	}

	public void setShipEntity(ShipEntity shipEntity) {
		this.shipEntity = shipEntity;
	}

	@Override
	public String toString() {
		return "MissionEntity{" +
			(missionId != 0 ? "missionId=" + missionId + "," : "") +
			(shipId != 0 ? "shipId=" + shipId + "," : "") +
			(code != null ? " code=" + code + "," : "") +
			(launchedYear != 0 ? "launchedYear=" + launchedYear + "," : "") +
			(location != null ? " location=" + location + "," : "") +
			(speedKnots != 0 ? "speedKnots=" + speedKnots + "," : "") +
			(fate != null ? " fate=" + fate + "," : "") +
			(shipEntity != null ? " shipEntity=" + shipEntity + "," : "") +
			"}";
	}

}