package com.formula1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class RacesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int raceId;

	private int year;

	private int round;

	private int circuitId;

	private String name;

	private String date;

	private String time;

	private String url;

	private CircuitsEntity circuitsEntity;

	private ArrayList<ConstructorstandingsEntity> constructorstandingsList;

	private ArrayList<ResultsEntity> resultsList;

	private ArrayList<DriverstandingsEntity> driverstandingsList;

	private ArrayList<ConstructorresultsEntity> constructorresultsList;

	private ArrayList<QualifyingEntity> qualifyingList;

	private ArrayList<PitstopsEntity> pitstopsList;

	private ArrayList<LaptimesEntity> laptimesList;

	public int getRaceId() {
		return raceId;
	}

	public void setRaceId(int raceId) {
		this.raceId = raceId;
	}

	public int getYear() {
		return year;
	}

	public void setYear(int year) {
		this.year = year;
	}

	public int getRound() {
		return round;
	}

	public void setRound(int round) {
		this.round = round;
	}

	public int getCircuitId() {
		return circuitId;
	}

	public void setCircuitId(int circuitId) {
		this.circuitId = circuitId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public String getTime() {
		return time;
	}

	public void setTime(String time) {
		this.time = time;
	}

	public String getUrl() {
		return url;
	}

	public void setUrl(String url) {
		this.url = url;
	}

	public CircuitsEntity getCircuitsEntity() {
		return circuitsEntity;
	}

	public void setCircuitsEntity(CircuitsEntity circuitsEntity) {
		this.circuitsEntity = circuitsEntity;
	}

	public ArrayList<ConstructorstandingsEntity> getConstructorstandingsList() {
		return constructorstandingsList;
	}

	public void setConstructorstandingsList(ArrayList<ConstructorstandingsEntity> constructorstandingsList) {
		this.constructorstandingsList = constructorstandingsList;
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

	public ArrayList<ConstructorresultsEntity> getConstructorresultsList() {
		return constructorresultsList;
	}

	public void setConstructorresultsList(ArrayList<ConstructorresultsEntity> constructorresultsList) {
		this.constructorresultsList = constructorresultsList;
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
		return "RacesEntity{" +
			(raceId != 0 ? "raceId=" + raceId + "," : "") +
			(year != 0 ? "year=" + year + "," : "") +
			(round != 0 ? "round=" + round + "," : "") +
			(circuitId != 0 ? "circuitId=" + circuitId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(date != null ? " date=" + date + "," : "") +
			(time != null ? " time=" + time + "," : "") +
			(url != null ? " url=" + url + "," : "") +
			(circuitsEntity != null ? " circuitsEntity=" + circuitsEntity + "," : "") +
			(constructorstandingsList != null ? " constructorstandingsList=" + constructorstandingsList + "," : "") +
			(resultsList != null ? " resultsList=" + resultsList + "," : "") +
			(driverstandingsList != null ? " driverstandingsList=" + driverstandingsList + "," : "") +
			(constructorresultsList != null ? " constructorresultsList=" + constructorresultsList + "," : "") +
			(qualifyingList != null ? " qualifyingList=" + qualifyingList + "," : "") +
			(pitstopsList != null ? " pitstopsList=" + pitstopsList + "," : "") +
			(laptimesList != null ? " laptimesList=" + laptimesList + "," : "") +
			"}";
	}

}