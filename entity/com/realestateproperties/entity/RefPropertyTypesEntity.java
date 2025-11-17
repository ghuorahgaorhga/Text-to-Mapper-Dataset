package com.realestateproperties.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class RefPropertyTypesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String propertyTypeCode;

	private String propertyTypeDescription;

	private ArrayList<PropertiesEntity> propertiesList;

	public String getPropertyTypeCode() {
		return propertyTypeCode;
	}

	public void setPropertyTypeCode(String propertyTypeCode) {
		this.propertyTypeCode = propertyTypeCode;
	}

	public String getPropertyTypeDescription() {
		return propertyTypeDescription;
	}

	public void setPropertyTypeDescription(String propertyTypeDescription) {
		this.propertyTypeDescription = propertyTypeDescription;
	}

	public ArrayList<PropertiesEntity> getPropertiesList() {
		return propertiesList;
	}

	public void setPropertiesList(ArrayList<PropertiesEntity> propertiesList) {
		this.propertiesList = propertiesList;
	}

	@Override
	public String toString() {
		return "RefPropertyTypesEntity{" +
			(propertyTypeCode != null ? " propertyTypeCode=" + propertyTypeCode + "," : "") +
			(propertyTypeDescription != null ? " propertyTypeDescription=" + propertyTypeDescription + "," : "") +
			(propertiesList != null ? " propertiesList=" + propertiesList + "," : "") +
			"}";
	}

}