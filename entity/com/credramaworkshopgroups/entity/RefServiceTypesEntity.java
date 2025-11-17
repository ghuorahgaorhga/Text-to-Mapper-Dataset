package com.credramaworkshopgroups.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class RefServiceTypesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String serviceTypeCode;

	private String parentServiceTypeCode;

	private String serviceTypeDescription;

	private ArrayList<ServicesEntity> servicesList;

	public String getServiceTypeCode() {
		return serviceTypeCode;
	}

	public void setServiceTypeCode(String serviceTypeCode) {
		this.serviceTypeCode = serviceTypeCode;
	}

	public String getParentServiceTypeCode() {
		return parentServiceTypeCode;
	}

	public void setParentServiceTypeCode(String parentServiceTypeCode) {
		this.parentServiceTypeCode = parentServiceTypeCode;
	}

	public String getServiceTypeDescription() {
		return serviceTypeDescription;
	}

	public void setServiceTypeDescription(String serviceTypeDescription) {
		this.serviceTypeDescription = serviceTypeDescription;
	}

	public ArrayList<ServicesEntity> getServicesList() {
		return servicesList;
	}

	public void setServicesList(ArrayList<ServicesEntity> servicesList) {
		this.servicesList = servicesList;
	}

	@Override
	public String toString() {
		return "RefServiceTypesEntity{" +
			(serviceTypeCode != null ? " serviceTypeCode=" + serviceTypeCode + "," : "") +
			(parentServiceTypeCode != null ? " parentServiceTypeCode=" + parentServiceTypeCode + "," : "") +
			(serviceTypeDescription != null ? " serviceTypeDescription=" + serviceTypeDescription + "," : "") +
			(servicesList != null ? " servicesList=" + servicesList + "," : "") +
			"}";
	}

}