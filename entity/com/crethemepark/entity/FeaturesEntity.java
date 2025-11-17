package com.crethemepark.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class FeaturesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int featureId;

	private String featureDetails;

	private ArrayList<TouristAttractionsEntity> touristAttractionsList;

	public int getFeatureId() {
		return featureId;
	}

	public void setFeatureId(int featureId) {
		this.featureId = featureId;
	}

	public String getFeatureDetails() {
		return featureDetails;
	}

	public void setFeatureDetails(String featureDetails) {
		this.featureDetails = featureDetails;
	}

	public ArrayList<TouristAttractionsEntity> getTouristAttractionsList() {
		return touristAttractionsList;
	}

	public void setTouristAttractionsList(ArrayList<TouristAttractionsEntity> touristAttractionsList) {
		this.touristAttractionsList = touristAttractionsList;
	}

	@Override
	public String toString() {
		return "FeaturesEntity{" +
			(featureId != 0 ? "featureId=" + featureId + "," : "") +
			(featureDetails != null ? " featureDetails=" + featureDetails + "," : "") +
			(touristAttractionsList != null ? " touristAttractionsList=" + touristAttractionsList + "," : "") +
			"}";
	}

}