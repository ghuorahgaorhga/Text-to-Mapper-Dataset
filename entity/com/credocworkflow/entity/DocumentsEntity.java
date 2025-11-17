package com.credocworkflow.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class DocumentsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int documentId;

	private String authorName;

	private String documentName;

	private String documentDescription;

	private String otherDetails;

	private AuthorsEntity authorsEntity;

	private ArrayList<ProcessStatusEntity> processStatusList;

	private ArrayList<ProcessOutcomesEntity> processOutcomesList;

	private ArrayList<BusinessProcessesEntity> businessProcessesList;

	public int getDocumentId() {
		return documentId;
	}

	public void setDocumentId(int documentId) {
		this.documentId = documentId;
	}

	public String getAuthorName() {
		return authorName;
	}

	public void setAuthorName(String authorName) {
		this.authorName = authorName;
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

	public AuthorsEntity getAuthorsEntity() {
		return authorsEntity;
	}

	public void setAuthorsEntity(AuthorsEntity authorsEntity) {
		this.authorsEntity = authorsEntity;
	}

	public ArrayList<ProcessStatusEntity> getProcessStatusList() {
		return processStatusList;
	}

	public void setProcessStatusList(ArrayList<ProcessStatusEntity> processStatusList) {
		this.processStatusList = processStatusList;
	}

	public ArrayList<ProcessOutcomesEntity> getProcessOutcomesList() {
		return processOutcomesList;
	}

	public void setProcessOutcomesList(ArrayList<ProcessOutcomesEntity> processOutcomesList) {
		this.processOutcomesList = processOutcomesList;
	}

	public ArrayList<BusinessProcessesEntity> getBusinessProcessesList() {
		return businessProcessesList;
	}

	public void setBusinessProcessesList(ArrayList<BusinessProcessesEntity> businessProcessesList) {
		this.businessProcessesList = businessProcessesList;
	}

	@Override
	public String toString() {
		return "DocumentsEntity{" +
			(documentId != 0 ? "documentId=" + documentId + "," : "") +
			(authorName != null ? " authorName=" + authorName + "," : "") +
			(documentName != null ? " documentName=" + documentName + "," : "") +
			(documentDescription != null ? " documentDescription=" + documentDescription + "," : "") +
			(otherDetails != null ? " otherDetails=" + otherDetails + "," : "") +
			(authorsEntity != null ? " authorsEntity=" + authorsEntity + "," : "") +
			(processStatusList != null ? " processStatusList=" + processStatusList + "," : "") +
			(processOutcomesList != null ? " processOutcomesList=" + processOutcomesList + "," : "") +
			(businessProcessesList != null ? " businessProcessesList=" + businessProcessesList + "," : "") +
			"}";
	}

}