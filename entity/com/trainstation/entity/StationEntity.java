package com.trainstation.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class StationEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int stationId;

	private String name;

	private Double annualEntryExit;

	private Double annualInterchanges;

	private Double totalPassengers;

	private String location;

	private String mainServices;

	private int numberOfPlatforms;

	private ArrayList<TrainEntity> trainList;

	public int getStationId() {
		return stationId;
	}

	public void setStationId(int stationId) {
		this.stationId = stationId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Double getAnnualEntryExit() {
		return annualEntryExit;
	}

	public void setAnnualEntryExit(Double annualEntryExit) {
		this.annualEntryExit = annualEntryExit;
	}

	public Double getAnnualInterchanges() {
		return annualInterchanges;
	}

	public void setAnnualInterchanges(Double annualInterchanges) {
		this.annualInterchanges = annualInterchanges;
	}

	public Double getTotalPassengers() {
		return totalPassengers;
	}

	public void setTotalPassengers(Double totalPassengers) {
		this.totalPassengers = totalPassengers;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getMainServices() {
		return mainServices;
	}

	public void setMainServices(String mainServices) {
		this.mainServices = mainServices;
	}

	public int getNumberOfPlatforms() {
		return numberOfPlatforms;
	}

	public void setNumberOfPlatforms(int numberOfPlatforms) {
		this.numberOfPlatforms = numberOfPlatforms;
	}

	public ArrayList<TrainEntity> getTrainList() {
		return trainList;
	}

	public void setTrainList(ArrayList<TrainEntity> trainList) {
		this.trainList = trainList;
	}

	@Override
	public String toString() {
		return "StationEntity{" +
			(stationId != 0 ? "stationId=" + stationId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(annualEntryExit != null ? " annualEntryExit=" + annualEntryExit + "," : "") +
			(annualInterchanges != null ? " annualInterchanges=" + annualInterchanges + "," : "") +
			(totalPassengers != null ? " totalPassengers=" + totalPassengers + "," : "") +
			(location != null ? " location=" + location + "," : "") +
			(mainServices != null ? " mainServices=" + mainServices + "," : "") +
			(numberOfPlatforms != 0 ? "numberOfPlatforms=" + numberOfPlatforms + "," : "") +
			(trainList != null ? " trainList=" + trainList + "," : "") +
			"}";
	}

}