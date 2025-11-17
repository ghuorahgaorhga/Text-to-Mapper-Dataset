package com.localgovtandlot.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CustomerEventsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int customerEventId;

	private int customerId;

	private String dateMovedIn;

	private int propertyId;

	private int residentId;

	private int thingId;

	private ResidentsEntity residentsEntity;

	private CustomersEntity customersEntity;

	private ThingsEntity thingsEntity;

	private ArrayList<CustomerEventNotesEntity> customerEventNotesList;

	public int getCustomerEventId() {
		return customerEventId;
	}

	public void setCustomerEventId(int customerEventId) {
		this.customerEventId = customerEventId;
	}

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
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

	public int getResidentId() {
		return residentId;
	}

	public void setResidentId(int residentId) {
		this.residentId = residentId;
	}

	public int getThingId() {
		return thingId;
	}

	public void setThingId(int thingId) {
		this.thingId = thingId;
	}

	public ResidentsEntity getResidentsEntity() {
		return residentsEntity;
	}

	public void setResidentsEntity(ResidentsEntity residentsEntity) {
		this.residentsEntity = residentsEntity;
	}

	public CustomersEntity getCustomersEntity() {
		return customersEntity;
	}

	public void setCustomersEntity(CustomersEntity customersEntity) {
		this.customersEntity = customersEntity;
	}

	public ThingsEntity getThingsEntity() {
		return thingsEntity;
	}

	public void setThingsEntity(ThingsEntity thingsEntity) {
		this.thingsEntity = thingsEntity;
	}

	public ArrayList<CustomerEventNotesEntity> getCustomerEventNotesList() {
		return customerEventNotesList;
	}

	public void setCustomerEventNotesList(ArrayList<CustomerEventNotesEntity> customerEventNotesList) {
		this.customerEventNotesList = customerEventNotesList;
	}

	@Override
	public String toString() {
		return "CustomerEventsEntity{" +
			(customerEventId != 0 ? "customerEventId=" + customerEventId + "," : "") +
			(customerId != 0 ? "customerId=" + customerId + "," : "") +
			(dateMovedIn != null ? " dateMovedIn=" + dateMovedIn + "," : "") +
			(propertyId != 0 ? "propertyId=" + propertyId + "," : "") +
			(residentId != 0 ? "residentId=" + residentId + "," : "") +
			(thingId != 0 ? "thingId=" + thingId + "," : "") +
			(residentsEntity != null ? " residentsEntity=" + residentsEntity + "," : "") +
			(customersEntity != null ? " customersEntity=" + customersEntity + "," : "") +
			(thingsEntity != null ? " thingsEntity=" + thingsEntity + "," : "") +
			(customerEventNotesList != null ? " customerEventNotesList=" + customerEventNotesList + "," : "") +
			"}";
	}

}