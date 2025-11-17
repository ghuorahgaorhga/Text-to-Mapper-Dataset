package com.credoccontrolsystems.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class RefDocumentStatusEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String documentStatusCode;

	private String documentStatusDescription;

	private ArrayList<DocumentsEntity> documentsList;

	public String getDocumentStatusCode() {
		return documentStatusCode;
	}

	public void setDocumentStatusCode(String documentStatusCode) {
		this.documentStatusCode = documentStatusCode;
	}

	public String getDocumentStatusDescription() {
		return documentStatusDescription;
	}

	public void setDocumentStatusDescription(String documentStatusDescription) {
		this.documentStatusDescription = documentStatusDescription;
	}

	public ArrayList<DocumentsEntity> getDocumentsList() {
		return documentsList;
	}

	public void setDocumentsList(ArrayList<DocumentsEntity> documentsList) {
		this.documentsList = documentsList;
	}

	@Override
	public String toString() {
		return "RefDocumentStatusEntity{" +
			(documentStatusCode != null ? " documentStatusCode=" + documentStatusCode + "," : "") +
			(documentStatusDescription != null ? " documentStatusDescription=" + documentStatusDescription + "," : "") +
			(documentsList != null ? " documentsList=" + documentsList + "," : "") +
			"}";
	}

}