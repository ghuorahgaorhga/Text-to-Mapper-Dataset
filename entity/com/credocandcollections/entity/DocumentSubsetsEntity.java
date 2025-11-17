package com.credocandcollections.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class DocumentSubsetsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int documentSubsetId;

	private String documentSubsetName;

	private String documentSubsetDetails;

	private ArrayList<DocumentSubsetMembersEntity> documentSubsetMembersEntityList;

	public int getDocumentSubsetId() {
		return documentSubsetId;
	}

	public void setDocumentSubsetId(int documentSubsetId) {
		this.documentSubsetId = documentSubsetId;
	}

	public String getDocumentSubsetName() {
		return documentSubsetName;
	}

	public void setDocumentSubsetName(String documentSubsetName) {
		this.documentSubsetName = documentSubsetName;
	}

	public String getDocumentSubsetDetails() {
		return documentSubsetDetails;
	}

	public void setDocumentSubsetDetails(String documentSubsetDetails) {
		this.documentSubsetDetails = documentSubsetDetails;
	}

	public ArrayList<DocumentSubsetMembersEntity> getDocumentSubsetMembersEntityList() {
		return documentSubsetMembersEntityList;
	}

	public void setDocumentSubsetMembersEntityList(ArrayList<DocumentSubsetMembersEntity> documentSubsetMembersEntityList) {
		this.documentSubsetMembersEntityList = documentSubsetMembersEntityList;
	}

	@Override
	public String toString() {
		return "DocumentSubsetsEntity{" +
			(documentSubsetId != 0 ? "documentSubsetId=" + documentSubsetId + "," : "") +
			(documentSubsetName != null ? " documentSubsetName=" + documentSubsetName + "," : "") +
			(documentSubsetDetails != null ? " documentSubsetDetails=" + documentSubsetDetails + "," : "") +
			(documentSubsetMembersEntityList != null ? " documentSubsetMembersEntityList=" + documentSubsetMembersEntityList + "," : "") +
			"}";
	}

}