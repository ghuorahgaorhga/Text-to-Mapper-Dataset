package com.pilot1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class HangarEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String planeName;

	private String location;

	private ArrayList<PilotskillsEntity> pilotskillsList;

	public String getPlaneName() {
		return planeName;
	}

	public void setPlaneName(String planeName) {
		this.planeName = planeName;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public ArrayList<PilotskillsEntity> getPilotskillsList() {
		return pilotskillsList;
	}

	public void setPilotskillsList(ArrayList<PilotskillsEntity> pilotskillsList) {
		this.pilotskillsList = pilotskillsList;
	}

	@Override
	public String toString() {
		return "HangarEntity{" +
			(planeName != null ? " planeName=" + planeName + "," : "") +
			(location != null ? " location=" + location + "," : "") +
			(pilotskillsList != null ? " pilotskillsList=" + pilotskillsList + "," : "") +
			"}";
	}

}