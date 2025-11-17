package com.stationweather.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class StationEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int id;

	private String networkName;

	private String services;

	private String localAuthority;

	private ArrayList<TrainEntity> trainList;

	private ArrayList<WeeklyWeatherEntity> weeklyWeatherList;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNetworkName() {
		return networkName;
	}

	public void setNetworkName(String networkName) {
		this.networkName = networkName;
	}

	public String getServices() {
		return services;
	}

	public void setServices(String services) {
		this.services = services;
	}

	public String getLocalAuthority() {
		return localAuthority;
	}

	public void setLocalAuthority(String localAuthority) {
		this.localAuthority = localAuthority;
	}

	public ArrayList<TrainEntity> getTrainList() {
		return trainList;
	}

	public void setTrainList(ArrayList<TrainEntity> trainList) {
		this.trainList = trainList;
	}

	public ArrayList<WeeklyWeatherEntity> getWeeklyWeatherList() {
		return weeklyWeatherList;
	}

	public void setWeeklyWeatherList(ArrayList<WeeklyWeatherEntity> weeklyWeatherList) {
		this.weeklyWeatherList = weeklyWeatherList;
	}

	@Override
	public String toString() {
		return "StationEntity{" +
			(id != 0 ? "id=" + id + "," : "") +
			(networkName != null ? " networkName=" + networkName + "," : "") +
			(services != null ? " services=" + services + "," : "") +
			(localAuthority != null ? " localAuthority=" + localAuthority + "," : "") +
			(trainList != null ? " trainList=" + trainList + "," : "") +
			(weeklyWeatherList != null ? " weeklyWeatherList=" + weeklyWeatherList + "," : "") +
			"}";
	}

}