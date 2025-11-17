package com.crethemepark.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class VisitorsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int touristId;

	private String touristDetails;

	private ArrayList<VisitsEntity> visitsList;

	public int getTouristId() {
		return touristId;
	}

	public void setTouristId(int touristId) {
		this.touristId = touristId;
	}

	public String getTouristDetails() {
		return touristDetails;
	}

	public void setTouristDetails(String touristDetails) {
		this.touristDetails = touristDetails;
	}

	public ArrayList<VisitsEntity> getVisitsList() {
		return visitsList;
	}

	public void setVisitsList(ArrayList<VisitsEntity> visitsList) {
		this.visitsList = visitsList;
	}

	@Override
	public String toString() {
		return "VisitorsEntity{" +
			(touristId != 0 ? "touristId=" + touristId + "," : "") +
			(touristDetails != null ? " touristDetails=" + touristDetails + "," : "") +
			(visitsList != null ? " visitsList=" + visitsList + "," : "") +
			"}";
	}

}