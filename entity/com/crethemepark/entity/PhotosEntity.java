package com.crethemepark.entity;

import java.io.Serializable;

public class PhotosEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int photoId;

	private int touristAttractionId;

	private String name;

	private String description;

	private String filename;

	private String otherDetails;

	private TouristAttractionsEntity touristAttractionsEntity;

	public int getPhotoId() {
		return photoId;
	}

	public void setPhotoId(int photoId) {
		this.photoId = photoId;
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

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getFilename() {
		return filename;
	}

	public void setFilename(String filename) {
		this.filename = filename;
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
		return "PhotosEntity{" +
			(photoId != 0 ? "photoId=" + photoId + "," : "") +
			(touristAttractionId != 0 ? "touristAttractionId=" + touristAttractionId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(description != null ? " description=" + description + "," : "") +
			(filename != null ? " filename=" + filename + "," : "") +
			(otherDetails != null ? " otherDetails=" + otherDetails + "," : "") +
			(touristAttractionsEntity != null ? " touristAttractionsEntity=" + touristAttractionsEntity + "," : "") +
			"}";
	}

}