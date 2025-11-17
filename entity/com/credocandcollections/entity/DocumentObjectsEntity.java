package com.credocandcollections.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class DocumentObjectsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int documentObjectId;

	private int parentDocumentObjectId;

	private String owner;

	private String description;

	private String otherDetails;

	private ArrayList<CollectionsEntity> collectionsList;

	private ArrayList<DocumentSubsetsEntity> documentSubsetsList;


	public int getDocumentObjectId() {
		return documentObjectId;
	}

	public void setDocumentObjectId(int documentObjectId) {
		this.documentObjectId = documentObjectId;
	}

	public int getParentDocumentObjectId() {
		return parentDocumentObjectId;
	}

	public void setParentDocumentObjectId(int parentDocumentObjectId) {
		this.parentDocumentObjectId = parentDocumentObjectId;
	}

	public String getOwner() {
		return owner;
	}

	public void setOwner(String owner) {
		this.owner = owner;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getOtherDetails() {
		return otherDetails;
	}

	public void setOtherDetails(String otherDetails) {
		this.otherDetails = otherDetails;
	}

	public ArrayList<CollectionsEntity> getCollectionsList() {
		return collectionsList;
	}

	public void setCollectionsList(ArrayList<CollectionsEntity> collectionsList) {
		this.collectionsList = collectionsList;
	}

	public ArrayList<DocumentSubsetsEntity> getDocumentSubsetsList() {
		return documentSubsetsList;
	}

	public void setDocumentSubsetsList(ArrayList<DocumentSubsetsEntity> documentSubsetsList) {
		this.documentSubsetsList = documentSubsetsList;
	}


	@Override
	public String toString() {
		return "DocumentObjectsEntity{" +
			(documentObjectId != 0 ? "documentObjectId=" + documentObjectId + "," : "") +
			(parentDocumentObjectId != 0 ? "parentDocumentObjectId=" + parentDocumentObjectId + "," : "") +
			(owner != null ? " owner=" + owner + "," : "") +
			(description != null ? " description=" + description + "," : "") +
			(otherDetails != null ? " otherDetails=" + otherDetails + "," : "") +
			(collectionsList != null ? " collectionsList=" + collectionsList + "," : "") +
			(documentSubsetsList != null ? " documentSubsetsList=" + documentSubsetsList + "," : "") +
			"}";
	}

}