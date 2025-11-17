package com.trackinggrantsforresearch.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class DocumentTypesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String documentTypeCode;

	private String documentDescription;

	private ArrayList<DocumentsEntity> documentsList;

	public String getDocumentTypeCode() {
		return documentTypeCode;
	}

	public void setDocumentTypeCode(String documentTypeCode) {
		this.documentTypeCode = documentTypeCode;
	}

	public String getDocumentDescription() {
		return documentDescription;
	}

	public void setDocumentDescription(String documentDescription) {
		this.documentDescription = documentDescription;
	}

	public ArrayList<DocumentsEntity> getDocumentsList() {
		return documentsList;
	}

	public void setDocumentsList(ArrayList<DocumentsEntity> documentsList) {
		this.documentsList = documentsList;
	}

	@Override
	public String toString() {
		return "DocumentTypesEntity{" +
			(documentTypeCode != null ? " documentTypeCode=" + documentTypeCode + "," : "") +
			(documentDescription != null ? " documentDescription=" + documentDescription + "," : "") +
			(documentsList != null ? " documentsList=" + documentsList + "," : "") +
			"}";
	}

}