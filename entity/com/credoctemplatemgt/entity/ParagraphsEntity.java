package com.credoctemplatemgt.entity;

import java.io.Serializable;

public class ParagraphsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int paragraphId;

	private int documentId;

	private String paragraphText;

	private String otherDetails;

	private DocumentsEntity documentsEntity;

	public int getParagraphId() {
		return paragraphId;
	}

	public void setParagraphId(int paragraphId) {
		this.paragraphId = paragraphId;
	}

	public int getDocumentId() {
		return documentId;
	}

	public void setDocumentId(int documentId) {
		this.documentId = documentId;
	}

	public String getParagraphText() {
		return paragraphText;
	}

	public void setParagraphText(String paragraphText) {
		this.paragraphText = paragraphText;
	}

	public String getOtherDetails() {
		return otherDetails;
	}

	public void setOtherDetails(String otherDetails) {
		this.otherDetails = otherDetails;
	}

	public DocumentsEntity getDocumentsEntity() {
		return documentsEntity;
	}

	public void setDocumentsEntity(DocumentsEntity documentsEntity) {
		this.documentsEntity = documentsEntity;
	}

	@Override
	public String toString() {
		return "ParagraphsEntity{" +
			(paragraphId != 0 ? "paragraphId=" + paragraphId + "," : "") +
			(documentId != 0 ? "documentId=" + documentId + "," : "") +
			(paragraphText != null ? " paragraphText=" + paragraphText + "," : "") +
			(otherDetails != null ? " otherDetails=" + otherDetails + "," : "") +
			(documentsEntity != null ? " documentsEntity=" + documentsEntity + "," : "") +
			"}";
	}

}