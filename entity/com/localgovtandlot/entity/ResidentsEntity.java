package com.localgovtandlot.entity;

import java.io.Serializable;

public class ResidentsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int residentId;

	private int propertyId;

	private String dateMovedIn;

	private String dateMovedOut;

	private String otherDetails;

	private PropertiesEntity propertiesEntity;

	private ResidentsServicesEntity residentsServicesEntity;

	private CustomerEventsEntity customerEventsEntity;

	public int getResidentId() {
		return residentId;
	}

	public void setResidentId(int residentId) {
		this.residentId = residentId;
	}

	public int getPropertyId() {
		return propertyId;
	}

	public void setPropertyId(int propertyId) {
		this.propertyId = propertyId;
	}

	public String getDateMovedIn() {
		return dateMovedIn;
	}

	public void setDateMovedIn(String dateMovedIn) {
		this.dateMovedIn = dateMovedIn;
	}

	public String getDateMovedOut() {
		return dateMovedOut;
	}

	public void setDateMovedOut(String dateMovedOut) {
		this.dateMovedOut = dateMovedOut;
	}

	public String getOtherDetails() {
		return otherDetails;
	}

	public void setOtherDetails(String otherDetails) {
		this.otherDetails = otherDetails;
	}

	public PropertiesEntity getPropertiesEntity() {
		return propertiesEntity;
	}

	public void setPropertiesEntity(PropertiesEntity propertiesEntity) {
		this.propertiesEntity = propertiesEntity;
	}

	public ResidentsServicesEntity getResidentsServicesEntity() {
		return residentsServicesEntity;
	}

	public void setResidentsServicesEntity(ResidentsServicesEntity residentsServicesEntity) {
		this.residentsServicesEntity = residentsServicesEntity;
	}

	public CustomerEventsEntity getCustomerEventsEntity() {
		return customerEventsEntity;
	}

	public void setCustomerEventsEntity(CustomerEventsEntity customerEventsEntity) {
		this.customerEventsEntity = customerEventsEntity;
	}

	@Override
	public String toString() {
		return "ResidentsEntity{" +
			(residentId != 0 ? "residentId=" + residentId + "," : "") +
			(propertyId != 0 ? "propertyId=" + propertyId + "," : "") +
			(dateMovedIn != null ? " dateMovedIn=" + dateMovedIn + "," : "") +
			(dateMovedOut != null ? " dateMovedOut=" + dateMovedOut + "," : "") +
			(otherDetails != null ? " otherDetails=" + otherDetails + "," : "") +
			(propertiesEntity != null ? " propertiesEntity=" + propertiesEntity + "," : "") +
			(residentsServicesEntity != null ? " residentsServicesEntity=" + residentsServicesEntity + "," : "") +
			(customerEventsEntity != null ? " customerEventsEntity=" + customerEventsEntity + "," : "") +
			"}";
	}

}