package com.railway.entity;

import java.io.Serializable;

public class TrainEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int trainId;

	private String trainNum;

	private String name;

	private String from;

	private String arrival;

	private int railwayId;

	private RailwayEntity railwayEntity;

	public int getTrainId() {
		return trainId;
	}

	public void setTrainId(int trainId) {
		this.trainId = trainId;
	}

	public String getTrainNum() {
		return trainNum;
	}

	public void setTrainNum(String trainNum) {
		this.trainNum = trainNum;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getFrom() {
		return from;
	}

	public void setFrom(String from) {
		this.from = from;
	}

	public String getArrival() {
		return arrival;
	}

	public void setArrival(String arrival) {
		this.arrival = arrival;
	}

	public int getRailwayId() {
		return railwayId;
	}

	public void setRailwayId(int railwayId) {
		this.railwayId = railwayId;
	}

	public RailwayEntity getRailwayEntity() {
		return railwayEntity;
	}

	public void setRailwayEntity(RailwayEntity railwayEntity) {
		this.railwayEntity = railwayEntity;
	}

	@Override
	public String toString() {
		return "TrainEntity{" +
			(trainId != 0 ? "trainId=" + trainId + "," : "") +
			(trainNum != null ? " trainNum=" + trainNum + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(from != null ? " from=" + from + "," : "") +
			(arrival != null ? " arrival=" + arrival + "," : "") +
			(railwayId != 0 ? "railwayId=" + railwayId + "," : "") +
			(railwayEntity != null ? " railwayEntity=" + railwayEntity + "," : "") +
			"}";
	}

}