package com.trackinggrantsforresearch.entity;

import java.io.Serializable;

public class DocumentsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int documentId;

	private String documentTypeCode;

	private int grantId;

	private String sentDate;

	private String responseReceivedDate;

	private String otherDetails;

	private GrantsEntity grantsEntity;

	private DocumentTypesEntity documentTypesEntity;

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

	public int getGrantId() {
		return grantId;
	}

	public void setGrantId(int grantId) {
		this.grantId = grantId;
	}

	public String getSentDate() {
		return sentDate;
	}

	public void setSentDate(String sentDate) {
		this.sentDate = sentDate;
	}

	public String getResponseReceivedDate() {
		return responseReceivedDate;
	}

	public void setResponseReceivedDate(String responseReceivedDate) {
		this.responseReceivedDate = responseReceivedDate;
	}

	public String getOtherDetails() {
		return otherDetails;
	}

	public void setOtherDetails(String otherDetails) {
		this.otherDetails = otherDetails;
	}

	public GrantsEntity getGrantsEntity() {
		return grantsEntity;
	}

	public void setGrantsEntity(GrantsEntity grantsEntity) {
		this.grantsEntity = grantsEntity;
	}

	public DocumentTypesEntity getDocumentTypesEntity() {
		return documentTypesEntity;
	}

	public void setDocumentTypesEntity(DocumentTypesEntity documentTypesEntity) {
		this.documentTypesEntity = documentTypesEntity;
	}

	@Override
	public String toString() {
		return "DocumentsEntity{" +
			(documentId != 0 ? "documentId=" + documentId + "," : "") +
			(documentTypeCode != null ? " documentTypeCode=" + documentTypeCode + "," : "") +
			(grantId != 0 ? "grantId=" + grantId + "," : "") +
			(sentDate != null ? " sentDate=" + sentDate + "," : "") +
			(responseReceivedDate != null ? " responseReceivedDate=" + responseReceivedDate + "," : "") +
			(otherDetails != null ? " otherDetails=" + otherDetails + "," : "") +
			(grantsEntity != null ? " grantsEntity=" + grantsEntity + "," : "") +
			(documentTypesEntity != null ? " documentTypesEntity=" + documentTypesEntity + "," : "") +
			"}";
	}

}