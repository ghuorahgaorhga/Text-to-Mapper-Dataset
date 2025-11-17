package com.aircraft.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class AircraftEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int aircraftId;

	private String aircraft;

	private String description;

	private String maxGrossWeight;

	private String totalDiskArea;

	private String maxDiskLoading;

	private ArrayList<MatchEntity> matchList;

	private AirportAircraftEntity airportAircraftEntity;

	public int getAircraftId() {
		return aircraftId;
	}

	public void setAircraftId(int aircraftId) {
		this.aircraftId = aircraftId;
	}

	public String getAircraft() {
		return aircraft;
	}

	public void setAircraft(String aircraft) {
		this.aircraft = aircraft;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getMaxGrossWeight() {
		return maxGrossWeight;
	}

	public void setMaxGrossWeight(String maxGrossWeight) {
		this.maxGrossWeight = maxGrossWeight;
	}

	public String getTotalDiskArea() {
		return totalDiskArea;
	}

	public void setTotalDiskArea(String totalDiskArea) {
		this.totalDiskArea = totalDiskArea;
	}

	public String getMaxDiskLoading() {
		return maxDiskLoading;
	}

	public void setMaxDiskLoading(String maxDiskLoading) {
		this.maxDiskLoading = maxDiskLoading;
	}

	public ArrayList<MatchEntity> getMatchList() {
		return matchList;
	}

	public void setMatchList(ArrayList<MatchEntity> matchList) {
		this.matchList = matchList;
	}

	public AirportAircraftEntity getAirportAircraftEntity() {
		return airportAircraftEntity;
	}

	public void setAirportAircraftEntity(AirportAircraftEntity airportAircraftEntity) {
		this.airportAircraftEntity = airportAircraftEntity;
	}

	@Override
	public String toString() {
		return "AircraftEntity{" +
			(aircraftId != 0 ? "aircraftId=" + aircraftId + "," : "") +
			(aircraft != null ? " aircraft=" + aircraft + "," : "") +
			(description != null ? " description=" + description + "," : "") +
			(maxGrossWeight != null ? " maxGrossWeight=" + maxGrossWeight + "," : "") +
			(totalDiskArea != null ? " totalDiskArea=" + totalDiskArea + "," : "") +
			(maxDiskLoading != null ? " maxDiskLoading=" + maxDiskLoading + "," : "") +
			(matchList != null ? " matchList=" + matchList + "," : "") +
			(airportAircraftEntity != null ? " airportAircraftEntity=" + airportAircraftEntity + "," : "") +
			"}";
	}

}