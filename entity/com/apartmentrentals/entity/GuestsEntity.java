package com.apartmentrentals.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class GuestsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int guestId;

	private String genderCode;

	private String guestFirstName;

	private String guestLastName;

	private String dateOfBirth;

	private ArrayList<ApartmentBookingsEntity> apartmentBookingsList;

	public int getGuestId() {
		return guestId;
	}

	public void setGuestId(int guestId) {
		this.guestId = guestId;
	}

	public String getGenderCode() {
		return genderCode;
	}

	public void setGenderCode(String genderCode) {
		this.genderCode = genderCode;
	}

	public String getGuestFirstName() {
		return guestFirstName;
	}

	public void setGuestFirstName(String guestFirstName) {
		this.guestFirstName = guestFirstName;
	}

	public String getGuestLastName() {
		return guestLastName;
	}

	public void setGuestLastName(String guestLastName) {
		this.guestLastName = guestLastName;
	}

	public String getDateOfBirth() {
		return dateOfBirth;
	}

	public void setDateOfBirth(String dateOfBirth) {
		this.dateOfBirth = dateOfBirth;
	}

	public ArrayList<ApartmentBookingsEntity> getApartmentBookingsList() {
		return apartmentBookingsList;
	}

	public void setApartmentBookingsList(ArrayList<ApartmentBookingsEntity> apartmentBookingsList) {
		this.apartmentBookingsList = apartmentBookingsList;
	}

	@Override
	public String toString() {
		return "GuestsEntity{" +
			(guestId != 0 ? "guestId=" + guestId + "," : "") +
			(genderCode != null ? " genderCode=" + genderCode + "," : "") +
			(guestFirstName != null ? " guestFirstName=" + guestFirstName + "," : "") +
			(guestLastName != null ? " guestLastName=" + guestLastName + "," : "") +
			(dateOfBirth != null ? " dateOfBirth=" + dateOfBirth + "," : "") +
			(apartmentBookingsList != null ? " apartmentBookingsList=" + apartmentBookingsList + "," : "") +
			"}";
	}

}