package com.localgovtandlot.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class OrganizationsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int organizationId;

	private int parentOrganizationId;

	private String organizationDetails;

	private ArrayList<ServicesEntity> servicesList;

	private ArrayList<ThingsEntity> thingsList;

	public int getOrganizationId() {
		return organizationId;
	}

	public void setOrganizationId(int organizationId) {
		this.organizationId = organizationId;
	}

	public int getParentOrganizationId() {
		return parentOrganizationId;
	}

	public void setParentOrganizationId(int parentOrganizationId) {
		this.parentOrganizationId = parentOrganizationId;
	}

	public String getOrganizationDetails() {
		return organizationDetails;
	}

	public void setOrganizationDetails(String organizationDetails) {
		this.organizationDetails = organizationDetails;
	}

	public ArrayList<ServicesEntity> getServicesList() {
		return servicesList;
	}

	public void setServicesList(ArrayList<ServicesEntity> servicesList) {
		this.servicesList = servicesList;
	}

	public ArrayList<ThingsEntity> getThingsList() {
		return thingsList;
	}

	public void setThingsList(ArrayList<ThingsEntity> thingsList) {
		this.thingsList = thingsList;
	}

	@Override
	public String toString() {
		return "OrganizationsEntity{" +
			(organizationId != 0 ? "organizationId=" + organizationId + "," : "") +
			(parentOrganizationId != 0 ? "parentOrganizationId=" + parentOrganizationId + "," : "") +
			(organizationDetails != null ? " organizationDetails=" + organizationDetails + "," : "") +
			(servicesList != null ? " servicesList=" + servicesList + "," : "") +
			(thingsList != null ? " thingsList=" + thingsList + "," : "") +
			"}";
	}

}