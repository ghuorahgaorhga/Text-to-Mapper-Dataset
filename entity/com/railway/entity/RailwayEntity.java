package com.railway.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class RailwayEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int railwayId;

	private String railway;

	private String builder;

	private String built;

	private String wheels;

	private String location;

	private String objectNumber;

	private ArrayList<TrainEntity> trainList;

	private RailwayManageEntity railwayManageEntity;

	public int getRailwayId() {
		return railwayId;
	}

	public void setRailwayId(int railwayId) {
		this.railwayId = railwayId;
	}

	public String getRailway() {
		return railway;
	}

	public void setRailway(String railway) {
		this.railway = railway;
	}

	public String getBuilder() {
		return builder;
	}

	public void setBuilder(String builder) {
		this.builder = builder;
	}

	public String getBuilt() {
		return built;
	}

	public void setBuilt(String built) {
		this.built = built;
	}

	public String getWheels() {
		return wheels;
	}

	public void setWheels(String wheels) {
		this.wheels = wheels;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getObjectNumber() {
		return objectNumber;
	}

	public void setObjectNumber(String objectNumber) {
		this.objectNumber = objectNumber;
	}

	public ArrayList<TrainEntity> getTrainList() {
		return trainList;
	}

	public void setTrainList(ArrayList<TrainEntity> trainList) {
		this.trainList = trainList;
	}

	public RailwayManageEntity getRailwayManageEntity() {
		return railwayManageEntity;
	}

	public void setRailwayManageEntity(RailwayManageEntity railwayManageEntity) {
		this.railwayManageEntity = railwayManageEntity;
	}

	@Override
	public String toString() {
		return "RailwayEntity{" +
			(railwayId != 0 ? "railwayId=" + railwayId + "," : "") +
			(railway != null ? " railway=" + railway + "," : "") +
			(builder != null ? " builder=" + builder + "," : "") +
			(built != null ? " built=" + built + "," : "") +
			(wheels != null ? " wheels=" + wheels + "," : "") +
			(location != null ? " location=" + location + "," : "") +
			(objectNumber != null ? " objectNumber=" + objectNumber + "," : "") +
			(trainList != null ? " trainList=" + trainList + "," : "") +
			(railwayManageEntity != null ? " railwayManageEntity=" + railwayManageEntity + "," : "") +
			"}";
	}

}