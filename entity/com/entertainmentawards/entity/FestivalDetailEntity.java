package com.entertainmentawards.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class FestivalDetailEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int festivalId;

	private String festivalName;

	private String chairName;

	private String location;

	private int year;

	private int numOfAudience;

	private ArrayList<NominationEntity> nominationList;

	public int getFestivalId() {
		return festivalId;
	}

	public void setFestivalId(int festivalId) {
		this.festivalId = festivalId;
	}

	public String getFestivalName() {
		return festivalName;
	}

	public void setFestivalName(String festivalName) {
		this.festivalName = festivalName;
	}

	public String getChairName() {
		return chairName;
	}

	public void setChairName(String chairName) {
		this.chairName = chairName;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public int getYear() {
		return year;
	}

	public void setYear(int year) {
		this.year = year;
	}

	public int getNumOfAudience() {
		return numOfAudience;
	}

	public void setNumOfAudience(int numOfAudience) {
		this.numOfAudience = numOfAudience;
	}

	public ArrayList<NominationEntity> getNominationList() {
		return nominationList;
	}

	public void setNominationList(ArrayList<NominationEntity> nominationList) {
		this.nominationList = nominationList;
	}

	@Override
	public String toString() {
		return "FestivalDetailEntity{" +
			(festivalId != 0 ? "festivalId=" + festivalId + "," : "") +
			(festivalName != null ? " festivalName=" + festivalName + "," : "") +
			(chairName != null ? " chairName=" + chairName + "," : "") +
			(location != null ? " location=" + location + "," : "") +
			(year != 0 ? "year=" + year + "," : "") +
			(numOfAudience != 0 ? "numOfAudience=" + numOfAudience + "," : "") +
			(nominationList != null ? " nominationList=" + nominationList + "," : "") +
			"}";
	}

}