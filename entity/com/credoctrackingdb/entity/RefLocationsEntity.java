package com.credoctrackingdb.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class RefLocationsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String locationCode;

	private String locationName;

	private String locationDescription;

	private ArrayList<AllDocumentsEntity> allDocumentsList;

	private ArrayList<RefCalendarEntity> refCalendarList;

	public String getLocationCode() {
		return locationCode;
	}

	public void setLocationCode(String locationCode) {
		this.locationCode = locationCode;
	}

	public String getLocationName() {
		return locationName;
	}

	public void setLocationName(String locationName) {
		this.locationName = locationName;
	}

	public String getLocationDescription() {
		return locationDescription;
	}

	public void setLocationDescription(String locationDescription) {
		this.locationDescription = locationDescription;
	}

	public ArrayList<AllDocumentsEntity> getAllDocumentsList() {
		return allDocumentsList;
	}

	public void setAllDocumentsList(ArrayList<AllDocumentsEntity> allDocumentsList) {
		this.allDocumentsList = allDocumentsList;
	}

	public ArrayList<RefCalendarEntity> getRefCalendarList() {
		return refCalendarList;
	}

	public void setRefCalendarList(ArrayList<RefCalendarEntity> refCalendarList) {
		this.refCalendarList = refCalendarList;
	}

	@Override
	public String toString() {
		return "RefLocationsEntity{" +
			(locationCode != null ? " locationCode=" + locationCode + "," : "") +
			(locationName != null ? " locationName=" + locationName + "," : "") +
			(locationDescription != null ? " locationDescription=" + locationDescription + "," : "") +
			(allDocumentsList != null ? " allDocumentsList=" + allDocumentsList + "," : "") +
			(refCalendarList != null ? " refCalendarList=" + refCalendarList + "," : "") +
			"}";
	}

}