package com.scholar.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class VenueEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int venueId;

	private String venueName;

	private ArrayList<PaperEntity> paperList;

	public int getVenueId() {
		return venueId;
	}

	public void setVenueId(int venueId) {
		this.venueId = venueId;
	}

	public String getVenueName() {
		return venueName;
	}

	public void setVenueName(String venueName) {
		this.venueName = venueName;
	}

	public ArrayList<PaperEntity> getPaperList() {
		return paperList;
	}

	public void setPaperList(ArrayList<PaperEntity> paperList) {
		this.paperList = paperList;
	}

	@Override
	public String toString() {
		return "VenueEntity{" +
			(venueId != 0 ? "venueId=" + venueId + "," : "") +
			(venueName != null ? " venueName=" + venueName + "," : "") +
			(paperList != null ? " paperList=" + paperList + "," : "") +
			"}";
	}

}