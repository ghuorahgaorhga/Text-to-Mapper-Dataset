package com.racetrack.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class TrackEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int trackId;

	private String name;

	private String location;

	private Double seating;

	private Double yearOpened;

	private ArrayList<RaceEntity> raceList;

	public int getTrackId() {
		return trackId;
	}

	public void setTrackId(int trackId) {
		this.trackId = trackId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public Double getSeating() {
		return seating;
	}

	public void setSeating(Double seating) {
		this.seating = seating;
	}

	public Double getYearOpened() {
		return yearOpened;
	}

	public void setYearOpened(Double yearOpened) {
		this.yearOpened = yearOpened;
	}

	public ArrayList<RaceEntity> getRaceList() {
		return raceList;
	}

	public void setRaceList(ArrayList<RaceEntity> raceList) {
		this.raceList = raceList;
	}

	@Override
	public String toString() {
		return "TrackEntity{" +
			(trackId != 0 ? "trackId=" + trackId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(location != null ? " location=" + location + "," : "") +
			(seating != null ? " seating=" + seating + "," : "") +
			(yearOpened != null ? " yearOpened=" + yearOpened + "," : "") +
			(raceList != null ? " raceList=" + raceList + "," : "") +
			"}";
	}

}