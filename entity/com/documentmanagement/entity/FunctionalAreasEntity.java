package com.documentmanagement.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class FunctionalAreasEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String functionalAreaCode;

	private String parentFunctionalAreaCode;

	private String functionalAreaDescription;

	private ArrayList<DocumentsEntity> documentsList;

	public String getFunctionalAreaCode() {
		return functionalAreaCode;
	}

	public void setFunctionalAreaCode(String functionalAreaCode) {
		this.functionalAreaCode = functionalAreaCode;
	}

	public String getParentFunctionalAreaCode() {
		return parentFunctionalAreaCode;
	}

	public void setParentFunctionalAreaCode(String parentFunctionalAreaCode) {
		this.parentFunctionalAreaCode = parentFunctionalAreaCode;
	}

	public String getFunctionalAreaDescription() {
		return functionalAreaDescription;
	}

	public void setFunctionalAreaDescription(String functionalAreaDescription) {
		this.functionalAreaDescription = functionalAreaDescription;
	}

	public ArrayList<DocumentsEntity> getDocumentsList() {
		return documentsList;
	}

	public void setDocumentsList(ArrayList<DocumentsEntity> documentsList) {
		this.documentsList = documentsList;
	}

	@Override
	public String toString() {
		return "FunctionalAreasEntity{" +
			(functionalAreaCode != null ? " functionalAreaCode=" + functionalAreaCode + "," : "") +
			(parentFunctionalAreaCode != null ? " parentFunctionalAreaCode=" + parentFunctionalAreaCode + "," : "") +
			(functionalAreaDescription != null ? " functionalAreaDescription=" + functionalAreaDescription + "," : "") +
			(documentsList != null ? " documentsList=" + documentsList + "," : "") +
			"}";
	}

}