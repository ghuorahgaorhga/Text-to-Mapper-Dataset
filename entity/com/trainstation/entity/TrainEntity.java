package com.trainstation.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class TrainEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int trainId;

	private String name;

	private String time;

	private String service;

	private ArrayList<StationEntity> stationList;

	public int getTrainId() {
		return trainId;
	}

	public void setTrainId(int trainId) {
		this.trainId = trainId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getTime() {
		return time;
	}

	public void setTime(String time) {
		this.time = time;
	}

	public String getService() {
		return service;
	}

	public void setService(String service) {
		this.service = service;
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
			(trainId != 0 ? "trainId=" + trainId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(time != null ? " time=" + time + "," : "") +
			(service != null ? " service=" + service + "," : "") +
			(stationList != null ? " stationList=" + stationList + "," : "") +
			"}";
	}

}