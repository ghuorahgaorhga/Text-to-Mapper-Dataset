package com.aircraft.entity;

import java.io.Serializable;

public class AirportAircraftEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int iD;

	private int airportId;

	private int aircraftId;

	private AircraftEntity aircraftEntity;

	private AirportEntity airportEntity;

	public int getID() {
		return iD;
	}

	public void setID(int iD) {
		this.iD = iD;
	}

	public int getAirportId() {
		return airportId;
	}

	public void setAirportId(int airportId) {
		this.airportId = airportId;
	}

	public int getAircraftId() {
		return aircraftId;
	}

	public void setAircraftId(int aircraftId) {
		this.aircraftId = aircraftId;
	}

	public AircraftEntity getAircraftEntity() {
		return aircraftEntity;
	}

	public void setAircraftEntity(AircraftEntity aircraftEntity) {
		this.aircraftEntity = aircraftEntity;
	}

	public AirportEntity getAirportEntity() {
		return airportEntity;
	}

	public void setAirportEntity(AirportEntity airportEntity) {
		this.airportEntity = airportEntity;
	}

	@Override
	public String toString() {
		return "AirportAircraftEntity{" +
			(iD != 0 ? "iD=" + iD + "," : "") +
			(airportId != 0 ? "airportId=" + airportId + "," : "") +
			(aircraftId != 0 ? "aircraftId=" + aircraftId + "," : "") +
			(aircraftEntity != null ? " aircraftEntity=" + aircraftEntity + "," : "") +
			(airportEntity != null ? " airportEntity=" + airportEntity + "," : "") +
			"}";
	}

}