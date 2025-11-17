package com.realestaterentals.entity;

import java.io.Serializable;

public class PropertyFeaturesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int propertyId;

	private int featureId;

	private String featureValue;

	private String propertyFeatureDescription;

	private PropertiesEntity propertiesEntity;

	private FeaturesEntity featuresEntity;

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

	public String getFeatureValue() {
		return featureValue;
	}

	public void setFeatureValue(String featureValue) {
		this.featureValue = featureValue;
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

	public FeaturesEntity getFeaturesEntity() {
		return featuresEntity;
	}

	public void setFeaturesEntity(FeaturesEntity featuresEntity) {
		this.featuresEntity = featuresEntity;
	}

	@Override
	public String toString() {
		return "PropertyFeaturesEntity{" +
			(propertyId != 0 ? "propertyId=" + propertyId + "," : "") +
			(featureId != 0 ? "featureId=" + featureId + "," : "") +
			(featureValue != null ? " featureValue=" + featureValue + "," : "") +
			(propertyFeatureDescription != null ? " propertyFeatureDescription=" + propertyFeatureDescription + "," : "") +
			(propertiesEntity != null ? " propertiesEntity=" + propertiesEntity + "," : "") +
			(featuresEntity != null ? " featuresEntity=" + featuresEntity + "," : "") +
			"}";
	}

}