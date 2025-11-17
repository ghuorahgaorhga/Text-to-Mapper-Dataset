package com.localgovtandlot.entity;

import java.io.Serializable;

public class CustomerEventNotesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int customerEventNoteId;

	private int customerEventId;

	private String serviceTypeCode;

	private int residentId;

	private int propertyId;

	private String dateMovedIn;

	private CustomerEventsEntity customerEventsEntity;

	public int getCustomerEventNoteId() {
		return customerEventNoteId;
	}

	public void setCustomerEventNoteId(int customerEventNoteId) {
		this.customerEventNoteId = customerEventNoteId;
	}

	public int getCustomerEventId() {
		return customerEventId;
	}

	public void setCustomerEventId(int customerEventId) {
		this.customerEventId = customerEventId;
	}

	public String getServiceTypeCode() {
		return serviceTypeCode;
	}

	public void setServiceTypeCode(String serviceTypeCode) {
		this.serviceTypeCode = serviceTypeCode;
	}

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

	public CustomerEventsEntity getCustomerEventsEntity() {
		return customerEventsEntity;
	}

	public void setCustomerEventsEntity(CustomerEventsEntity customerEventsEntity) {
		this.customerEventsEntity = customerEventsEntity;
	}

	@Override
	public String toString() {
		return "CustomerEventNotesEntity{" +
			(customerEventNoteId != 0 ? "customerEventNoteId=" + customerEventNoteId + "," : "") +
			(customerEventId != 0 ? "customerEventId=" + customerEventId + "," : "") +
			(serviceTypeCode != null ? " serviceTypeCode=" + serviceTypeCode + "," : "") +
			(residentId != 0 ? "residentId=" + residentId + "," : "") +
			(propertyId != 0 ? "propertyId=" + propertyId + "," : "") +
			(dateMovedIn != null ? " dateMovedIn=" + dateMovedIn + "," : "") +
			(customerEventsEntity != null ? " customerEventsEntity=" + customerEventsEntity + "," : "") +
			"}";
	}

}