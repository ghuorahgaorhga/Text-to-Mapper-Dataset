package com.crethemepark.entity;

import java.io.Serializable;

public class RoyalFamilyEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int royalFamilyId;

	private String royalFamilyDetails;

	private TouristAttractionsEntity touristAttractionsEntity;

	public int getRoyalFamilyId() {
		return royalFamilyId;
	}

	public void setRoyalFamilyId(int royalFamilyId) {
		this.royalFamilyId = royalFamilyId;
	}

	public String getRoyalFamilyDetails() {
		return royalFamilyDetails;
	}

	public void setRoyalFamilyDetails(String royalFamilyDetails) {
		this.royalFamilyDetails = royalFamilyDetails;
	}

	public TouristAttractionsEntity getTouristAttractionsEntity() {
		return touristAttractionsEntity;
	}

	public void setTouristAttractionsEntity(TouristAttractionsEntity touristAttractionsEntity) {
		this.touristAttractionsEntity = touristAttractionsEntity;
	}

	@Override
	public String toString() {
		return "RoyalFamilyEntity{" +
			(royalFamilyId != 0 ? "royalFamilyId=" + royalFamilyId + "," : "") +
			(royalFamilyDetails != null ? " royalFamilyDetails=" + royalFamilyDetails + "," : "") +
			(touristAttractionsEntity != null ? " touristAttractionsEntity=" + touristAttractionsEntity + "," : "") +
			"}";
	}

}