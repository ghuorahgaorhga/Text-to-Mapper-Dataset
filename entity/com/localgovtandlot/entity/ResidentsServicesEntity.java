package com.localgovtandlot.entity;

import java.io.Serializable;

public class ResidentsServicesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int residentId;

	private int serviceId;

	private String dateMovedIn;

	private int propertyId;

	private String dateRequested;

	private String dateProvided;

	private String otherDetails;

	private ResidentsEntity residentsEntity;

	private ServicesEntity servicesEntity;

	public int getResidentId() {
		return residentId;
	}

	public void setResidentId(int residentId) {
		this.residentId = residentId;
	}

	public int getServiceId() {
		return serviceId;
	}

	public void setServiceId(int serviceId) {
		this.serviceId = serviceId;
	}

	public String getDateMovedIn() {
		return dateMovedIn;
	}

	public void setDateMovedIn(String dateMovedIn) {
		this.dateMovedIn = dateMovedIn;
	}

	public int getPropertyId() {
		return propertyId;
	}

	public void setPropertyId(int propertyId) {
		this.propertyId = propertyId;
	}

	public String getDateRequested() {
		return dateRequested;
	}

	public void setDateRequested(String dateRequested) {
		this.dateRequested = dateRequested;
	}

	public String getDateProvided() {
		return dateProvided;
	}

	public void setDateProvided(String dateProvided) {
		this.dateProvided = dateProvided;
	}

	public String getOtherDetails() {
		return otherDetails;
	}

	public void setOtherDetails(String otherDetails) {
		this.otherDetails = otherDetails;
	}

	public ResidentsEntity getResidentsEntity() {
		return residentsEntity;
	}

	public void setResidentsEntity(ResidentsEntity residentsEntity) {
		this.residentsEntity = residentsEntity;
	}

	public ServicesEntity getServicesEntity() {
		return servicesEntity;
	}

	public void setServicesEntity(ServicesEntity servicesEntity) {
		this.servicesEntity = servicesEntity;
	}

	@Override
	public String toString() {
		return "ResidentsServicesEntity{" +
			(residentId != 0 ? "residentId=" + residentId + "," : "") +
			(serviceId != 0 ? "serviceId=" + serviceId + "," : "") +
			(dateMovedIn != null ? " dateMovedIn=" + dateMovedIn + "," : "") +
			(propertyId != 0 ? "propertyId=" + propertyId + "," : "") +
			(dateRequested != null ? " dateRequested=" + dateRequested + "," : "") +
			(dateProvided != null ? " dateProvided=" + dateProvided + "," : "") +
			(otherDetails != null ? " otherDetails=" + otherDetails + "," : "") +
			(residentsEntity != null ? " residentsEntity=" + residentsEntity + "," : "") +
			(servicesEntity != null ? " servicesEntity=" + servicesEntity + "," : "") +
			"}";
	}

}