package com.credocsandepenses.entity;

import java.io.Serializable;

public class DocumentsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int documentId;

	private String documentTypeCode;

	private int projectId;

	private String documentDate;

	private String documentName;

	private String documentDescription;

	private String otherDetails;

	private ProjectsEntity projectsEntity;

	private RefDocumentTypesEntity refDocumentTypesEntity;

	private StatementsEntity statementsEntity;

	private DocumentsWithExpensesEntity documentsWithExpensesEntity;

	public int getDocumentId() {
		return documentId;
	}

	public void setDocumentId(int documentId) {
		this.documentId = documentId;
	}

	public String getDocumentTypeCode() {
		return documentTypeCode;
	}

	public void setDocumentTypeCode(String documentTypeCode) {
		this.documentTypeCode = documentTypeCode;
	}

	public int getProjectId() {
		return projectId;
	}

	public void setProjectId(int projectId) {
		this.projectId = projectId;
	}

	public String getDocumentDate() {
		return documentDate;
	}

	public void setDocumentDate(String documentDate) {
		this.documentDate = documentDate;
	}

	public String getDocumentName() {
		return documentName;
	}

	public void setDocumentName(String documentName) {
		this.documentName = documentName;
	}

	public String getDocumentDescription() {
		return documentDescription;
	}

	public void setDocumentDescription(String documentDescription) {
		this.documentDescription = documentDescription;
	}

	public String getOtherDetails() {
		return otherDetails;
	}

	public void setOtherDetails(String otherDetails) {
		this.otherDetails = otherDetails;
	}

	public ProjectsEntity getProjectsEntity() {
		return projectsEntity;
	}

	public void setProjectsEntity(ProjectsEntity projectsEntity) {
		this.projectsEntity = projectsEntity;
	}

	public RefDocumentTypesEntity getRefDocumentTypesEntity() {
		return refDocumentTypesEntity;
	}

	public void setRefDocumentTypesEntity(RefDocumentTypesEntity refDocumentTypesEntity) {
		this.refDocumentTypesEntity = refDocumentTypesEntity;
	}

	public StatementsEntity getStatementsEntity() {
		return statementsEntity;
	}

	public void setStatementsEntity(StatementsEntity statementsEntity) {
		this.statementsEntity = statementsEntity;
	}

	public DocumentsWithExpensesEntity getDocumentsWithExpensesEntity() {
		return documentsWithExpensesEntity;
	}

	public void setDocumentsWithExpensesEntity(DocumentsWithExpensesEntity documentsWithExpensesEntity) {
		this.documentsWithExpensesEntity = documentsWithExpensesEntity;
	}

	@Override
	public String toString() {
		return "DocumentsEntity{" +
			(documentId != 0 ? "documentId=" + documentId + "," : "") +
			(documentTypeCode != null ? " documentTypeCode=" + documentTypeCode + "," : "") +
			(projectId != 0 ? "projectId=" + projectId + "," : "") +
			(documentDate != null ? " documentDate=" + documentDate + "," : "") +
			(documentName != null ? " documentName=" + documentName + "," : "") +
			(documentDescription != null ? " documentDescription=" + documentDescription + "," : "") +
			(otherDetails != null ? " otherDetails=" + otherDetails + "," : "") +
			(projectsEntity != null ? " projectsEntity=" + projectsEntity + "," : "") +
			(refDocumentTypesEntity != null ? " refDocumentTypesEntity=" + refDocumentTypesEntity + "," : "") +
			(statementsEntity != null ? " statementsEntity=" + statementsEntity + "," : "") +
			(documentsWithExpensesEntity != null ? " documentsWithExpensesEntity=" + documentsWithExpensesEntity + "," : "") +
			"}";
	}

}