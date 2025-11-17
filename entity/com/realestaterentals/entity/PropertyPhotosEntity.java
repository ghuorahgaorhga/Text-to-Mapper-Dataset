package com.realestaterentals.entity;

import java.io.Serializable;

public class PropertyPhotosEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int propertyId;

	private int photoSeq;

	private String photoTitle;

	private String photoDescription;

	private String photoFilename;

	private PropertiesEntity propertiesEntity;

	public int getPropertyId() {
		return propertyId;
	}

	public void setPropertyId(int propertyId) {
		this.propertyId = propertyId;
	}

	public int getPhotoSeq() {
		return photoSeq;
	}

	public void setPhotoSeq(int photoSeq) {
		this.photoSeq = photoSeq;
	}

	public String getPhotoTitle() {
		return photoTitle;
	}

	public void setPhotoTitle(String photoTitle) {
		this.photoTitle = photoTitle;
	}

	public String getPhotoDescription() {
		return photoDescription;
	}

	public void setPhotoDescription(String photoDescription) {
		this.photoDescription = photoDescription;
	}

	public String getPhotoFilename() {
		return photoFilename;
	}

	public void setPhotoFilename(String photoFilename) {
		this.photoFilename = photoFilename;
	}

	public PropertiesEntity getPropertiesEntity() {
		return propertiesEntity;
	}

	public void setPropertiesEntity(PropertiesEntity propertiesEntity) {
		this.propertiesEntity = propertiesEntity;
	}

	@Override
	public String toString() {
		return "PropertyPhotosEntity{" +
			(propertyId != 0 ? "propertyId=" + propertyId + "," : "") +
			(photoSeq != 0 ? "photoSeq=" + photoSeq + "," : "") +
			(photoTitle != null ? " photoTitle=" + photoTitle + "," : "") +
			(photoDescription != null ? " photoDescription=" + photoDescription + "," : "") +
			(photoFilename != null ? " photoFilename=" + photoFilename + "," : "") +
			(propertiesEntity != null ? " propertiesEntity=" + propertiesEntity + "," : "") +
			"}";
	}

}