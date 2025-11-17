package com.carroadrace.entity;

import java.io.Serializable;

public class RaceEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int road;

	private int driverId;

	private String raceName;

	private String polePosition;

	private String fastestLap;

	private String winningDriver;

	private String winningTeam;

	private String report;

	private DriverEntity driverEntity;

	public int getRoad() {
		return road;
	}

	public void setRoad(int road) {
		this.road = road;
	}

	public int getDriverId() {
		return driverId;
	}

	public void setDriverId(int driverId) {
		this.driverId = driverId;
	}

	public String getRaceName() {
		return raceName;
	}

	public void setRaceName(String raceName) {
		this.raceName = raceName;
	}

	public String getPolePosition() {
		return polePosition;
	}

	public void setPolePosition(String polePosition) {
		this.polePosition = polePosition;
	}

	public String getFastestLap() {
		return fastestLap;
	}

	public void setFastestLap(String fastestLap) {
		this.fastestLap = fastestLap;
	}

	public String getWinningDriver() {
		return winningDriver;
	}

	public void setWinningDriver(String winningDriver) {
		this.winningDriver = winningDriver;
	}

	public String getWinningTeam() {
		return winningTeam;
	}

	public void setWinningTeam(String winningTeam) {
		this.winningTeam = winningTeam;
	}

	public String getReport() {
		return report;
	}

	public void setReport(String report) {
		this.report = report;
	}

	public DriverEntity getDriverEntity() {
		return driverEntity;
	}

	public void setDriverEntity(DriverEntity driverEntity) {
		this.driverEntity = driverEntity;
	}

	@Override
	public String toString() {
		return "RaceEntity{" +
			(road != 0 ? "road=" + road + "," : "") +
			(driverId != 0 ? "driverId=" + driverId + "," : "") +
			(raceName != null ? " raceName=" + raceName + "," : "") +
			(polePosition != null ? " polePosition=" + polePosition + "," : "") +
			(fastestLap != null ? " fastestLap=" + fastestLap + "," : "") +
			(winningDriver != null ? " winningDriver=" + winningDriver + "," : "") +
			(winningTeam != null ? " winningTeam=" + winningTeam + "," : "") +
			(report != null ? " report=" + report + "," : "") +
			(driverEntity != null ? " driverEntity=" + driverEntity + "," : "") +
			"}";
	}

}