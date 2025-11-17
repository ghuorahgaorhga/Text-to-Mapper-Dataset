package com.documentmanagement.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class DocumentsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String documentCode;

	private String documentStructureCode;

	private String documentTypeCode;

	private int accessCount;

	private String documentName;

	private DocumentStructuresEntity documentStructuresEntity;

	private ArrayList<FunctionalAreasEntity> functionalAreasList;

	private ArrayList<DocumentSectionsEntity> documentSectionsList;

	public String getDocumentCode() {
		return documentCode;
	}

	public void setDocumentCode(String documentCode) {
		this.documentCode = documentCode;
	}

	public String getDocumentStructureCode() {
		return documentStructureCode;
	}

	public void setDocumentStructureCode(String documentStructureCode) {
		this.documentStructureCode = documentStructureCode;
	}

	public String getDocumentTypeCode() {
		return documentTypeCode;
	}

	public void setDocumentTypeCode(String documentTypeCode) {
		this.documentTypeCode = documentTypeCode;
	}

	public int getAccessCount() {
		return accessCount;
	}

	public void setAccessCount(int accessCount) {
		this.accessCount = accessCount;
	}

	public String getDocumentName() {
		return documentName;
	}

	public void setDocumentName(String documentName) {
		this.documentName = documentName;
	}

	public DocumentStructuresEntity getDocumentStructuresEntity() {
		return documentStructuresEntity;
	}

	public void setDocumentStructuresEntity(DocumentStructuresEntity documentStructuresEntity) {
		this.documentStructuresEntity = documentStructuresEntity;
	}

	public ArrayList<FunctionalAreasEntity> getFunctionalAreasList() {
		return functionalAreasList;
	}

	public void setFunctionalAreasList(ArrayList<FunctionalAreasEntity> functionalAreasList) {
		this.functionalAreasList = functionalAreasList;
	}

	public ArrayList<DocumentSectionsEntity> getDocumentSectionsList() {
		return documentSectionsList;
	}

	public void setDocumentSectionsList(ArrayList<DocumentSectionsEntity> documentSectionsList) {
		this.documentSectionsList = documentSectionsList;
	}

	@Override
	public String toString() {
		return "DocumentsEntity{" +
			(documentCode != null ? " documentCode=" + documentCode + "," : "") +
			(documentStructureCode != null ? " documentStructureCode=" + documentStructureCode + "," : "") +
			(documentTypeCode != null ? " documentTypeCode=" + documentTypeCode + "," : "") +
			(accessCount != 0 ? "accessCount=" + accessCount + "," : "") +
			(documentName != null ? " documentName=" + documentName + "," : "") +
			(documentStructuresEntity != null ? " documentStructuresEntity=" + documentStructuresEntity + "," : "") +
			(functionalAreasList != null ? " functionalAreasList=" + functionalAreasList + "," : "") +
			(documentSectionsList != null ? " documentSectionsList=" + documentSectionsList + "," : "") +
			"}";
	}

}