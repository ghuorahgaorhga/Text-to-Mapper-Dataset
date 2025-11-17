package com.realestaterentals.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class RefRoomTypesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String roomTypeCode;

	private String roomTypeDescription;

	private ArrayList<RoomsEntity> roomsList;

	public String getRoomTypeCode() {
		return roomTypeCode;
	}

	public void setRoomTypeCode(String roomTypeCode) {
		this.roomTypeCode = roomTypeCode;
	}

	public String getRoomTypeDescription() {
		return roomTypeDescription;
	}

	public void setRoomTypeDescription(String roomTypeDescription) {
		this.roomTypeDescription = roomTypeDescription;
	}

	public ArrayList<RoomsEntity> getRoomsList() {
		return roomsList;
	}

	public void setRoomsList(ArrayList<RoomsEntity> roomsList) {
		this.roomsList = roomsList;
	}

	@Override
	public String toString() {
		return "RefRoomTypesEntity{" +
			(roomTypeCode != null ? " roomTypeCode=" + roomTypeCode + "," : "") +
			(roomTypeDescription != null ? " roomTypeDescription=" + roomTypeDescription + "," : "") +
			(roomsList != null ? " roomsList=" + roomsList + "," : "") +
			"}";
	}

}