package com.aircraft.entity;

import java.io.Serializable;

public class AirportEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int airportId;

	private String airportName;

	private Double totalPassengers;

	private String change2007;

	private Double internationalPassengers;

	private Double domesticPassengers;

	private Double transitPassengers;

	private Double aircraftMovements;

	private Double freightMetricTonnes;

	private AirportAircraftEntity airportAircraftEntity;

	public int getAirportId() {
		return airportId;
	}

	public void setAirportId(int airportId) {
		this.airportId = airportId;
	}

	public String getAirportName() {
		return airportName;
	}

	public void setAirportName(String airportName) {
		this.airportName = airportName;
	}

	public Double getTotalPassengers() {
		return totalPassengers;
	}

	public void setTotalPassengers(Double totalPassengers) {
		this.totalPassengers = totalPassengers;
	}

	public String getChange2007() {
		return change2007;
	}

	public void setChange2007(String change2007) {
		this.change2007 = change2007;
	}

	public Double getInternationalPassengers() {
		return internationalPassengers;
	}

	public void setInternationalPassengers(Double internationalPassengers) {
		this.internationalPassengers = internationalPassengers;
	}

	public Double getDomesticPassengers() {
		return domesticPassengers;
	}

	public void setDomesticPassengers(Double domesticPassengers) {
		this.domesticPassengers = domesticPassengers;
	}

	public Double getTransitPassengers() {
		return transitPassengers;
	}

	public void setTransitPassengers(Double transitPassengers) {
		this.transitPassengers = transitPassengers;
	}

	public Double getAircraftMovements() {
		return aircraftMovements;
	}

	public void setAircraftMovements(Double aircraftMovements) {
		this.aircraftMovements = aircraftMovements;
	}

	public Double getFreightMetricTonnes() {
		return freightMetricTonnes;
	}

	public void setFreightMetricTonnes(Double freightMetricTonnes) {
		this.freightMetricTonnes = freightMetricTonnes;
	}

	public AirportAircraftEntity getAirportAircraftEntity() {
		return airportAircraftEntity;
	}

	public void setAirportAircraftEntity(AirportAircraftEntity airportAircraftEntity) {
		this.airportAircraftEntity = airportAircraftEntity;
	}

	@Override
	public String toString() {
		return "AirportEntity{" +
			(airportId != 0 ? "airportId=" + airportId + "," : "") +
			(airportName != null ? " airportName=" + airportName + "," : "") +
			(totalPassengers != null ? " totalPassengers=" + totalPassengers + "," : "") +
			(change2007 != null ? " change2007=" + change2007 + "," : "") +
			(internationalPassengers != null ? " internationalPassengers=" + internationalPassengers + "," : "") +
			(domesticPassengers != null ? " domesticPassengers=" + domesticPassengers + "," : "") +
			(transitPassengers != null ? " transitPassengers=" + transitPassengers + "," : "") +
			(aircraftMovements != null ? " aircraftMovements=" + aircraftMovements + "," : "") +
			(freightMetricTonnes != null ? " freightMetricTonnes=" + freightMetricTonnes + "," : "") +
			(airportAircraftEntity != null ? " airportAircraftEntity=" + airportAircraftEntity + "," : "") +
			"}";
	}

}