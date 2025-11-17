package com.aircraft.entity;

import java.io.Serializable;

public class MatchEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private Double round;

	private String location;

	private String country;

	private String date;

	private String fastestQualifying;

	private String winningPilot;

	private String winningAircraft;

	private PilotEntity pilotEntity;

	private AircraftEntity aircraftEntity;

	public Double getRound() {
		return round;
	}

	public void setRound(Double round) {
		this.round = round;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public String getFastestQualifying() {
		return fastestQualifying;
	}

	public void setFastestQualifying(String fastestQualifying) {
		this.fastestQualifying = fastestQualifying;
	}

	public String getWinningPilot() {
		return winningPilot;
	}

	public void setWinningPilot(String winningPilot) {
		this.winningPilot = winningPilot;
	}

	public String getWinningAircraft() {
		return winningAircraft;
	}

	public void setWinningAircraft(String winningAircraft) {
		this.winningAircraft = winningAircraft;
	}

	public PilotEntity getPilotEntity() {
		return pilotEntity;
	}

	public void setPilotEntity(PilotEntity pilotEntity) {
		this.pilotEntity = pilotEntity;
	}

	public AircraftEntity getAircraftEntity() {
		return aircraftEntity;
	}

	public void setAircraftEntity(AircraftEntity aircraftEntity) {
		this.aircraftEntity = aircraftEntity;
	}

	@Override
	public String toString() {
		return "MatchEntity{" +
			(round != null ? " round=" + round + "," : "") +
			(location != null ? " location=" + location + "," : "") +
			(country != null ? " country=" + country + "," : "") +
			(date != null ? " date=" + date + "," : "") +
			(fastestQualifying != null ? " fastestQualifying=" + fastestQualifying + "," : "") +
			(winningPilot != null ? " winningPilot=" + winningPilot + "," : "") +
			(winningAircraft != null ? " winningAircraft=" + winningAircraft + "," : "") +
			(pilotEntity != null ? " pilotEntity=" + pilotEntity + "," : "") +
			(aircraftEntity != null ? " aircraftEntity=" + aircraftEntity + "," : "") +
			"}";
	}

}