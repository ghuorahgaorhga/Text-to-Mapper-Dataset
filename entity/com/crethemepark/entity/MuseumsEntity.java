package com.crethemepark.entity;

import java.io.Serializable;

public class MuseumsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int museumId;

	private String museumDetails;

	private TouristAttractionsEntity touristAttractionsEntity;

	public int getMuseumId() {
		return museumId;
	}

	public void setMuseumId(int museumId) {
		this.museumId = museumId;
	}

	public String getMuseumDetails() {
		return museumDetails;
	}

	public void setMuseumDetails(String museumDetails) {
		this.museumDetails = museumDetails;
	}

	public TouristAttractionsEntity getTouristAttractionsEntity() {
		return touristAttractionsEntity;
	}

	public void setTouristAttractionsEntity(TouristAttractionsEntity touristAttractionsEntity) {
		this.touristAttractionsEntity = touristAttractionsEntity;
	}

	@Override
	public String toString() {
		return "MuseumsEntity{" +
			(museumId != 0 ? "museumId=" + museumId + "," : "") +
			(museumDetails != null ? " museumDetails=" + museumDetails + "," : "") +
			(touristAttractionsEntity != null ? " touristAttractionsEntity=" + touristAttractionsEntity + "," : "") +
			"}";
	}

}