package com.formula1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class DriversEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int driverId;

	private String driverRef;

	private String number;

	private String code;

	private String forename;

	private String surname;

	private String dob;

	private String nationality;

	private String url;

	private ArrayList<ResultsEntity> resultsList;

	private ArrayList<DriverstandingsEntity> driverstandingsList;

	private ArrayList<QualifyingEntity> qualifyingList;

	private ArrayList<PitstopsEntity> pitstopsList;

	private ArrayList<LaptimesEntity> laptimesList;

	public int getDriverId() {
		return driverId;
	}

	public void setDriverId(int driverId) {
		this.driverId = driverId;
	}

	public String getDriverRef() {
		return driverRef;
	}

	public void setDriverRef(String driverRef) {
		this.driverRef = driverRef;
	}

	public String getNumber() {
		return number;
	}

	public void setNumber(String number) {
		this.number = number;
	}

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public String getForename() {
		return forename;
	}

	public void setForename(String forename) {
		this.forename = forename;
	}

	public String getSurname() {
		return surname;
	}

	public void setSurname(String surname) {
		this.surname = surname;
	}

	public String getDob() {
		return dob;
	}

	public void setDob(String dob) {
		this.dob = dob;
	}

	public String getNationality() {
		return nationality;
	}

	public void setNationality(String nationality) {
		this.nationality = nationality;
	}

	public String getUrl() {
		return url;
	}

	public void setUrl(String url) {
		this.url = url;
	}

	public ArrayList<ResultsEntity> getResultsList() {
		return resultsList;
	}

	public void setResultsList(ArrayList<ResultsEntity> resultsList) {
		this.resultsList = resultsList;
	}

	public ArrayList<DriverstandingsEntity> getDriverstandingsList() {
		return driverstandingsList;
	}

	public void setDriverstandingsList(ArrayList<DriverstandingsEntity> driverstandingsList) {
		this.driverstandingsList = driverstandingsList;
	}

	public ArrayList<QualifyingEntity> getQualifyingList() {
		return qualifyingList;
	}

	public void setQualifyingList(ArrayList<QualifyingEntity> qualifyingList) {
		this.qualifyingList = qualifyingList;
	}

	public ArrayList<PitstopsEntity> getPitstopsList() {
		return pitstopsList;
	}

	public void setPitstopsList(ArrayList<PitstopsEntity> pitstopsList) {
		this.pitstopsList = pitstopsList;
	}

	public ArrayList<LaptimesEntity> getLaptimesList() {
		return laptimesList;
	}

	public void setLaptimesList(ArrayList<LaptimesEntity> laptimesList) {
		this.laptimesList = laptimesList;
	}

	@Override
	public String toString() {
		return "DriversEntity{" +
			(driverId != 0 ? "driverId=" + driverId + "," : "") +
			(driverRef != null ? " driverRef=" + driverRef + "," : "") +
			(number != null ? " number=" + number + "," : "") +
			(code != null ? " code=" + code + "," : "") +
			(forename != null ? " forename=" + forename + "," : "") +
			(surname != null ? " surname=" + surname + "," : "") +
			(dob != null ? " dob=" + dob + "," : "") +
			(nationality != null ? " nationality=" + nationality + "," : "") +
			(url != null ? " url=" + url + "," : "") +
			(resultsList != null ? " resultsList=" + resultsList + "," : "") +
			(driverstandingsList != null ? " driverstandingsList=" + driverstandingsList + "," : "") +
			(qualifyingList != null ? " qualifyingList=" + qualifyingList + "," : "") +
			(pitstopsList != null ? " pitstopsList=" + pitstopsList + "," : "") +
			(laptimesList != null ? " laptimesList=" + laptimesList + "," : "") +
			"}";
	}

}