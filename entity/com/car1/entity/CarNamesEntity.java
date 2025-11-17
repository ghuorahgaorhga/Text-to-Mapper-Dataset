package com.car1.entity;

import java.io.Serializable;

public class CarNamesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int makeId;

	private String model;

	private String make;

	private ModelListEntity modelListEntity;

	private CarsDataEntity carsDataEntity;

	public int getMakeId() {
		return makeId;
	}

	public void setMakeId(int makeId) {
		this.makeId = makeId;
	}

	public String getModel() {
		return model;
	}

	public void setModel(String model) {
		this.model = model;
	}

	public String getMake() {
		return make;
	}

	public void setMake(String make) {
		this.make = make;
	}

	public ModelListEntity getModelListEntity() {
		return modelListEntity;
	}

	public void setModelListEntity(ModelListEntity modelListEntity) {
		this.modelListEntity = modelListEntity;
	}

	public CarsDataEntity getCarsDataEntity() {
		return carsDataEntity;
	}

	public void setCarsDataEntity(CarsDataEntity carsDataEntity) {
		this.carsDataEntity = carsDataEntity;
	}

	@Override
	public String toString() {
		return "CarNamesEntity{" +
			(makeId != 0 ? "makeId=" + makeId + "," : "") +
			(model != null ? " model=" + model + "," : "") +
			(make != null ? " make=" + make + "," : "") +
			(modelListEntity != null ? " modelListEntity=" + modelListEntity + "," : "") +
			(carsDataEntity != null ? " carsDataEntity=" + carsDataEntity + "," : "") +
			"}";
	}

}