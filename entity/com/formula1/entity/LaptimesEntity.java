package com.formula1.entity;

import java.io.Serializable;

public class LaptimesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int raceId;

	private int driverId;

	private int lap;

	private int position;

	private String time;

	private int milliseconds;

	private DriversEntity driversEntity;

	private RacesEntity racesEntity;

	public int getRaceId() {
		return raceId;
	}

	public void setRaceId(int raceId) {
		this.raceId = raceId;
	}

	public int getDriverId() {
		return driverId;
	}

	public void setDriverId(int driverId) {
		this.driverId = driverId;
	}

	public int getLap() {
		return lap;
	}

	public void setLap(int lap) {
		this.lap = lap;
	}

	public int getPosition() {
		return position;
	}

	public void setPosition(int position) {
		this.position = position;
	}

	public String getTime() {
		return time;
	}

	public void setTime(String time) {
		this.time = time;
	}

	public int getMilliseconds() {
		return milliseconds;
	}

	public void setMilliseconds(int milliseconds) {
		this.milliseconds = milliseconds;
	}

	public DriversEntity getDriversEntity() {
		return driversEntity;
	}

	public void setDriversEntity(DriversEntity driversEntity) {
		this.driversEntity = driversEntity;
	}

	public RacesEntity getRacesEntity() {
		return racesEntity;
	}

	public void setRacesEntity(RacesEntity racesEntity) {
		this.racesEntity = racesEntity;
	}

	@Override
	public String toString() {
		return "LaptimesEntity{" +
			(raceId != 0 ? "raceId=" + raceId + "," : "") +
			(driverId != 0 ? "driverId=" + driverId + "," : "") +
			(lap != 0 ? "lap=" + lap + "," : "") +
			(position != 0 ? "position=" + position + "," : "") +
			(time != null ? " time=" + time + "," : "") +
			(milliseconds != 0 ? "milliseconds=" + milliseconds + "," : "") +
			(driversEntity != null ? " driversEntity=" + driversEntity + "," : "") +
			(racesEntity != null ? " racesEntity=" + racesEntity + "," : "") +
			"}";
	}

}