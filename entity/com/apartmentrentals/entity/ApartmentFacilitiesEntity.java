package com.apartmentrentals.entity;

import java.io.Serializable;

public class ApartmentFacilitiesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int aptId;

	private String facilityCode;

	private ApartmentsEntity apartmentsEntity;

	public int getAptId() {
		return aptId;
	}

	public void setAptId(int aptId) {
		this.aptId = aptId;
	}

	public String getFacilityCode() {
		return facilityCode;
	}

	public void setFacilityCode(String facilityCode) {
		this.facilityCode = facilityCode;
	}

	public ApartmentsEntity getApartmentsEntity() {
		return apartmentsEntity;
	}

	public void setApartmentsEntity(ApartmentsEntity apartmentsEntity) {
		this.apartmentsEntity = apartmentsEntity;
	}

	@Override
	public String toString() {
		return "ApartmentFacilitiesEntity{" +
			(aptId != 0 ? "aptId=" + aptId + "," : "") +
			(facilityCode != null ? " facilityCode=" + facilityCode + "," : "") +
			(apartmentsEntity != null ? " apartmentsEntity=" + apartmentsEntity + "," : "") +
			"}";
	}

}