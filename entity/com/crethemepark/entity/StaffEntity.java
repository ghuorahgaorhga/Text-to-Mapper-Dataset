package com.crethemepark.entity;

import java.io.Serializable;

public class StaffEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int staffId;

	private int touristAttractionId;

	private String name;

	private String otherDetails;

	private TouristAttractionsEntity touristAttractionsEntity;

	public int getStaffId() {
		return staffId;
	}

	public void setStaffId(int staffId) {
		this.staffId = staffId;
	}

	public int getTouristAttractionId() {
		return touristAttractionId;
	}

	public void setTouristAttractionId(int touristAttractionId) {
		this.touristAttractionId = touristAttractionId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getOtherDetails() {
		return otherDetails;
	}

	public void setOtherDetails(String otherDetails) {
		this.otherDetails = otherDetails;
	}

	public TouristAttractionsEntity getTouristAttractionsEntity() {
		return touristAttractionsEntity;
	}

	public void setTouristAttractionsEntity(TouristAttractionsEntity touristAttractionsEntity) {
		this.touristAttractionsEntity = touristAttractionsEntity;
	}

	@Override
	public String toString() {
		return "StaffEntity{" +
			(staffId != 0 ? "staffId=" + staffId + "," : "") +
			(touristAttractionId != 0 ? "touristAttractionId=" + touristAttractionId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(otherDetails != null ? " otherDetails=" + otherDetails + "," : "") +
			(touristAttractionsEntity != null ? " touristAttractionsEntity=" + touristAttractionsEntity + "," : "") +
			"}";
	}

}