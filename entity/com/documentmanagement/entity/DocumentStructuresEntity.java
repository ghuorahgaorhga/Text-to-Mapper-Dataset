package com.documentmanagement.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class DocumentStructuresEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String documentStructureCode;

	private String parentDocumentStructureCode;

	private String documentStructureDescription;

	private ArrayList<DocumentsEntity> documentsList;

	public String getDocumentStructureCode() {
		return documentStructureCode;
	}

	public void setDocumentStructureCode(String documentStructureCode) {
		this.documentStructureCode = documentStructureCode;
	}

	public String getParentDocumentStructureCode() {
		return parentDocumentStructureCode;
	}

	public void setParentDocumentStructureCode(String parentDocumentStructureCode) {
		this.parentDocumentStructureCode = parentDocumentStructureCode;
	}

	public String getDocumentStructureDescription() {
		return documentStructureDescription;
	}

	public void setDocumentStructureDescription(String documentStructureDescription) {
		this.documentStructureDescription = documentStructureDescription;
	}

	public ArrayList<DocumentsEntity> getDocumentsList() {
		return documentsList;
	}

	public void setDocumentsList(ArrayList<DocumentsEntity> documentsList) {
		this.documentsList = documentsList;
	}

	@Override
	public String toString() {
		return "DocumentStructuresEntity{" +
			(documentStructureCode != null ? " documentStructureCode=" + documentStructureCode + "," : "") +
			(parentDocumentStructureCode != null ? " parentDocumentStructureCode=" + parentDocumentStructureCode + "," : "") +
			(documentStructureDescription != null ? " documentStructureDescription=" + documentStructureDescription + "," : "") +
			(documentsList != null ? " documentsList=" + documentsList + "," : "") +
			"}";
	}

}