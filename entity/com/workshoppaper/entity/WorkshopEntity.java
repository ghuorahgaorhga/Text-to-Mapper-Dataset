package com.workshoppaper.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class WorkshopEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int workshopId;

	private String date;

	private String venue;

	private String name;

	private ArrayList<AcceptanceEntity> acceptanceList;

	public int getWorkshopId() {
		return workshopId;
	}

	public void setWorkshopId(int workshopId) {
		this.workshopId = workshopId;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public String getVenue() {
		return venue;
	}

	public void setVenue(String venue) {
		this.venue = venue;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public ArrayList<AcceptanceEntity> getAcceptanceList() {
		return acceptanceList;
	}

	public void setAcceptanceList(ArrayList<AcceptanceEntity> acceptanceList) {
		this.acceptanceList = acceptanceList;
	}

	@Override
	public String toString() {
		return "WorkshopEntity{" +
			(workshopId != 0 ? "workshopId=" + workshopId + "," : "") +
			(date != null ? " date=" + date + "," : "") +
			(venue != null ? " venue=" + venue + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(acceptanceList != null ? " acceptanceList=" + acceptanceList + "," : "") +
			"}";
	}

}