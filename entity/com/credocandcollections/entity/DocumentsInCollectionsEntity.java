package com.credocandcollections.entity;

import java.io.Serializable;

public class DocumentsInCollectionsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int documentObjectId;

	private int collectionId;

	public int getDocumentObjectId() {
		return documentObjectId;
	}

	public void setDocumentObjectId(int documentObjectId) {
		this.documentObjectId = documentObjectId;
	}

	public int getCollectionId() {
		return collectionId;
	}

	public void setCollectionId(int collectionId) {
		this.collectionId = collectionId;
	}

	@Override
	public String toString() {
		return "DocumentsInCollectionsEntity{" +
			(documentObjectId != 0 ? "documentObjectId=" + documentObjectId + "," : "") +
			(collectionId != 0 ? "collectionId=" + collectionId + "," : "") +
			"}";
	}

}