package com.stationweather.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class TrainEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int id;

	private int trainNumber;

	private String name;

	private String origin;

	private String destination;

	private String time;

	private String interval;

	private ArrayList<StationEntity> stationList;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getTrainNumber() {
		return trainNumber;
	}

	public void setTrainNumber(int trainNumber) {
		this.trainNumber = trainNumber;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getOrigin() {
		return origin;
	}

	public void setOrigin(String origin) {
		this.origin = origin;
	}

	public String getDestination() {
		return destination;
	}

	public void setDestination(String destination) {
		this.destination = destination;
	}

	public String getTime() {
		return time;
	}

	public void setTime(String time) {
		this.time = time;
	}

	public String getInterval() {
		return interval;
	}

	public void setInterval(String interval) {
		this.interval = interval;
	}

	public ArrayList<StationEntity> getStationList() {
		return stationList;
	}

	public void setStationList(ArrayList<StationEntity> stationList) {
		this.stationList = stationList;
	}

	@Override
	public String toString() {
		return "TrainEntity{" +
			(id != 0 ? "id=" + id + "," : "") +
			(trainNumber != 0 ? "trainNumber=" + trainNumber + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(origin != null ? " origin=" + origin + "," : "") +
			(destination != null ? " destination=" + destination + "," : "") +
			(time != null ? " time=" + time + "," : "") +
			(interval != null ? " interval=" + interval + "," : "") +
			(stationList != null ? " stationList=" + stationList + "," : "") +
			"}";
	}

}