package com.car1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ModelListEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int modelId;

	private int maker;

	private String model;

	private CarMakersEntity carMakersEntity;

	private ArrayList<CarNamesEntity> carNamesList;

	public int getModelId() {
		return modelId;
	}

	public void setModelId(int modelId) {
		this.modelId = modelId;
	}

	public int getMaker() {
		return maker;
	}

	public void setMaker(int maker) {
		this.maker = maker;
	}

	public String getModel() {
		return model;
	}

	public void setModel(String model) {
		this.model = model;
	}

	public CarMakersEntity getCarMakersEntity() {
		return carMakersEntity;
	}

	public void setCarMakersEntity(CarMakersEntity carMakersEntity) {
		this.carMakersEntity = carMakersEntity;
	}

	public ArrayList<CarNamesEntity> getCarNamesList() {
		return carNamesList;
	}

	public void setCarNamesList(ArrayList<CarNamesEntity> carNamesList) {
		this.carNamesList = carNamesList;
	}

	@Override
	public String toString() {
		return "ModelListEntity{" +
			(modelId != 0 ? "modelId=" + modelId + "," : "") +
			(maker != 0 ? "maker=" + maker + "," : "") +
			(model != null ? " model=" + model + "," : "") +
			(carMakersEntity != null ? " carMakersEntity=" + carMakersEntity + "," : "") +
			(carNamesList != null ? " carNamesList=" + carNamesList + "," : "") +
			"}";
	}

}