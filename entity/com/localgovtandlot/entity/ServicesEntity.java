package com.localgovtandlot.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ServicesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int serviceId;

	private int organizationId;

	private String serviceTypeCode;

	private String serviceDetails;

	private OrganizationsEntity organizationsEntity;

	private ArrayList<ResidentsServicesEntity> residentsServicesList;

	public int getServiceId() {
		return serviceId;
	}

	public void setServiceId(int serviceId) {
		this.serviceId = serviceId;
	}

	public int getOrganizationId() {
		return organizationId;
	}

	public void setOrganizationId(int organizationId) {
		this.organizationId = organizationId;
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

	public ArrayList<ResidentsServicesEntity> getResidentsServicesList() {
		return residentsServicesList;
	}

	public void setResidentsServicesList(ArrayList<ResidentsServicesEntity> residentsServicesList) {
		this.residentsServicesList = residentsServicesList;
	}

	@Override
	public String toString() {
		return "ServicesEntity{" +
			(serviceId != 0 ? "serviceId=" + serviceId + "," : "") +
			(organizationId != 0 ? "organizationId=" + organizationId + "," : "") +
			(serviceTypeCode != null ? " serviceTypeCode=" + serviceTypeCode + "," : "") +
			(serviceDetails != null ? " serviceDetails=" + serviceDetails + "," : "") +
			(organizationsEntity != null ? " organizationsEntity=" + organizationsEntity + "," : "") +
			(residentsServicesList != null ? " residentsServicesList=" + residentsServicesList + "," : "") +
			"}";
	}

}