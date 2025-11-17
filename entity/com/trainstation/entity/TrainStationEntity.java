package com.trainstation.entity;

import java.io.Serializable;

public class TrainStationEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int trainId;

	private int stationId;

	public int getTrainId() {
		return trainId;
	}

	public void setTrainId(int trainId) {
		this.trainId = trainId;
	}

	public int getStationId() {
		return stationId;
	}

	public void setStationId(int stationId) {
		this.stationId = stationId;
	}

	@Override
	public String toString() {
		return "TrainStationEntity{" +
			(trainId != 0 ? "trainId=" + trainId + "," : "") +
			(stationId != 0 ? "stationId=" + stationId + "," : "") +
			"}";
	}

}