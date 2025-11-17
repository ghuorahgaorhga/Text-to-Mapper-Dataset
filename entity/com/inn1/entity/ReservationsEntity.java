package com.inn1.entity;

import java.io.Serializable;

public class ReservationsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int code;

	private String room;

	private String checkIn;

	private String checkOut;

	private Double rate;

	private String lastName;

	private String firstName;

	private int adults;

	private int kids;

	private RoomsEntity roomsEntity;

	public int getCode() {
		return code;
	}

	public void setCode(int code) {
		this.code = code;
	}

	public String getRoom() {
		return room;
	}

	public void setRoom(String room) {
		this.room = room;
	}

	public String getCheckIn() {
		return checkIn;
	}

	public void setCheckIn(String checkIn) {
		this.checkIn = checkIn;
	}

	public String getCheckOut() {
		return checkOut;
	}

	public void setCheckOut(String checkOut) {
		this.checkOut = checkOut;
	}

	public Double getRate() {
		return rate;
	}

	public void setRate(Double rate) {
		this.rate = rate;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public int getAdults() {
		return adults;
	}

	public void setAdults(int adults) {
		this.adults = adults;
	}

	public int getKids() {
		return kids;
	}

	public void setKids(int kids) {
		this.kids = kids;
	}

	public RoomsEntity getRoomsEntity() {
		return roomsEntity;
	}

	public void setRoomsEntity(RoomsEntity roomsEntity) {
		this.roomsEntity = roomsEntity;
	}

	@Override
	public String toString() {
		return "ReservationsEntity{" +
			(code != 0 ? "code=" + code + "," : "") +
			(room != null ? " room=" + room + "," : "") +
			(checkIn != null ? " checkIn=" + checkIn + "," : "") +
			(checkOut != null ? " checkOut=" + checkOut + "," : "") +
			(rate != null ? " rate=" + rate + "," : "") +
			(lastName != null ? " lastName=" + lastName + "," : "") +
			(firstName != null ? " firstName=" + firstName + "," : "") +
			(adults != 0 ? "adults=" + adults + "," : "") +
			(kids != 0 ? "kids=" + kids + "," : "") +
			(roomsEntity != null ? " roomsEntity=" + roomsEntity + "," : "") +
			"}";
	}

}