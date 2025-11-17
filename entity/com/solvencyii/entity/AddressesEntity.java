package com.solvencyii.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class AddressesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int addressId;

	private String addressDetails;

	private ArrayList<EventsEntity> eventsList;

	public int getAddressId() {
		return addressId;
	}

	public void setAddressId(int addressId) {
		this.addressId = addressId;
	}

	public String getAddressDetails() {
		return addressDetails;
	}

	public void setAddressDetails(String addressDetails) {
		this.addressDetails = addressDetails;
	}

	public ArrayList<EventsEntity> getEventsList() {
		return eventsList;
	}

	public void setEventsList(ArrayList<EventsEntity> eventsList) {
		this.eventsList = eventsList;
	}

	@Override
	public String toString() {
		return "AddressesEntity{" +
			(addressId != 0 ? "addressId=" + addressId + "," : "") +
			(addressDetails != null ? " addressDetails=" + addressDetails + "," : "") +
			(eventsList != null ? " eventsList=" + eventsList + "," : "") +
			"}";
	}

}