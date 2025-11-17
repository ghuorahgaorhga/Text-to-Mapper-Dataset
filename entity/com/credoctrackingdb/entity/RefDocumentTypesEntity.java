package com.credoctrackingdb.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class RefDocumentTypesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String documentTypeCode;

	private String documentTypeName;

	private String documentTypeDescription;

	private ArrayList<AllDocumentsEntity> allDocumentsList;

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

	public ArrayList<AllDocumentsEntity> getAllDocumentsList() {
		return allDocumentsList;
	}

	public void setAllDocumentsList(ArrayList<AllDocumentsEntity> allDocumentsList) {
		this.allDocumentsList = allDocumentsList;
	}

	@Override
	public String toString() {
		return "RefDocumentTypesEntity{" +
			(documentTypeCode != null ? " documentTypeCode=" + documentTypeCode + "," : "") +
			(documentTypeName != null ? " documentTypeName=" + documentTypeName + "," : "") +
			(documentTypeDescription != null ? " documentTypeDescription=" + documentTypeDescription + "," : "") +
			(allDocumentsList != null ? " allDocumentsList=" + allDocumentsList + "," : "") +
			"}";
	}

}