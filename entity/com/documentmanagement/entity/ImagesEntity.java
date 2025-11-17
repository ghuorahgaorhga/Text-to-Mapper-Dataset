package com.documentmanagement.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ImagesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int imageId;

	private String imageAltText;

	private String imageName;

	private String imageUrl;

	private ArrayList<DocumentSectionsEntity> documentSectionsList;

	public int getImageId() {
		return imageId;
	}

	public void setImageId(int imageId) {
		this.imageId = imageId;
	}

	public String getImageAltText() {
		return imageAltText;
	}

	public void setImageAltText(String imageAltText) {
		this.imageAltText = imageAltText;
	}

	public String getImageName() {
		return imageName;
	}

	public void setImageName(String imageName) {
		this.imageName = imageName;
	}

	public String getImageUrl() {
		return imageUrl;
	}

	public void setImageUrl(String imageUrl) {
		this.imageUrl = imageUrl;
	}

	public ArrayList<DocumentSectionsEntity> getDocumentSectionsList() {
		return documentSectionsList;
	}

	public void setDocumentSectionsList(ArrayList<DocumentSectionsEntity> documentSectionsList) {
		this.documentSectionsList = documentSectionsList;
	}

	@Override
	public String toString() {
		return "ImagesEntity{" +
			(imageId != 0 ? "imageId=" + imageId + "," : "") +
			(imageAltText != null ? " imageAltText=" + imageAltText + "," : "") +
			(imageName != null ? " imageName=" + imageName + "," : "") +
			(imageUrl != null ? " imageUrl=" + imageUrl + "," : "") +
			(documentSectionsList != null ? " documentSectionsList=" + documentSectionsList + "," : "") +
			"}";
	}

}