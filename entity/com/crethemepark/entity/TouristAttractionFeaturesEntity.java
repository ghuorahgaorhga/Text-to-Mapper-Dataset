package com.crethemepark.entity;

import java.io.Serializable;

public class TouristAttractionFeaturesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int touristAttractionId;

	private int featureId;

	public int getTouristAttractionId() {
		return touristAttractionId;
	}

	public void setTouristAttractionId(int touristAttractionId) {
		this.touristAttractionId = touristAttractionId;
	}

	public int getFeatureId() {
		return featureId;
	}

	public void setFeatureId(int featureId) {
		this.featureId = featureId;
	}

	@Override
	public String toString() {
		return "TouristAttractionFeaturesEntity{" +
			(touristAttractionId != 0 ? "touristAttractionId=" + touristAttractionId + "," : "") +
			(featureId != 0 ? "featureId=" + featureId + "," : "") +
			"}";
	}

}