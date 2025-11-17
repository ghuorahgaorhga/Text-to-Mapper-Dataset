package com.car1.entity;

import java.io.Serializable;

public class CarsDataEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int id;

	private Double mPG;

	private int cylinders;

	private Double edispl;

	private String horsepower;

	private int weight;

	private Double accelerate;

	private int year;

	private CarNamesEntity carNamesEntity;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public Double getmPG() {
		return mPG;
	}

	public void setmPG(Double mPG) {
		this.mPG = mPG;
	}

	public int getCylinders() {
		return cylinders;
	}

	public void setCylinders(int cylinders) {
		this.cylinders = cylinders;
	}

	public Double getEdispl() {
		return edispl;
	}

	public void setEdispl(Double edispl) {
		this.edispl = edispl;
	}

	public String getHorsepower() {
		return horsepower;
	}

	public void setHorsepower(String horsepower) {
		this.horsepower = horsepower;
	}

	public int getWeight() {
		return weight;
	}

	public void setWeight(int weight) {
		this.weight = weight;
	}

	public Double getAccelerate() {
		return accelerate;
	}

	public void setAccelerate(Double accelerate) {
		this.accelerate = accelerate;
	}

	public int getYear() {
		return year;
	}

	public void setYear(int year) {
		this.year = year;
	}

	public CarNamesEntity getCarNamesEntity() {
		return carNamesEntity;
	}

	public void setCarNamesEntity(CarNamesEntity carNamesEntity) {
		this.carNamesEntity = carNamesEntity;
	}

	@Override
	public String toString() {
		return "CarsDataEntity{" +
			(id != 0 ? "id=" + id + "," : "") +
			(mPG != null ? " mPG=" + mPG + "," : "") +
			(cylinders != 0 ? "cylinders=" + cylinders + "," : "") +
			(edispl != null ? " edispl=" + edispl + "," : "") +
			(horsepower != null ? " horsepower=" + horsepower + "," : "") +
			(weight != 0 ? "weight=" + weight + "," : "") +
			(accelerate != null ? " accelerate=" + accelerate + "," : "") +
			(year != 0 ? "year=" + year + "," : "") +
			(carNamesEntity != null ? " carNamesEntity=" + carNamesEntity + "," : "") +
			"}";
	}

}