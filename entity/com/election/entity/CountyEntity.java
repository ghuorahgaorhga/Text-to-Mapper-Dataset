package com.election.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CountyEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int countyId;

	private String countyName;

	private Double population;

	private String zipCode;

	private ArrayList<ElectionEntity> electionList;

	public int getCountyId() {
		return countyId;
	}

	public void setCountyId(int countyId) {
		this.countyId = countyId;
	}

	public String getCountyName() {
		return countyName;
	}

	public void setCountyName(String countyName) {
		this.countyName = countyName;
	}

	public Double getPopulation() {
		return population;
	}

	public void setPopulation(Double population) {
		this.population = population;
	}

	public String getZipCode() {
		return zipCode;
	}

	public void setZipCode(String zipCode) {
		this.zipCode = zipCode;
	}

	public ArrayList<ElectionEntity> getElectionList() {
		return electionList;
	}

	public void setElectionList(ArrayList<ElectionEntity> electionList) {
		this.electionList = electionList;
	}

	@Override
	public String toString() {
		return "CountyEntity{" +
			(countyId != 0 ? "countyId=" + countyId + "," : "") +
			(countyName != null ? " countyName=" + countyName + "," : "") +
			(population != null ? " population=" + population + "," : "") +
			(zipCode != null ? " zipCode=" + zipCode + "," : "") +
			(electionList != null ? " electionList=" + electionList + "," : "") +
			"}";
	}

}