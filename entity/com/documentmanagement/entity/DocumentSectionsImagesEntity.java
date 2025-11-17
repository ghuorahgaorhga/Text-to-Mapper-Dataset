package com.documentmanagement.entity;

import java.io.Serializable;

public class DocumentSectionsImagesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int sectionId;

	private int imageId;

	public int getSectionId() {
		return sectionId;
	}

	public void setSectionId(int sectionId) {
		this.sectionId = sectionId;
	}

	public int getImageId() {
		return imageId;
	}

	public void setImageId(int imageId) {
		this.imageId = imageId;
	}

	@Override
	public String toString() {
		return "DocumentSectionsImagesEntity{" +
			(sectionId != 0 ? "sectionId=" + sectionId + "," : "") +
			(imageId != 0 ? "imageId=" + imageId + "," : "") +
			"}";
	}

}