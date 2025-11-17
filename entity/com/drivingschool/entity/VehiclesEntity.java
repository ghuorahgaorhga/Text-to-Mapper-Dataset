package com.drivingschool.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class VehiclesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int vehicleId;

	private String vehicleDetails;

	private ArrayList<LessonsEntity> lessonsList;

	public int getVehicleId() {
		return vehicleId;
	}

	public void setVehicleId(int vehicleId) {
		this.vehicleId = vehicleId;
	}

	public String getVehicleDetails() {
		return vehicleDetails;
	}

	public void setVehicleDetails(String vehicleDetails) {
		this.vehicleDetails = vehicleDetails;
	}

	public ArrayList<LessonsEntity> getLessonsList() {
		return lessonsList;
	}

	public void setLessonsList(ArrayList<LessonsEntity> lessonsList) {
		this.lessonsList = lessonsList;
	}

	@Override
	public String toString() {
		return "VehiclesEntity{" +
			(vehicleId != 0 ? "vehicleId=" + vehicleId + "," : "") +
			(vehicleDetails != null ? " vehicleDetails=" + vehicleDetails + "," : "") +
			(lessonsList != null ? " lessonsList=" + lessonsList + "," : "") +
			"}";
	}

}