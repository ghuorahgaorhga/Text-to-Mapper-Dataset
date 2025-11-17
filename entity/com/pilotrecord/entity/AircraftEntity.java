package com.pilotrecord.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class AircraftEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int aircraftId;

	private int orderYear;

	private String manufacturer;

	private String model;

	private String fleetSeries;

	private String powertrain;

	private String fuelPropulsion;

	private ArrayList<PilotRecordEntity> pilotRecordList;

	public int getAircraftId() {
		return aircraftId;
	}

	public void setAircraftId(int aircraftId) {
		this.aircraftId = aircraftId;
	}

	public int getOrderYear() {
		return orderYear;
	}

	public void setOrderYear(int orderYear) {
		this.orderYear = orderYear;
	}

	public String getManufacturer() {
		return manufacturer;
	}

	public void setManufacturer(String manufacturer) {
		this.manufacturer = manufacturer;
	}

	public String getModel() {
		return model;
	}

	public void setModel(String model) {
		this.model = model;
	}

	public String getFleetSeries() {
		return fleetSeries;
	}

	public void setFleetSeries(String fleetSeries) {
		this.fleetSeries = fleetSeries;
	}

	public String getPowertrain() {
		return powertrain;
	}

	public void setPowertrain(String powertrain) {
		this.powertrain = powertrain;
	}

	public String getFuelPropulsion() {
		return fuelPropulsion;
	}

	public void setFuelPropulsion(String fuelPropulsion) {
		this.fuelPropulsion = fuelPropulsion;
	}

	public ArrayList<PilotRecordEntity> getPilotRecordList() {
		return pilotRecordList;
	}

	public void setPilotRecordList(ArrayList<PilotRecordEntity> pilotRecordList) {
		this.pilotRecordList = pilotRecordList;
	}

	@Override
	public String toString() {
		return "AircraftEntity{" +
			(aircraftId != 0 ? "aircraftId=" + aircraftId + "," : "") +
			(orderYear != 0 ? "orderYear=" + orderYear + "," : "") +
			(manufacturer != null ? " manufacturer=" + manufacturer + "," : "") +
			(model != null ? " model=" + model + "," : "") +
			(fleetSeries != null ? " fleetSeries=" + fleetSeries + "," : "") +
			(powertrain != null ? " powertrain=" + powertrain + "," : "") +
			(fuelPropulsion != null ? " fuelPropulsion=" + fuelPropulsion + "," : "") +
			(pilotRecordList != null ? " pilotRecordList=" + pilotRecordList + "," : "") +
			"}";
	}

}