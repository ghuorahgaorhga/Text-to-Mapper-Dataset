package com.hospital1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class StayEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int stayID;

	private int patient;

	private int room;

	private String stayStart;

	private String stayEnd;

	private RoomEntity roomEntity;

	private PatientEntity patientEntity;

	private ArrayList<UndergoesEntity> undergoesList;

	public int getStayID() {
		return stayID;
	}

	public void setStayID(int stayID) {
		this.stayID = stayID;
	}

	public int getPatient() {
		return patient;
	}

	public void setPatient(int patient) {
		this.patient = patient;
	}

	public int getRoom() {
		return room;
	}

	public void setRoom(int room) {
		this.room = room;
	}

	public String getStayStart() {
		return stayStart;
	}

	public void setStayStart(String stayStart) {
		this.stayStart = stayStart;
	}

	public String getStayEnd() {
		return stayEnd;
	}

	public void setStayEnd(String stayEnd) {
		this.stayEnd = stayEnd;
	}

	public RoomEntity getRoomEntity() {
		return roomEntity;
	}

	public void setRoomEntity(RoomEntity roomEntity) {
		this.roomEntity = roomEntity;
	}

	public PatientEntity getPatientEntity() {
		return patientEntity;
	}

	public void setPatientEntity(PatientEntity patientEntity) {
		this.patientEntity = patientEntity;
	}

	public ArrayList<UndergoesEntity> getUndergoesList() {
		return undergoesList;
	}

	public void setUndergoesList(ArrayList<UndergoesEntity> undergoesList) {
		this.undergoesList = undergoesList;
	}

	@Override
	public String toString() {
		return "StayEntity{" +
			(stayID != 0 ? "stayID=" + stayID + "," : "") +
			(patient != 0 ? "patient=" + patient + "," : "") +
			(room != 0 ? "room=" + room + "," : "") +
			(stayStart != null ? " stayStart=" + stayStart + "," : "") +
			(stayEnd != null ? " stayEnd=" + stayEnd + "," : "") +
			(roomEntity != null ? " roomEntity=" + roomEntity + "," : "") +
			(patientEntity != null ? " patientEntity=" + patientEntity + "," : "") +
			(undergoesList != null ? " undergoesList=" + undergoesList + "," : "") +
			"}";
	}

}