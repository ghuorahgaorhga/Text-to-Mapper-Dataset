package com.formula1.entity;

import java.io.Serializable;

public class DriverstandingsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int driverStandingsId;

	private int raceId;

	private int driverId;

	private Double points;

	private int position;

	private String positionText;

	private int wins;

	private DriversEntity driversEntity;

	private RacesEntity racesEntity;

	public int getDriverStandingsId() {
		return driverStandingsId;
	}

	public void setDriverStandingsId(int driverStandingsId) {
		this.driverStandingsId = driverStandingsId;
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

	public Double getPoints() {
		return points;
	}

	public void setPoints(Double points) {
		this.points = points;
	}

	public int getPosition() {
		return position;
	}

	public void setPosition(int position) {
		this.position = position;
	}

	public String getPositionText() {
		return positionText;
	}

	public void setPositionText(String positionText) {
		this.positionText = positionText;
	}

	public int getWins() {
		return wins;
	}

	public void setWins(int wins) {
		this.wins = wins;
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
		return "DriverstandingsEntity{" +
			(driverStandingsId != 0 ? "driverStandingsId=" + driverStandingsId + "," : "") +
			(raceId != 0 ? "raceId=" + raceId + "," : "") +
			(driverId != 0 ? "driverId=" + driverId + "," : "") +
			(points != null ? " points=" + points + "," : "") +
			(position != 0 ? "position=" + position + "," : "") +
			(positionText != null ? " positionText=" + positionText + "," : "") +
			(wins != 0 ? "wins=" + wins + "," : "") +
			(driversEntity != null ? " driversEntity=" + driversEntity + "," : "") +
			(racesEntity != null ? " racesEntity=" + racesEntity + "," : "") +
			"}";
	}

}