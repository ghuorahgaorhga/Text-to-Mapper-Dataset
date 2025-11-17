package com.apartmentrentals.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ApartmentBookingsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int aptBookingId;

	private int aptId;

	private int guestId;

	private String bookingStatusCode;

	private String bookingStartDate;

	private String bookingEndDate;

	private GuestsEntity guestsEntity;

	private ApartmentsEntity apartmentsEntity;

	private ArrayList<ViewUnitStatusEntity> viewUnitStatusList;

	public int getAptBookingId() {
		return aptBookingId;
	}

	public void setAptBookingId(int aptBookingId) {
		this.aptBookingId = aptBookingId;
	}

	public int getAptId() {
		return aptId;
	}

	public void setAptId(int aptId) {
		this.aptId = aptId;
	}

	public int getGuestId() {
		return guestId;
	}

	public void setGuestId(int guestId) {
		this.guestId = guestId;
	}

	public String getBookingStatusCode() {
		return bookingStatusCode;
	}

	public void setBookingStatusCode(String bookingStatusCode) {
		this.bookingStatusCode = bookingStatusCode;
	}

	public String getBookingStartDate() {
		return bookingStartDate;
	}

	public void setBookingStartDate(String bookingStartDate) {
		this.bookingStartDate = bookingStartDate;
	}

	public String getBookingEndDate() {
		return bookingEndDate;
	}

	public void setBookingEndDate(String bookingEndDate) {
		this.bookingEndDate = bookingEndDate;
	}

	public GuestsEntity getGuestsEntity() {
		return guestsEntity;
	}

	public void setGuestsEntity(GuestsEntity guestsEntity) {
		this.guestsEntity = guestsEntity;
	}

	public ApartmentsEntity getApartmentsEntity() {
		return apartmentsEntity;
	}

	public void setApartmentsEntity(ApartmentsEntity apartmentsEntity) {
		this.apartmentsEntity = apartmentsEntity;
	}

	public ArrayList<ViewUnitStatusEntity> getViewUnitStatusList() {
		return viewUnitStatusList;
	}

	public void setViewUnitStatusList(ArrayList<ViewUnitStatusEntity> viewUnitStatusList) {
		this.viewUnitStatusList = viewUnitStatusList;
	}

	@Override
	public String toString() {
		return "ApartmentBookingsEntity{" +
			(aptBookingId != 0 ? "aptBookingId=" + aptBookingId + "," : "") +
			(aptId != 0 ? "aptId=" + aptId + "," : "") +
			(guestId != 0 ? "guestId=" + guestId + "," : "") +
			(bookingStatusCode != null ? " bookingStatusCode=" + bookingStatusCode + "," : "") +
			(bookingStartDate != null ? " bookingStartDate=" + bookingStartDate + "," : "") +
			(bookingEndDate != null ? " bookingEndDate=" + bookingEndDate + "," : "") +
			(guestsEntity != null ? " guestsEntity=" + guestsEntity + "," : "") +
			(apartmentsEntity != null ? " apartmentsEntity=" + apartmentsEntity + "," : "") +
			(viewUnitStatusList != null ? " viewUnitStatusList=" + viewUnitStatusList + "," : "") +
			"}";
	}

}