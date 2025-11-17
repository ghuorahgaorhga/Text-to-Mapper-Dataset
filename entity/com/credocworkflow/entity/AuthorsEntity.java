package com.credocworkflow.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class AuthorsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String authorName;

	private String otherDetails;

	private ArrayList<DocumentsEntity> documentsList;

	public String getAuthorName() {
		return authorName;
	}

	public void setAuthorName(String authorName) {
		this.authorName = authorName;
	}

	public String getOtherDetails() {
		return otherDetails;
	}

	public void setOtherDetails(String otherDetails) {
		this.otherDetails = otherDetails;
	}

	public ArrayList<DocumentsEntity> getDocumentsList() {
		return documentsList;
	}

	public void setDocumentsList(ArrayList<DocumentsEntity> documentsList) {
		this.documentsList = documentsList;
	}

	@Override
	public String toString() {
		return "AuthorsEntity{" +
			(authorName != null ? " authorName=" + authorName + "," : "") +
			(otherDetails != null ? " otherDetails=" + otherDetails + "," : "") +
			(documentsList != null ? " documentsList=" + documentsList + "," : "") +
			"}";
	}

}