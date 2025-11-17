package com.documentmanagement.entity;

import java.io.Serializable;

public class DocumentFunctionalAreasEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String documentCode;

	private String functionalAreaCode;

	public String getDocumentCode() {
		return documentCode;
	}

	public void setDocumentCode(String documentCode) {
		this.documentCode = documentCode;
	}

	public String getFunctionalAreaCode() {
		return functionalAreaCode;
	}

	public void setFunctionalAreaCode(String functionalAreaCode) {
		this.functionalAreaCode = functionalAreaCode;
	}

	@Override
	public String toString() {
		return "DocumentFunctionalAreasEntity{" +
			(documentCode != null ? " documentCode=" + documentCode + "," : "") +
			(functionalAreaCode != null ? " functionalAreaCode=" + functionalAreaCode + "," : "") +
			"}";
	}

}