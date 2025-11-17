package com.credoctrackingdb.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class AllDocumentsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int documentId;

	private String dateStored;

	private String documentTypeCode;

	private String documentName;

	private String documentDescription;

	private String otherDetails;

	private RefCalendarEntity refCalendarEntity;

	private RefDocumentTypesEntity refDocumentTypesEntity;

	private ArrayList<RefCalendarEntity> refCalendarList;

	private ArrayList<RefLocationsEntity> refLocationsList;

	private DocumentsToBeDestroyedEntity documentsToBeDestroyedEntity;

	public int getDocumentId() {
		return documentId;
	}

	public void setDocumentId(int documentId) {
		this.documentId = documentId;
	}

	public String getDateStored() {
		return dateStored;
	}

	public void setDateStored(String dateStored) {
		this.dateStored = dateStored;
	}

	public String getDocumentTypeCode() {
		return documentTypeCode;
	}

	public void setDocumentTypeCode(String documentTypeCode) {
		this.documentTypeCode = documentTypeCode;
	}

	public String getDocumentName() {
		return documentName;
	}

	public void setDocumentName(String documentName) {
		this.documentName = documentName;
	}

	public String getDocumentDescription() {
		return documentDescription;
	}

	public void setDocumentDescription(String documentDescription) {
		this.documentDescription = documentDescription;
	}

	public String getOtherDetails() {
		return otherDetails;
	}

	public void setOtherDetails(String otherDetails) {
		this.otherDetails = otherDetails;
	}

	public RefCalendarEntity getRefCalendarEntity() {
		return refCalendarEntity;
	}

	public void setRefCalendarEntity(RefCalendarEntity refCalendarEntity) {
		this.refCalendarEntity = refCalendarEntity;
	}

	public RefDocumentTypesEntity getRefDocumentTypesEntity() {
		return refDocumentTypesEntity;
	}

	public void setRefDocumentTypesEntity(RefDocumentTypesEntity refDocumentTypesEntity) {
		this.refDocumentTypesEntity = refDocumentTypesEntity;
	}

	public ArrayList<RefCalendarEntity> getRefCalendarList() {
		return refCalendarList;
	}

	public void setRefCalendarList(ArrayList<RefCalendarEntity> refCalendarList) {
		this.refCalendarList = refCalendarList;
	}

	public ArrayList<RefLocationsEntity> getRefLocationsList() {
		return refLocationsList;
	}

	public void setRefLocationsList(ArrayList<RefLocationsEntity> refLocationsList) {
		this.refLocationsList = refLocationsList;
	}

	public DocumentsToBeDestroyedEntity getDocumentsToBeDestroyedEntity() {
		return documentsToBeDestroyedEntity;
	}

	public void setDocumentsToBeDestroyedEntity(DocumentsToBeDestroyedEntity documentsToBeDestroyedEntity) {
		this.documentsToBeDestroyedEntity = documentsToBeDestroyedEntity;
	}

	@Override
	public String toString() {
		return "AllDocumentsEntity{" +
			(documentId != 0 ? "documentId=" + documentId + "," : "") +
			(dateStored != null ? " dateStored=" + dateStored + "," : "") +
			(documentTypeCode != null ? " documentTypeCode=" + documentTypeCode + "," : "") +
			(documentName != null ? " documentName=" + documentName + "," : "") +
			(documentDescription != null ? " documentDescription=" + documentDescription + "," : "") +
			(otherDetails != null ? " otherDetails=" + otherDetails + "," : "") +
			(refCalendarEntity != null ? " refCalendarEntity=" + refCalendarEntity + "," : "") +
			(refDocumentTypesEntity != null ? " refDocumentTypesEntity=" + refDocumentTypesEntity + "," : "") +
			(refCalendarList != null ? " refCalendarList=" + refCalendarList + "," : "") +
			(refLocationsList != null ? " refLocationsList=" + refLocationsList + "," : "") +
			(documentsToBeDestroyedEntity != null ? " documentsToBeDestroyedEntity=" + documentsToBeDestroyedEntity + "," : "") +
			"}";
	}

}