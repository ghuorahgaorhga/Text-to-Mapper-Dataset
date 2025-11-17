package com.pilotrecord.entity;

import java.io.Serializable;

public class PilotRecordEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int recordId;

	private int pilotId;

	private int aircraftId;

	private String date;

	private AircraftEntity aircraftEntity;

	private PilotEntity pilotEntity;

	public int getRecordId() {
		return recordId;
	}

	public void setRecordId(int recordId) {
		this.recordId = recordId;
	}

	public int getPilotId() {
		return pilotId;
	}

	public void setPilotId(int pilotId) {
		this.pilotId = pilotId;
	}

	public int getAircraftId() {
		return aircraftId;
	}

	public void setAircraftId(int aircraftId) {
		this.aircraftId = aircraftId;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public AircraftEntity getAircraftEntity() {
		return aircraftEntity;
	}

	public void setAircraftEntity(AircraftEntity aircraftEntity) {
		this.aircraftEntity = aircraftEntity;
	}

	public PilotEntity getPilotEntity() {
		return pilotEntity;
	}

	public void setPilotEntity(PilotEntity pilotEntity) {
		this.pilotEntity = pilotEntity;
	}

	@Override
	public String toString() {
		return "PilotRecordEntity{" +
			(recordId != 0 ? "recordId=" + recordId + "," : "") +
			(pilotId != 0 ? "pilotId=" + pilotId + "," : "") +
			(aircraftId != 0 ? "aircraftId=" + aircraftId + "," : "") +
			(date != null ? " date=" + date + "," : "") +
			(aircraftEntity != null ? " aircraftEntity=" + aircraftEntity + "," : "") +
			(pilotEntity != null ? " pilotEntity=" + pilotEntity + "," : "") +
			"}";
	}

}