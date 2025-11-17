package com.credocandcollections.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CollectionSubsetsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int collectionSubsetId;

	private String collectionSubsetName;

	private String collecrtionSubsetDetails;

	private ArrayList<CollectionsEntity> collectionsList;

	public int getCollectionSubsetId() {
		return collectionSubsetId;
	}

	public void setCollectionSubsetId(int collectionSubsetId) {
		this.collectionSubsetId = collectionSubsetId;
	}

	public String getCollectionSubsetName() {
		return collectionSubsetName;
	}

	public void setCollectionSubsetName(String collectionSubsetName) {
		this.collectionSubsetName = collectionSubsetName;
	}

	public String getCollecrtionSubsetDetails() {
		return collecrtionSubsetDetails;
	}

	public void setCollecrtionSubsetDetails(String collecrtionSubsetDetails) {
		this.collecrtionSubsetDetails = collecrtionSubsetDetails;
	}

	public ArrayList<CollectionsEntity> getCollectionsList() {
		return collectionsList;
	}

	public void setCollectionsList(ArrayList<CollectionsEntity> collectionsList) {
		this.collectionsList = collectionsList;
	}

	@Override
	public String toString() {
		return "CollectionSubsetsEntity{" +
			(collectionSubsetId != 0 ? "collectionSubsetId=" + collectionSubsetId + "," : "") +
			(collectionSubsetName != null ? " collectionSubsetName=" + collectionSubsetName + "," : "") +
			(collecrtionSubsetDetails != null ? " collecrtionSubsetDetails=" + collecrtionSubsetDetails + "," : "") +
			(collectionsList != null ? " collectionsList=" + collectionsList + "," : "") +
			"}";
	}

}