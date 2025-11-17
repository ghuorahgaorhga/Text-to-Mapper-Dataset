package com.crethemepark.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class RefAttractionTypesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String attractionTypeCode;

	private String attractionTypeDescription;

	private ArrayList<TouristAttractionsEntity> touristAttractionsList;

	public String getAttractionTypeCode() {
		return attractionTypeCode;
	}

	public void setAttractionTypeCode(String attractionTypeCode) {
		this.attractionTypeCode = attractionTypeCode;
	}

	public String getAttractionTypeDescription() {
		return attractionTypeDescription;
	}

	public void setAttractionTypeDescription(String attractionTypeDescription) {
		this.attractionTypeDescription = attractionTypeDescription;
	}

	public ArrayList<TouristAttractionsEntity> getTouristAttractionsList() {
		return touristAttractionsList;
	}

	public void setTouristAttractionsList(ArrayList<TouristAttractionsEntity> touristAttractionsList) {
		this.touristAttractionsList = touristAttractionsList;
	}

	@Override
	public String toString() {
		return "RefAttractionTypesEntity{" +
			(attractionTypeCode != null ? " attractionTypeCode=" + attractionTypeCode + "," : "") +
			(attractionTypeDescription != null ? " attractionTypeDescription=" + attractionTypeDescription + "," : "") +
			(touristAttractionsList != null ? " touristAttractionsList=" + touristAttractionsList + "," : "") +
			"}";
	}

}