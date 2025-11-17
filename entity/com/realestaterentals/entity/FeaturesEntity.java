package com.realestaterentals.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class FeaturesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int featureId;

	private String featureName;

	private String featureDescription;

	private ArrayList<PropertyFeaturesEntity> propertyFeaturesList;

	public int getFeatureId() {
		return featureId;
	}

	public void setFeatureId(int featureId) {
		this.featureId = featureId;
	}

	public String getFeatureName() {
		return featureName;
	}

	public void setFeatureName(String featureName) {
		this.featureName = featureName;
	}

	public String getFeatureDescription() {
		return featureDescription;
	}

	public void setFeatureDescription(String featureDescription) {
		this.featureDescription = featureDescription;
	}

	public ArrayList<PropertyFeaturesEntity> getPropertyFeaturesList() {
		return propertyFeaturesList;
	}

	public void setPropertyFeaturesList(ArrayList<PropertyFeaturesEntity> propertyFeaturesList) {
		this.propertyFeaturesList = propertyFeaturesList;
	}

	@Override
	public String toString() {
		return "FeaturesEntity{" +
			(featureId != 0 ? "featureId=" + featureId + "," : "") +
			(featureName != null ? " featureName=" + featureName + "," : "") +
			(featureDescription != null ? " featureDescription=" + featureDescription + "," : "") +
			(propertyFeaturesList != null ? " propertyFeaturesList=" + propertyFeaturesList + "," : "") +
			"}";
	}

}