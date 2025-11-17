package com.apartmentrentals.entity;

import java.io.Serializable;

public class ViewUnitStatusEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int aptId;

	private int aptBookingId;

	private String statusDate;

	private boolean availableYn;

	private ApartmentBookingsEntity apartmentBookingsEntity;

	private ApartmentsEntity apartmentsEntity;

	public int getAptId() {
		return aptId;
	}

	public void setAptId(int aptId) {
		this.aptId = aptId;
	}

	public int getAptBookingId() {
		return aptBookingId;
	}

	public void setAptBookingId(int aptBookingId) {
		this.aptBookingId = aptBookingId;
	}

	public String getStatusDate() {
		return statusDate;
	}

	public void setStatusDate(String statusDate) {
		this.statusDate = statusDate;
	}

	public boolean getAvailableYn() {
		return availableYn;
	}

	public void setAvailableYn(boolean availableYn) {
		this.availableYn = availableYn;
	}

	public ApartmentBookingsEntity getApartmentBookingsEntity() {
		return apartmentBookingsEntity;
	}

	public void setApartmentBookingsEntity(ApartmentBookingsEntity apartmentBookingsEntity) {
		this.apartmentBookingsEntity = apartmentBookingsEntity;
	}

	public ApartmentsEntity getApartmentsEntity() {
		return apartmentsEntity;
	}

	public void setApartmentsEntity(ApartmentsEntity apartmentsEntity) {
		this.apartmentsEntity = apartmentsEntity;
	}

	@Override
	public String toString() {
		return "ViewUnitStatusEntity{" +
			(aptId != 0 ? "aptId=" + aptId + "," : "") +
			(aptBookingId != 0 ? "aptBookingId=" + aptBookingId + "," : "") +
			(statusDate != null ? " statusDate=" + statusDate + "," : "") +
			(availableYn != false ? "availableYn=" + availableYn + "," : "") +
			(apartmentBookingsEntity != null ? " apartmentBookingsEntity=" + apartmentBookingsEntity + "," : "") +
			(apartmentsEntity != null ? " apartmentsEntity=" + apartmentsEntity + "," : "") +
			"}";
	}

}