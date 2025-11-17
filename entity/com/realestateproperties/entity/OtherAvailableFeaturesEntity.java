package com.realestateproperties.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class OtherAvailableFeaturesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int featureId;

	private String featureTypeCode;

	private String featureName;

	private String featureDescription;

	private RefFeatureTypesEntity refFeatureTypesEntity;

	private ArrayList<OtherPropertyFeaturesEntity> otherPropertyFeaturesList;

	public int getFeatureId() {
		return featureId;
	}

	public void setFeatureId(int featureId) {
		this.featureId = featureId;
	}

	public String getFeatureTypeCode() {
		return featureTypeCode;
	}

	public void setFeatureTypeCode(String featureTypeCode) {
		this.featureTypeCode = featureTypeCode;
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

	public RefFeatureTypesEntity getRefFeatureTypesEntity() {
		return refFeatureTypesEntity;
	}

	public void setRefFeatureTypesEntity(RefFeatureTypesEntity refFeatureTypesEntity) {
		this.refFeatureTypesEntity = refFeatureTypesEntity;
	}

	public ArrayList<OtherPropertyFeaturesEntity> getOtherPropertyFeaturesList() {
		return otherPropertyFeaturesList;
	}

	public void setOtherPropertyFeaturesList(ArrayList<OtherPropertyFeaturesEntity> otherPropertyFeaturesList) {
		this.otherPropertyFeaturesList = otherPropertyFeaturesList;
	}

	@Override
	public String toString() {
		return "OtherAvailableFeaturesEntity{" +
			(featureId != 0 ? "featureId=" + featureId + "," : "") +
			(featureTypeCode != null ? " featureTypeCode=" + featureTypeCode + "," : "") +
			(featureName != null ? " featureName=" + featureName + "," : "") +
			(featureDescription != null ? " featureDescription=" + featureDescription + "," : "") +
			(refFeatureTypesEntity != null ? " refFeatureTypesEntity=" + refFeatureTypesEntity + "," : "") +
			(otherPropertyFeaturesList != null ? " otherPropertyFeaturesList=" + otherPropertyFeaturesList + "," : "") +
			"}";
	}

}