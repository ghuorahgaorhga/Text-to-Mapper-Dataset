package com.crethemepark.entity;

import java.io.Serializable;

public class HotelsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int hotelId;

	private String starRatingCode;

	private String petsAllowedYn;

	private Double priceRange;

	private String otherHotelDetails;

	private RefHotelStarRatingsEntity refHotelStarRatingsEntity;

	public int getHotelId() {
		return hotelId;
	}

	public void setHotelId(int hotelId) {
		this.hotelId = hotelId;
	}

	public String getStarRatingCode() {
		return starRatingCode;
	}

	public void setStarRatingCode(String starRatingCode) {
		this.starRatingCode = starRatingCode;
	}

	public String getPetsAllowedYn() {
		return petsAllowedYn;
	}

	public void setPetsAllowedYn(String petsAllowedYn) {
		this.petsAllowedYn = petsAllowedYn;
	}

	public Double getPriceRange() {
		return priceRange;
	}

	public void setPriceRange(Double priceRange) {
		this.priceRange = priceRange;
	}

	public String getOtherHotelDetails() {
		return otherHotelDetails;
	}

	public void setOtherHotelDetails(String otherHotelDetails) {
		this.otherHotelDetails = otherHotelDetails;
	}

	public RefHotelStarRatingsEntity getRefHotelStarRatingsEntity() {
		return refHotelStarRatingsEntity;
	}

	public void setRefHotelStarRatingsEntity(RefHotelStarRatingsEntity refHotelStarRatingsEntity) {
		this.refHotelStarRatingsEntity = refHotelStarRatingsEntity;
	}

	@Override
	public String toString() {
		return "HotelsEntity{" +
			(hotelId != 0 ? "hotelId=" + hotelId + "," : "") +
			(starRatingCode != null ? " starRatingCode=" + starRatingCode + "," : "") +
			(petsAllowedYn != null ? " petsAllowedYn=" + petsAllowedYn + "," : "") +
			(priceRange != null ? " priceRange=" + priceRange + "," : "") +
			(otherHotelDetails != null ? " otherHotelDetails=" + otherHotelDetails + "," : "") +
			(refHotelStarRatingsEntity != null ? " refHotelStarRatingsEntity=" + refHotelStarRatingsEntity + "," : "") +
			"}";
	}

}