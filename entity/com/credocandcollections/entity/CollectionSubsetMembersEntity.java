package com.credocandcollections.entity;

import java.io.Serializable;

public class CollectionSubsetMembersEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int collectionId;

	private int relatedCollectionId;

	private int collectionSubsetId;

	public int getCollectionId() {
		return collectionId;
	}

	public void setCollectionId(int collectionId) {
		this.collectionId = collectionId;
	}

	public int getRelatedCollectionId() {
		return relatedCollectionId;
	}

	public void setRelatedCollectionId(int relatedCollectionId) {
		this.relatedCollectionId = relatedCollectionId;
	}

	public int getCollectionSubsetId() {
		return collectionSubsetId;
	}

	public void setCollectionSubsetId(int collectionSubsetId) {
		this.collectionSubsetId = collectionSubsetId;
	}

	@Override
	public String toString() {
		return "CollectionSubsetMembersEntity{" +
			(collectionId != 0 ? "collectionId=" + collectionId + "," : "") +
			(relatedCollectionId != 0 ? "relatedCollectionId=" + relatedCollectionId + "," : "") +
			(collectionSubsetId != 0 ? "collectionSubsetId=" + collectionSubsetId + "," : "") +
			"}";
	}

}