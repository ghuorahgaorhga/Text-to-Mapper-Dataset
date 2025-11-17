package com.formula1.entity;

import java.io.Serializable;

public class ResultsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int resultId;

	private int raceId;

	private int driverId;

	private int constructorId;

	private int number;

	private int grid;

	private String position;

	private String positionText;

	private int positionOrder;

	private Double points;

	private String laps;

	private String time;

	private String milliseconds;

	private String fastestLap;

	private String rank;

	private String fastestLapTime;

	private String fastestLapSpeed;

	private int statusId;

	private DriversEntity driversEntity;

	private RacesEntity racesEntity;

	private ConstructorsEntity constructorsEntity;

	public int getResultId() {
		return resultId;
	}

	public void setResultId(int resultId) {
		this.resultId = resultId;
	}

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

	public int getConstructorId() {
		return constructorId;
	}

	public void setConstructorId(int constructorId) {
		this.constructorId = constructorId;
	}

	public int getNumber() {
		return number;
	}

	public void setNumber(int number) {
		this.number = number;
	}

	public int getGrid() {
		return grid;
	}

	public void setGrid(int grid) {
		this.grid = grid;
	}

	public String getPosition() {
		return position;
	}

	public void setPosition(String position) {
		this.position = position;
	}

	public String getPositionText() {
		return positionText;
	}

	public void setPositionText(String positionText) {
		this.positionText = positionText;
	}

	public int getPositionOrder() {
		return positionOrder;
	}

	public void setPositionOrder(int positionOrder) {
		this.positionOrder = positionOrder;
	}

	public Double getPoints() {
		return points;
	}

	public void setPoints(Double points) {
		this.points = points;
	}

	public String getLaps() {
		return laps;
	}

	public void setLaps(String laps) {
		this.laps = laps;
	}

	public String getTime() {
		return time;
	}

	public void setTime(String time) {
		this.time = time;
	}

	public String getMilliseconds() {
		return milliseconds;
	}

	public void setMilliseconds(String milliseconds) {
		this.milliseconds = milliseconds;
	}

	public String getFastestLap() {
		return fastestLap;
	}

	public void setFastestLap(String fastestLap) {
		this.fastestLap = fastestLap;
	}

	public String getRank() {
		return rank;
	}

	public void setRank(String rank) {
		this.rank = rank;
	}

	public String getFastestLapTime() {
		return fastestLapTime;
	}

	public void setFastestLapTime(String fastestLapTime) {
		this.fastestLapTime = fastestLapTime;
	}

	public String getFastestLapSpeed() {
		return fastestLapSpeed;
	}

	public void setFastestLapSpeed(String fastestLapSpeed) {
		this.fastestLapSpeed = fastestLapSpeed;
	}

	public int getStatusId() {
		return statusId;
	}

	public void setStatusId(int statusId) {
		this.statusId = statusId;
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

	public ConstructorsEntity getConstructorsEntity() {
		return constructorsEntity;
	}

	public void setConstructorsEntity(ConstructorsEntity constructorsEntity) {
		this.constructorsEntity = constructorsEntity;
	}

	@Override
	public String toString() {
		return "ResultsEntity{" +
			(resultId != 0 ? "resultId=" + resultId + "," : "") +
			(raceId != 0 ? "raceId=" + raceId + "," : "") +
			(driverId != 0 ? "driverId=" + driverId + "," : "") +
			(constructorId != 0 ? "constructorId=" + constructorId + "," : "") +
			(number != 0 ? "number=" + number + "," : "") +
			(grid != 0 ? "grid=" + grid + "," : "") +
			(position != null ? " position=" + position + "," : "") +
			(positionText != null ? " positionText=" + positionText + "," : "") +
			(positionOrder != 0 ? "positionOrder=" + positionOrder + "," : "") +
			(points != null ? " points=" + points + "," : "") +
			(laps != null ? " laps=" + laps + "," : "") +
			(time != null ? " time=" + time + "," : "") +
			(milliseconds != null ? " milliseconds=" + milliseconds + "," : "") +
			(fastestLap != null ? " fastestLap=" + fastestLap + "," : "") +
			(rank != null ? " rank=" + rank + "," : "") +
			(fastestLapTime != null ? " fastestLapTime=" + fastestLapTime + "," : "") +
			(fastestLapSpeed != null ? " fastestLapSpeed=" + fastestLapSpeed + "," : "") +
			(statusId != 0 ? "statusId=" + statusId + "," : "") +
			(driversEntity != null ? " driversEntity=" + driversEntity + "," : "") +
			(racesEntity != null ? " racesEntity=" + racesEntity + "," : "") +
			(constructorsEntity != null ? " constructorsEntity=" + constructorsEntity + "," : "") +
			"}";
	}

}