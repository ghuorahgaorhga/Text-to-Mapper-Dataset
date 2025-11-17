package com.formula1.entity;

import java.io.Serializable;

public class PitstopsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int raceId;

	private int driverId;

	private int stop;

	private int lap;

	private String time;

	private String duration;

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

	public int getStop() {
		return stop;
	}

	public void setStop(int stop) {
		this.stop = stop;
	}

	public int getLap() {
		return lap;
	}

	public void setLap(int lap) {
		this.lap = lap;
	}

	public String getTime() {
		return time;
	}

	public void setTime(String time) {
		this.time = time;
	}

	public String getDuration() {
		return duration;
	}

	public void setDuration(String duration) {
		this.duration = duration;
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
		return "PitstopsEntity{" +
			(raceId != 0 ? "raceId=" + raceId + "," : "") +
			(driverId != 0 ? "driverId=" + driverId + "," : "") +
			(stop != 0 ? "stop=" + stop + "," : "") +
			(lap != 0 ? "lap=" + lap + "," : "") +
			(time != null ? " time=" + time + "," : "") +
			(duration != null ? " duration=" + duration + "," : "") +
			(milliseconds != 0 ? "milliseconds=" + milliseconds + "," : "") +
			(driversEntity != null ? " driversEntity=" + driversEntity + "," : "") +
			(racesEntity != null ? " racesEntity=" + racesEntity + "," : "") +
			"}";
	}

}