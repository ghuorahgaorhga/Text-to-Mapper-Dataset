package com.music2.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class BandEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int id;

	private String firstname;

	private String lastname;

	private ArrayList<InstrumentsEntity> instrumentsList;

	private ArrayList<PerformanceEntity> performanceList;

	private ArrayList<VocalsEntity> vocalsList;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getFirstname() {
		return firstname;
	}

	public void setFirstname(String firstname) {
		this.firstname = firstname;
	}

	public String getLastname() {
		return lastname;
	}

	public void setLastname(String lastname) {
		this.lastname = lastname;
	}

	public ArrayList<InstrumentsEntity> getInstrumentsList() {
		return instrumentsList;
	}

	public void setInstrumentsList(ArrayList<InstrumentsEntity> instrumentsList) {
		this.instrumentsList = instrumentsList;
	}

	public ArrayList<PerformanceEntity> getPerformanceList() {
		return performanceList;
	}

	public void setPerformanceList(ArrayList<PerformanceEntity> performanceList) {
		this.performanceList = performanceList;
	}

	public ArrayList<VocalsEntity> getVocalsList() {
		return vocalsList;
	}

	public void setVocalsList(ArrayList<VocalsEntity> vocalsList) {
		this.vocalsList = vocalsList;
	}

	@Override
	public String toString() {
		return "BandEntity{" +
			(id != 0 ? "id=" + id + "," : "") +
			(firstname != null ? " firstname=" + firstname + "," : "") +
			(lastname != null ? " lastname=" + lastname + "," : "") +
			(instrumentsList != null ? " instrumentsList=" + instrumentsList + "," : "") +
			(performanceList != null ? " performanceList=" + performanceList + "," : "") +
			(vocalsList != null ? " vocalsList=" + vocalsList + "," : "") +
			"}";
	}

}