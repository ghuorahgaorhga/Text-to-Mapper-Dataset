package com.museumvisit.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class MuseumEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int museumId;

	private String name;

	private int numOfStaff;

	private String openYear;

	private ArrayList<VisitEntity> visitList;

	public int getMuseumId() {
		return museumId;
	}

	public void setMuseumId(int museumId) {
		this.museumId = museumId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getNumOfStaff() {
		return numOfStaff;
	}

	public void setNumOfStaff(int numOfStaff) {
		this.numOfStaff = numOfStaff;
	}

	public String getOpenYear() {
		return openYear;
	}

	public void setOpenYear(String openYear) {
		this.openYear = openYear;
	}

	public ArrayList<VisitEntity> getVisitList() {
		return visitList;
	}

	public void setVisitList(ArrayList<VisitEntity> visitList) {
		this.visitList = visitList;
	}

	@Override
	public String toString() {
		return "MuseumEntity{" +
			(museumId != 0 ? "museumId=" + museumId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(numOfStaff != 0 ? "numOfStaff=" + numOfStaff + "," : "") +
			(openYear != null ? " openYear=" + openYear + "," : "") +
			(visitList != null ? " visitList=" + visitList + "," : "") +
			"}";
	}

}