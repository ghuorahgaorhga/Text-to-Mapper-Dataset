package com.music2.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class AlbumsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int aId;

	private String title;

	private int year;

	private String label;

	private String type;

	private ArrayList<TracklistsEntity> tracklistsList;

	public int getAId() {
		return aId;
	}

	public void setAId(int aId) {
		this.aId = aId;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public int getYear() {
		return year;
	}

	public void setYear(int year) {
		this.year = year;
	}

	public String getLabel() {
		return label;
	}

	public void setLabel(String label) {
		this.label = label;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public ArrayList<TracklistsEntity> getTracklistsList() {
		return tracklistsList;
	}

	public void setTracklistsList(ArrayList<TracklistsEntity> tracklistsList) {
		this.tracklistsList = tracklistsList;
	}

	@Override
	public String toString() {
		return "AlbumsEntity{" +
			(aId != 0 ? "aId=" + aId + "," : "") +
			(title != null ? " title=" + title + "," : "") +
			(year != 0 ? "year=" + year + "," : "") +
			(label != null ? " label=" + label + "," : "") +
			(type != null ? " type=" + type + "," : "") +
			(tracklistsList != null ? " tracklistsList=" + tracklistsList + "," : "") +
			"}";
	}

}