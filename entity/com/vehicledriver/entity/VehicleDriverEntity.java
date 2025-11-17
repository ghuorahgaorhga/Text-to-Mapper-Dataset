package com.vehicledriver.entity;

import java.io.Serializable;

public class VehicleDriverEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int driverId;

	private int vehicleId;

	public int getDriverId() {
		return driverId;
	}

	public void setDriverId(int driverId) {
		this.driverId = driverId;
	}

	public int getVehicleId() {
		return vehicleId;
	}

	public void setVehicleId(int vehicleId) {
		this.vehicleId = vehicleId;
	}

	@Override
	public String toString() {
		return "VehicleDriverEntity{" +
			(driverId != 0 ? "driverId=" + driverId + "," : "") +
			(vehicleId != 0 ? "vehicleId=" + vehicleId + "," : "") +
			"}";
	}

}