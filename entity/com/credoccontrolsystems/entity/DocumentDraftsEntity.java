package com.credoccontrolsystems.entity;

import java.io.Serializable;

public class DocumentDraftsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int documentId;

	private int draftNumber;

	private String draftDetails;

	private DocumentsEntity documentsEntity;

	private DraftCopiesEntity draftCopiesEntity;

	public int getDocumentId() {
		return documentId;
	}

	public void setDocumentId(int documentId) {
		this.documentId = documentId;
	}

	public int getDraftNumber() {
		return draftNumber;
	}

	public void setDraftNumber(int draftNumber) {
		this.draftNumber = draftNumber;
	}

	public String getDraftDetails() {
		return draftDetails;
	}

	public void setDraftDetails(String draftDetails) {
		this.draftDetails = draftDetails;
	}

	public DocumentsEntity getDocumentsEntity() {
		return documentsEntity;
	}

	public void setDocumentsEntity(DocumentsEntity documentsEntity) {
		this.documentsEntity = documentsEntity;
	}

	public DraftCopiesEntity getDraftCopiesEntity() {
		return draftCopiesEntity;
	}

	public void setDraftCopiesEntity(DraftCopiesEntity draftCopiesEntity) {
		this.draftCopiesEntity = draftCopiesEntity;
	}

	@Override
	public String toString() {
		return "DocumentDraftsEntity{" +
			(documentId != 0 ? "documentId=" + documentId + "," : "") +
			(draftNumber != 0 ? "draftNumber=" + draftNumber + "," : "") +
			(draftDetails != null ? " draftDetails=" + draftDetails + "," : "") +
			(documentsEntity != null ? " documentsEntity=" + documentsEntity + "," : "") +
			(draftCopiesEntity != null ? " draftCopiesEntity=" + draftCopiesEntity + "," : "") +
			"}";
	}

}