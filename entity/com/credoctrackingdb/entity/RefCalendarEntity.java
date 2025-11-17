package com.credoctrackingdb.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class RefCalendarEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String calendarDate;

	private int dayNumber;

	private ArrayList<AllDocumentsEntity> allDocumentsList;

	private ArrayList<RefCalendarEntity> refCalendarList;

	private ArrayList<RefLocationsEntity> refLocationsList;

	private ArrayList<DocumentsToBeDestroyedEntity> documentsToBeDestroyedList;

	public String getCalendarDate() {
		return calendarDate;
	}

	public void setCalendarDate(String calendarDate) {
		this.calendarDate = calendarDate;
	}

	public int getDayNumber() {
		return dayNumber;
	}

	public void setDayNumber(int dayNumber) {
		this.dayNumber = dayNumber;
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

	public ArrayList<RefLocationsEntity> getRefLocationsList() {
		return refLocationsList;
	}

	public void setRefLocationsList(ArrayList<RefLocationsEntity> refLocationsList) {
		this.refLocationsList = refLocationsList;
	}

	public ArrayList<DocumentsToBeDestroyedEntity> getDocumentsToBeDestroyedList() {
		return documentsToBeDestroyedList;
	}

	public void setDocumentsToBeDestroyedList(ArrayList<DocumentsToBeDestroyedEntity> documentsToBeDestroyedList) {
		this.documentsToBeDestroyedList = documentsToBeDestroyedList;
	}

	@Override
	public String toString() {
		return "RefCalendarEntity{" +
			(calendarDate != null ? " calendarDate=" + calendarDate + "," : "") +
			(dayNumber != 0 ? "dayNumber=" + dayNumber + "," : "") +
			(allDocumentsList != null ? " allDocumentsList=" + allDocumentsList + "," : "") +
			(refCalendarList != null ? " refCalendarList=" + refCalendarList + "," : "") +
			(refLocationsList != null ? " refLocationsList=" + refLocationsList + "," : "") +
			(documentsToBeDestroyedList != null ? " documentsToBeDestroyedList=" + documentsToBeDestroyedList + "," : "") +
			"}";
	}

}