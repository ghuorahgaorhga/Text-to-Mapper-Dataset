package com.credocsandepenses.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class RefDocumentTypesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String documentTypeCode;

	private String documentTypeName;

	private String documentTypeDescription;

	private ArrayList<DocumentsEntity> documentsList;

	public String getDocumentTypeCode() {
		return documentTypeCode;
	}

	public void setDocumentTypeCode(String documentTypeCode) {
		this.documentTypeCode = documentTypeCode;
	}

	public String getDocumentTypeName() {
		return documentTypeName;
	}

	public void setDocumentTypeName(String documentTypeName) {
		this.documentTypeName = documentTypeName;
	}

	public String getDocumentTypeDescription() {
		return documentTypeDescription;
	}

	public void setDocumentTypeDescription(String documentTypeDescription) {
		this.documentTypeDescription = documentTypeDescription;
	}

	public ArrayList<DocumentsEntity> getDocumentsList() {
		return documentsList;
	}

	public void setDocumentsList(ArrayList<DocumentsEntity> documentsList) {
		this.documentsList = documentsList;
	}

	@Override
	public String toString() {
		return "RefDocumentTypesEntity{" +
			(documentTypeCode != null ? " documentTypeCode=" + documentTypeCode + "," : "") +
			(documentTypeName != null ? " documentTypeName=" + documentTypeName + "," : "") +
			(documentTypeDescription != null ? " documentTypeDescription=" + documentTypeDescription + "," : "") +
			(documentsList != null ? " documentsList=" + documentsList + "," : "") +
			"}";
	}

}