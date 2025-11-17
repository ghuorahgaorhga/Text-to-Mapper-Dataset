package com.inn1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class RoomsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String roomId;

	private String roomName;

	private int beds;

	private String bedType;

	private int maxOccupancy;

	private int basePrice;

	private String decor;

	private ArrayList<ReservationsEntity> reservationsList;

	public String getRoomId() {
		return roomId;
	}

	public void setRoomId(String roomId) {
		this.roomId = roomId;
	}

	public String getRoomName() {
		return roomName;
	}

	public void setRoomName(String roomName) {
		this.roomName = roomName;
	}

	public int getBeds() {
		return beds;
	}

	public void setBeds(int beds) {
		this.beds = beds;
	}

	public String getBedType() {
		return bedType;
	}

	public void setBedType(String bedType) {
		this.bedType = bedType;
	}

	public int getMaxOccupancy() {
		return maxOccupancy;
	}

	public void setMaxOccupancy(int maxOccupancy) {
		this.maxOccupancy = maxOccupancy;
	}

	public int getBasePrice() {
		return basePrice;
	}

	public void setBasePrice(int basePrice) {
		this.basePrice = basePrice;
	}

	public String getDecor() {
		return decor;
	}

	public void setDecor(String decor) {
		this.decor = decor;
	}

	public ArrayList<ReservationsEntity> getReservationsList() {
		return reservationsList;
	}

	public void setReservationsList(ArrayList<ReservationsEntity> reservationsList) {
		this.reservationsList = reservationsList;
	}

	@Override
	public String toString() {
		return "RoomsEntity{" +
			(roomId != null ? " roomId=" + roomId + "," : "") +
			(roomName != null ? " roomName=" + roomName + "," : "") +
			(beds != 0 ? "beds=" + beds + "," : "") +
			(bedType != null ? " bedType=" + bedType + "," : "") +
			(maxOccupancy != 0 ? "maxOccupancy=" + maxOccupancy + "," : "") +
			(basePrice != 0 ? "basePrice=" + basePrice + "," : "") +
			(decor != null ? " decor=" + decor + "," : "") +
			(reservationsList != null ? " reservationsList=" + reservationsList + "," : "") +
			"}";
	}

}