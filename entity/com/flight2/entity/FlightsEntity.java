package com.flight2.entity;

import java.io.Serializable;

public class FlightsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int airline;

	private int flightNo;

	private String sourceAirport;

	private String destAirport;

	private AirportsEntity airportsEntity;

	public int getAirline() {
		return airline;
	}

	public void setAirline(int airline) {
		this.airline = airline;
	}

	public int getFlightNo() {
		return flightNo;
	}

	public void setFlightNo(int flightNo) {
		this.flightNo = flightNo;
	}

	public String getSourceAirport() {
		return sourceAirport;
	}

	public void setSourceAirport(String sourceAirport) {
		this.sourceAirport = sourceAirport;
	}

	public String getDestAirport() {
		return destAirport;
	}

	public void setDestAirport(String destAirport) {
		this.destAirport = destAirport;
	}

	public AirportsEntity getAirportsEntity() {
		return airportsEntity;
	}

	public void setAirportsEntity(AirportsEntity airportsEntity) {
		this.airportsEntity = airportsEntity;
	}

	@Override
	public String toString() {
		return "FlightsEntity{" +
			(airline != 0 ? "airline=" + airline + "," : "") +
			(flightNo != 0 ? "flightNo=" + flightNo + "," : "") +
			(sourceAirport != null ? " sourceAirport=" + sourceAirport + "," : "") +
			(destAirport != null ? " destAirport=" + destAirport + "," : "") +
			(airportsEntity != null ? " airportsEntity=" + airportsEntity + "," : "") +
			"}";
	}

}