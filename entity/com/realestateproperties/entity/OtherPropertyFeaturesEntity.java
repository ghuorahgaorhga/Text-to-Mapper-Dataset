package com.realestateproperties.entity;

import java.io.Serializable;

public class OtherPropertyFeaturesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int propertyId;

	private int featureId;

	private String propertyFeatureDescription;

	private PropertiesEntity propertiesEntity;

	private OtherAvailableFeaturesEntity otherAvailableFeaturesEntity;

	public int getPropertyId() {
		return propertyId;
	}

	public void setPropertyId(int propertyId) {
		this.propertyId = propertyId;
	}

	public int getFeatureId() {
		return featureId;
	}

	public void setFeatureId(int featureId) {
		this.featureId = featureId;
	}

	public String getPropertyFeatureDescription() {
		return propertyFeatureDescription;
	}

	public void setPropertyFeatureDescription(String propertyFeatureDescription) {
		this.propertyFeatureDescription = propertyFeatureDescription;
	}

	public PropertiesEntity getPropertiesEntity() {
		return propertiesEntity;
	}

	public void setPropertiesEntity(PropertiesEntity propertiesEntity) {
		this.propertiesEntity = propertiesEntity;
	}

	public OtherAvailableFeaturesEntity getOtherAvailableFeaturesEntity() {
		return otherAvailableFeaturesEntity;
	}

	public void setOtherAvailableFeaturesEntity(OtherAvailableFeaturesEntity otherAvailableFeaturesEntity) {
		this.otherAvailableFeaturesEntity = otherAvailableFeaturesEntity;
	}

	@Override
	public String toString() {
		return "OtherPropertyFeaturesEntity{" +
			(propertyId != 0 ? "propertyId=" + propertyId + "," : "") +
			(featureId != 0 ? "featureId=" + featureId + "," : "") +
			(propertyFeatureDescription != null ? " propertyFeatureDescription=" + propertyFeatureDescription + "," : "") +
			(propertiesEntity != null ? " propertiesEntity=" + propertiesEntity + "," : "") +
			(otherAvailableFeaturesEntity != null ? " otherAvailableFeaturesEntity=" + otherAvailableFeaturesEntity + "," : "") +
			"}";
	}

}