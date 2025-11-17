package com.documentmanagement.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class DocumentSectionsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int sectionId;

	private String documentCode;

	private int sectionSequence;

	private String sectionCode;

	private String sectionTitle;

	private DocumentsEntity documentsEntity;

	private ArrayList<ImagesEntity> imagesList;

	public int getSectionId() {
		return sectionId;
	}

	public void setSectionId(int sectionId) {
		this.sectionId = sectionId;
	}

	public String getDocumentCode() {
		return documentCode;
	}

	public void setDocumentCode(String documentCode) {
		this.documentCode = documentCode;
	}

	public int getSectionSequence() {
		return sectionSequence;
	}

	public void setSectionSequence(int sectionSequence) {
		this.sectionSequence = sectionSequence;
	}

	public String getSectionCode() {
		return sectionCode;
	}

	public void setSectionCode(String sectionCode) {
		this.sectionCode = sectionCode;
	}

	public String getSectionTitle() {
		return sectionTitle;
	}

	public void setSectionTitle(String sectionTitle) {
		this.sectionTitle = sectionTitle;
	}

	public DocumentsEntity getDocumentsEntity() {
		return documentsEntity;
	}

	public void setDocumentsEntity(DocumentsEntity documentsEntity) {
		this.documentsEntity = documentsEntity;
	}

	public ArrayList<ImagesEntity> getImagesList() {
		return imagesList;
	}

	public void setImagesList(ArrayList<ImagesEntity> imagesList) {
		this.imagesList = imagesList;
	}

	@Override
	public String toString() {
		return "DocumentSectionsEntity{" +
			(sectionId != 0 ? "sectionId=" + sectionId + "," : "") +
			(documentCode != null ? " documentCode=" + documentCode + "," : "") +
			(sectionSequence != 0 ? "sectionSequence=" + sectionSequence + "," : "") +
			(sectionCode != null ? " sectionCode=" + sectionCode + "," : "") +
			(sectionTitle != null ? " sectionTitle=" + sectionTitle + "," : "") +
			(documentsEntity != null ? " documentsEntity=" + documentsEntity + "," : "") +
			(imagesList != null ? " imagesList=" + imagesList + "," : "") +
			"}";
	}

}