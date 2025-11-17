package com.credocandcollections.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CollectionsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int collectionId;

	private int parentCollectionId;

	private String collectionName;

	private String collectionDescription;

	private ArrayList<DocumentObjectsEntity> documentObjectsList;

	private ArrayList<CollectionSubsetsEntity> collectionSubsetsList;

	private ArrayList<CollectionsEntity> collectionsList;

	public int getCollectionId() {
		return collectionId;
	}

	public void setCollectionId(int collectionId) {
		this.collectionId = collectionId;
	}

	public int getParentCollectionId() {
		return parentCollectionId;
	}

	public void setParentCollectionId(int parentCollectionId) {
		this.parentCollectionId = parentCollectionId;
	}

	public String getCollectionName() {
		return collectionName;
	}

	public void setCollectionName(String collectionName) {
		this.collectionName = collectionName;
	}

	public String getCollectionDescription() {
		return collectionDescription;
	}

	public void setCollectionDescription(String collectionDescription) {
		this.collectionDescription = collectionDescription;
	}

	public ArrayList<DocumentObjectsEntity> getDocumentObjectsList() {
		return documentObjectsList;
	}

	public void setDocumentObjectsList(ArrayList<DocumentObjectsEntity> documentObjectsList) {
		this.documentObjectsList = documentObjectsList;
	}

	public ArrayList<CollectionSubsetsEntity> getCollectionSubsetsList() {
		return collectionSubsetsList;
	}

	public void setCollectionSubsetsList(ArrayList<CollectionSubsetsEntity> collectionSubsetsList) {
		this.collectionSubsetsList = collectionSubsetsList;
	}

	public ArrayList<CollectionsEntity> getCollectionsList() {
		return collectionsList;
	}

	public void setCollectionsList(ArrayList<CollectionsEntity> collectionsList) {
		this.collectionsList = collectionsList;
	}

	@Override
	public String toString() {
		return "CollectionsEntity{" +
			(collectionId != 0 ? "collectionId=" + collectionId + "," : "") +
			(parentCollectionId != 0 ? "parentCollectionId=" + parentCollectionId + "," : "") +
			(collectionName != null ? " collectionName=" + collectionName + "," : "") +
			(collectionDescription != null ? " collectionDescription=" + collectionDescription + "," : "") +
			(documentObjectsList != null ? " documentObjectsList=" + documentObjectsList + "," : "") +
			(collectionSubsetsList != null ? " collectionSubsetsList=" + collectionSubsetsList + "," : "") +
			(collectionsList != null ? " collectionsList=" + collectionsList + "," : "") +
			"}";
	}

}