package com.crethemepark.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class LocationsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int locationId;

	private String locationName;

	private String address;

	private String otherDetails;

	private ArrayList<TouristAttractionsEntity> touristAttractionsList;

	public int getLocationId() {
		return locationId;
	}

	public void setLocationId(int locationId) {
		this.locationId = locationId;
	}

	public String getLocationName() {
		return locationName;
	}

	public void setLocationName(String locationName) {
		this.locationName = locationName;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getOtherDetails() {
		return otherDetails;
	}

	public void setOtherDetails(String otherDetails) {
		this.otherDetails = otherDetails;
	}

	public ArrayList<TouristAttractionsEntity> getTouristAttractionsList() {
		return touristAttractionsList;
	}

	public void setTouristAttractionsList(ArrayList<TouristAttractionsEntity> touristAttractionsList) {
		this.touristAttractionsList = touristAttractionsList;
	}

	@Override
	public String toString() {
		return "LocationsEntity{" +
			(locationId != 0 ? "locationId=" + locationId + "," : "") +
			(locationName != null ? " locationName=" + locationName + "," : "") +
			(address != null ? " address=" + address + "," : "") +
			(otherDetails != null ? " otherDetails=" + otherDetails + "," : "") +
			(touristAttractionsList != null ? " touristAttractionsList=" + touristAttractionsList + "," : "") +
			"}";
	}

}