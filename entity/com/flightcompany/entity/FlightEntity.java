package com.flightcompany.entity;

import java.io.Serializable;

public class FlightEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int id;

	private String vehicleFlightNumber;

	private String date;

	private String pilot;

	private Double velocity;

	private Double altitude;

	private int airportId;

	private int companyId;

	private OperateCompanyEntity operateCompanyEntity;

	private AirportEntity airportEntity;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getVehicleFlightNumber() {
		return vehicleFlightNumber;
	}

	public void setVehicleFlightNumber(String vehicleFlightNumber) {
		this.vehicleFlightNumber = vehicleFlightNumber;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public String getPilot() {
		return pilot;
	}

	public void setPilot(String pilot) {
		this.pilot = pilot;
	}

	public Double getVelocity() {
		return velocity;
	}

	public void setVelocity(Double velocity) {
		this.velocity = velocity;
	}

	public Double getAltitude() {
		return altitude;
	}

	public void setAltitude(Double altitude) {
		this.altitude = altitude;
	}

	public int getAirportId() {
		return airportId;
	}

	public void setAirportId(int airportId) {
		this.airportId = airportId;
	}

	public int getCompanyId() {
		return companyId;
	}

	public void setCompanyId(int companyId) {
		this.companyId = companyId;
	}

	public OperateCompanyEntity getOperateCompanyEntity() {
		return operateCompanyEntity;
	}

	public void setOperateCompanyEntity(OperateCompanyEntity operateCompanyEntity) {
		this.operateCompanyEntity = operateCompanyEntity;
	}

	public AirportEntity getAirportEntity() {
		return airportEntity;
	}

	public void setAirportEntity(AirportEntity airportEntity) {
		this.airportEntity = airportEntity;
	}

	@Override
	public String toString() {
		return "FlightEntity{" +
			(id != 0 ? "id=" + id + "," : "") +
			(vehicleFlightNumber != null ? " vehicleFlightNumber=" + vehicleFlightNumber + "," : "") +
			(date != null ? " date=" + date + "," : "") +
			(pilot != null ? " pilot=" + pilot + "," : "") +
			(velocity != null ? " velocity=" + velocity + "," : "") +
			(altitude != null ? " altitude=" + altitude + "," : "") +
			(airportId != 0 ? "airportId=" + airportId + "," : "") +
			(companyId != 0 ? "companyId=" + companyId + "," : "") +
			(operateCompanyEntity != null ? " operateCompanyEntity=" + operateCompanyEntity + "," : "") +
			(airportEntity != null ? " airportEntity=" + airportEntity + "," : "") +
			"}";
	}

}