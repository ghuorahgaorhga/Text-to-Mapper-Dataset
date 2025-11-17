package com.vehicledriver.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class DriverEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int driverId;

	private String name;

	private String citizenship;

	private String racingSeries;

	private ArrayList<VehicleEntity> vehicleList;

	public int getDriverId() {
		return driverId;
	}

	public void setDriverId(int driverId) {
		this.driverId = driverId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getCitizenship() {
		return citizenship;
	}

	public void setCitizenship(String citizenship) {
		this.citizenship = citizenship;
	}

	public String getRacingSeries() {
		return racingSeries;
	}

	public void setRacingSeries(String racingSeries) {
		this.racingSeries = racingSeries;
	}

	public ArrayList<VehicleEntity> getVehicleList() {
		return vehicleList;
	}

	public void setVehicleList(ArrayList<VehicleEntity> vehicleList) {
		this.vehicleList = vehicleList;
	}

	@Override
	public String toString() {
		return "DriverEntity{" +
			(driverId != 0 ? "driverId=" + driverId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(citizenship != null ? " citizenship=" + citizenship + "," : "") +
			(racingSeries != null ? " racingSeries=" + racingSeries + "," : "") +
			(vehicleList != null ? " vehicleList=" + vehicleList + "," : "") +
			"}";
	}

}