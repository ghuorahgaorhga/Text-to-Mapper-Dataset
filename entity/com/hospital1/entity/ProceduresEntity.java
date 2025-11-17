package com.hospital1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ProceduresEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int code;

	private String name;

	private Double cost;

	private ArrayList<TrainedInEntity> trainedInList;

	private UndergoesEntity undergoesEntity;

	public int getCode() {
		return code;
	}

	public void setCode(int code) {
		this.code = code;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Double getCost() {
		return cost;
	}

	public void setCost(Double cost) {
		this.cost = cost;
	}

	public ArrayList<TrainedInEntity> getTrainedInList() {
		return trainedInList;
	}

	public void setTrainedInList(ArrayList<TrainedInEntity> trainedInList) {
		this.trainedInList = trainedInList;
	}

	public UndergoesEntity getUndergoesEntity() {
		return undergoesEntity;
	}

	public void setUndergoesEntity(UndergoesEntity undergoesEntity) {
		this.undergoesEntity = undergoesEntity;
	}

	@Override
	public String toString() {
		return "ProceduresEntity{" +
			(code != 0 ? "code=" + code + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(cost != null ? " cost=" + cost + "," : "") +
			(trainedInList != null ? " trainedInList=" + trainedInList + "," : "") +
			(undergoesEntity != null ? " undergoesEntity=" + undergoesEntity + "," : "") +
			"}";
	}

}