package com.vehicledriver.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class VehicleEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int vehicleId;

	private String model;

	private String buildYear;

	private int topSpeed;

	private int power;

	private String builder;

	private String totalProduction;

	private ArrayList<DriverEntity> driverList;

	public int getVehicleId() {
		return vehicleId;
	}

	public void setVehicleId(int vehicleId) {
		this.vehicleId = vehicleId;
	}

	public String getModel() {
		return model;
	}

	public void setModel(String model) {
		this.model = model;
	}

	public String getBuildYear() {
		return buildYear;
	}

	public void setBuildYear(String buildYear) {
		this.buildYear = buildYear;
	}

	public int getTopSpeed() {
		return topSpeed;
	}

	public void setTopSpeed(int topSpeed) {
		this.topSpeed = topSpeed;
	}

	public int getPower() {
		return power;
	}

	public void setPower(int power) {
		this.power = power;
	}

	public String getBuilder() {
		return builder;
	}

	public void setBuilder(String builder) {
		this.builder = builder;
	}

	public String getTotalProduction() {
		return totalProduction;
	}

	public void setTotalProduction(String totalProduction) {
		this.totalProduction = totalProduction;
	}

	public ArrayList<DriverEntity> getDriverList() {
		return driverList;
	}

	public void setDriverList(ArrayList<DriverEntity> driverList) {
		this.driverList = driverList;
	}

	@Override
	public String toString() {
		return "VehicleEntity{" +
			(vehicleId != 0 ? "vehicleId=" + vehicleId + "," : "") +
			(model != null ? " model=" + model + "," : "") +
			(buildYear != null ? " buildYear=" + buildYear + "," : "") +
			(topSpeed != 0 ? "topSpeed=" + topSpeed + "," : "") +
			(power != 0 ? "power=" + power + "," : "") +
			(builder != null ? " builder=" + builder + "," : "") +
			(totalProduction != null ? " totalProduction=" + totalProduction + "," : "") +
			(driverList != null ? " driverList=" + driverList + "," : "") +
			"}";
	}

}