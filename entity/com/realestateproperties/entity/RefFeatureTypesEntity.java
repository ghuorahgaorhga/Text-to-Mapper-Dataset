package com.realestateproperties.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class RefFeatureTypesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String featureTypeCode;

	private String featureTypeName;

	private ArrayList<OtherAvailableFeaturesEntity> otherAvailableFeaturesList;

	public String getFeatureTypeCode() {
		return featureTypeCode;
	}

	public void setFeatureTypeCode(String featureTypeCode) {
		this.featureTypeCode = featureTypeCode;
	}

	public String getFeatureTypeName() {
		return featureTypeName;
	}

	public void setFeatureTypeName(String featureTypeName) {
		this.featureTypeName = featureTypeName;
	}

	public ArrayList<OtherAvailableFeaturesEntity> getOtherAvailableFeaturesList() {
		return otherAvailableFeaturesList;
	}

	public void setOtherAvailableFeaturesList(ArrayList<OtherAvailableFeaturesEntity> otherAvailableFeaturesList) {
		this.otherAvailableFeaturesList = otherAvailableFeaturesList;
	}

	@Override
	public String toString() {
		return "RefFeatureTypesEntity{" +
			(featureTypeCode != null ? " featureTypeCode=" + featureTypeCode + "," : "") +
			(featureTypeName != null ? " featureTypeName=" + featureTypeName + "," : "") +
			(otherAvailableFeaturesList != null ? " otherAvailableFeaturesList=" + otherAvailableFeaturesList + "," : "") +
			"}";
	}

}