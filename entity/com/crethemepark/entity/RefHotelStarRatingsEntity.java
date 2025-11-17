package com.crethemepark.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class RefHotelStarRatingsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String starRatingCode;

	private String starRatingDescription;

	private ArrayList<HotelsEntity> hotelsList;

	public String getStarRatingCode() {
		return starRatingCode;
	}

	public void setStarRatingCode(String starRatingCode) {
		this.starRatingCode = starRatingCode;
	}

	public String getStarRatingDescription() {
		return starRatingDescription;
	}

	public void setStarRatingDescription(String starRatingDescription) {
		this.starRatingDescription = starRatingDescription;
	}

	public ArrayList<HotelsEntity> getHotelsList() {
		return hotelsList;
	}

	public void setHotelsList(ArrayList<HotelsEntity> hotelsList) {
		this.hotelsList = hotelsList;
	}

	@Override
	public String toString() {
		return "RefHotelStarRatingsEntity{" +
			(starRatingCode != null ? " starRatingCode=" + starRatingCode + "," : "") +
			(starRatingDescription != null ? " starRatingDescription=" + starRatingDescription + "," : "") +
			(hotelsList != null ? " hotelsList=" + hotelsList + "," : "") +
			"}";
	}

}