package com.localgovtandlot.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class PropertiesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int propertyId;

	private String propertyTypeCode;

	private String propertyAddress;

	private String otherDetails;

	private ArrayList<ResidentsEntity> residentsList;

	public int getPropertyId() {
		return propertyId;
	}

	public void setPropertyId(int propertyId) {
		this.propertyId = propertyId;
	}

	public String getPropertyTypeCode() {
		return propertyTypeCode;
	}

	public void setPropertyTypeCode(String propertyTypeCode) {
		this.propertyTypeCode = propertyTypeCode;
	}

	public String getPropertyAddress() {
		return propertyAddress;
	}

	public void setPropertyAddress(String propertyAddress) {
		this.propertyAddress = propertyAddress;
	}

	public String getOtherDetails() {
		return otherDetails;
	}

	public void setOtherDetails(String otherDetails) {
		this.otherDetails = otherDetails;
	}

	public ArrayList<ResidentsEntity> getResidentsList() {
		return residentsList;
	}

	public void setResidentsList(ArrayList<ResidentsEntity> residentsList) {
		this.residentsList = residentsList;
	}

	@Override
	public String toString() {
		return "PropertiesEntity{" +
			(propertyId != 0 ? "propertyId=" + propertyId + "," : "") +
			(propertyTypeCode != null ? " propertyTypeCode=" + propertyTypeCode + "," : "") +
			(propertyAddress != null ? " propertyAddress=" + propertyAddress + "," : "") +
			(otherDetails != null ? " otherDetails=" + otherDetails + "," : "") +
			(residentsList != null ? " residentsList=" + residentsList + "," : "") +
			"}";
	}

}