package com.credocandcollections.entity;

import java.io.Serializable;

public class DocumentSubsetMembersEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int documentObjectId;

	private int relatedDocumentObjectId;

	private int documentSubsetId;

	private DocumentSubsetsEntity documentSubsetsEntity;

	private DocumentObjectsEntity documentObjectsEntity;

	public int getDocumentObjectId() {
		return documentObjectId;
	}

	public void setDocumentObjectId(int documentObjectId) {
		this.documentObjectId = documentObjectId;
	}

	public int getRelatedDocumentObjectId() {
		return relatedDocumentObjectId;
	}

	public void setRelatedDocumentObjectId(int relatedDocumentObjectId) {
		this.relatedDocumentObjectId = relatedDocumentObjectId;
	}

	public int getDocumentSubsetId() {
		return documentSubsetId;
	}

	public void setDocumentSubsetId(int documentSubsetId) {
		this.documentSubsetId = documentSubsetId;
	}

	public DocumentSubsetsEntity getDocumentSubsetsEntity() {
		return documentSubsetsEntity;
	}

	public void setDocumentSubsetsEntity(DocumentSubsetsEntity documentSubsetsEntity) {
		this.documentSubsetsEntity = documentSubsetsEntity;
	}

	public DocumentObjectsEntity getDocumentObjectsEntity() {
		return documentObjectsEntity;
	}

	public void setDocumentObjectsEntity(DocumentObjectsEntity documentObjectsEntity) {
		this.documentObjectsEntity = documentObjectsEntity;
	}

	@Override
	public String toString() {
		return "DocumentSubsetMembersEntity{" +
			(documentObjectId != 0 ? "documentObjectId=" + documentObjectId + "," : "") +
			(relatedDocumentObjectId != 0 ? "relatedDocumentObjectId=" + relatedDocumentObjectId + "," : "") +
			(documentSubsetId != 0 ? "documentSubsetId=" + documentSubsetId + "," : "") +
			(documentSubsetsEntity != null ? documentSubsetsEntity.toString() : "") +
			(documentObjectsEntity != null ? documentObjectsEntity.toString():"") +
				"}";
	}

}