package com.localgovtandlot.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ThingsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int thingId;

	private int organizationId;

	private String typeOfThingCode;

	private String serviceTypeCode;

	private String serviceDetails;

	private OrganizationsEntity organizationsEntity;

	private ArrayList<CustomerEventsEntity> customerEventsList;

	private ArrayList<TimedStatusOfThingsEntity> timedStatusOfThingsList;

	private ArrayList<TimedLocationsOfThingsEntity> timedLocationsOfThingsList;

	public int getThingId() {
		return thingId;
	}

	public void setThingId(int thingId) {
		this.thingId = thingId;
	}

	public int getOrganizationId() {
		return organizationId;
	}

	public void setOrganizationId(int organizationId) {
		this.organizationId = organizationId;
	}

	public String getTypeOfThingCode() {
		return typeOfThingCode;
	}

	public void setTypeOfThingCode(String typeOfThingCode) {
		this.typeOfThingCode = typeOfThingCode;
	}

	public String getServiceTypeCode() {
		return serviceTypeCode;
	}

	public void setServiceTypeCode(String serviceTypeCode) {
		this.serviceTypeCode = serviceTypeCode;
	}

	public String getServiceDetails() {
		return serviceDetails;
	}

	public void setServiceDetails(String serviceDetails) {
		this.serviceDetails = serviceDetails;
	}

	public OrganizationsEntity getOrganizationsEntity() {
		return organizationsEntity;
	}

	public void setOrganizationsEntity(OrganizationsEntity organizationsEntity) {
		this.organizationsEntity = organizationsEntity;
	}

	public ArrayList<CustomerEventsEntity> getCustomerEventsList() {
		return customerEventsList;
	}

	public void setCustomerEventsList(ArrayList<CustomerEventsEntity> customerEventsList) {
		this.customerEventsList = customerEventsList;
	}

	public ArrayList<TimedStatusOfThingsEntity> getTimedStatusOfThingsList() {
		return timedStatusOfThingsList;
	}

	public void setTimedStatusOfThingsList(ArrayList<TimedStatusOfThingsEntity> timedStatusOfThingsList) {
		this.timedStatusOfThingsList = timedStatusOfThingsList;
	}

	public ArrayList<TimedLocationsOfThingsEntity> getTimedLocationsOfThingsList() {
		return timedLocationsOfThingsList;
	}

	public void setTimedLocationsOfThingsList(ArrayList<TimedLocationsOfThingsEntity> timedLocationsOfThingsList) {
		this.timedLocationsOfThingsList = timedLocationsOfThingsList;
	}

	@Override
	public String toString() {
		return "ThingsEntity{" +
			(thingId != 0 ? "thingId=" + thingId + "," : "") +
			(organizationId != 0 ? "organizationId=" + organizationId + "," : "") +
			(typeOfThingCode != null ? " typeOfThingCode=" + typeOfThingCode + "," : "") +
			(serviceTypeCode != null ? " serviceTypeCode=" + serviceTypeCode + "," : "") +
			(serviceDetails != null ? " serviceDetails=" + serviceDetails + "," : "") +
			(organizationsEntity != null ? " organizationsEntity=" + organizationsEntity + "," : "") +
			(customerEventsList != null ? " customerEventsList=" + customerEventsList + "," : "") +
			(timedStatusOfThingsList != null ? " timedStatusOfThingsList=" + timedStatusOfThingsList + "," : "") +
			(timedLocationsOfThingsList != null ? " timedLocationsOfThingsList=" + timedLocationsOfThingsList + "," : "") +
			"}";
	}

}