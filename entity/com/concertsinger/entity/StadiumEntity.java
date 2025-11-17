package com.concertsinger.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class StadiumEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int stadiumId;

	private String location;

	private String name;

	private int capacity;

	private int highest;

	private int lowest;

	private int average;

	private ArrayList<ConcertEntity> concertList;

	public int getStadiumId() {
		return stadiumId;
	}

	public void setStadiumId(int stadiumId) {
		this.stadiumId = stadiumId;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getCapacity() {
		return capacity;
	}

	public void setCapacity(int capacity) {
		this.capacity = capacity;
	}

	public int getHighest() {
		return highest;
	}

	public void setHighest(int highest) {
		this.highest = highest;
	}

	public int getLowest() {
		return lowest;
	}

	public void setLowest(int lowest) {
		this.lowest = lowest;
	}

	public int getAverage() {
		return average;
	}

	public void setAverage(int average) {
		this.average = average;
	}

	public ArrayList<ConcertEntity> getConcertList() {
		return concertList;
	}

	public void setConcertList(ArrayList<ConcertEntity> concertList) {
		this.concertList = concertList;
	}

	@Override
	public String toString() {
		return "StadiumEntity{" +
			(stadiumId != 0 ? "stadiumId=" + stadiumId + "," : "") +
			(location != null ? " location=" + location + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(capacity != 0 ? "capacity=" + capacity + "," : "") +
			(highest != 0 ? "highest=" + highest + "," : "") +
			(lowest != 0 ? "lowest=" + lowest + "," : "") +
			(average != 0 ? "average=" + average + "," : "") +
			(concertList != null ? " concertList=" + concertList + "," : "") +
			"}";
	}

}