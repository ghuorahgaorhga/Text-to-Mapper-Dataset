package com.credoctrackingdb.entity;

import java.io.Serializable;

public class DocumentLocationsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int documentId;

	private String locationCode;

	private String dateInLocationFrom;

	private String dateInLocatonTo;

	public int getDocumentId() {
		return documentId;
	}

	public void setDocumentId(int documentId) {
		this.documentId = documentId;
	}

	public String getLocationCode() {
		return locationCode;
	}

	public void setLocationCode(String locationCode) {
		this.locationCode = locationCode;
	}

	public String getDateInLocationFrom() {
		return dateInLocationFrom;
	}

	public void setDateInLocationFrom(String dateInLocationFrom) {
		this.dateInLocationFrom = dateInLocationFrom;
	}

	public String getDateInLocatonTo() {
		return dateInLocatonTo;
	}

	public void setDateInLocatonTo(String dateInLocatonTo) {
		this.dateInLocatonTo = dateInLocatonTo;
	}

	@Override
	public String toString() {
		return "DocumentLocationsEntity{" +
			(documentId != 0 ? "documentId=" + documentId + "," : "") +
			(locationCode != null ? " locationCode=" + locationCode + "," : "") +
			(dateInLocationFrom != null ? " dateInLocationFrom=" + dateInLocationFrom + "," : "") +
			(dateInLocatonTo != null ? " dateInLocatonTo=" + dateInLocatonTo + "," : "") +
			"}";
	}

}