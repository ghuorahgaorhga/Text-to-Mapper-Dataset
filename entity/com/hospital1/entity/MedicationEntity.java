package com.hospital1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class MedicationEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int code;

	private String name;

	private String brand;

	private String description;

	private ArrayList<PrescribesEntity> prescribesList;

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

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public ArrayList<PrescribesEntity> getPrescribesList() {
		return prescribesList;
	}

	public void setPrescribesList(ArrayList<PrescribesEntity> prescribesList) {
		this.prescribesList = prescribesList;
	}

	@Override
	public String toString() {
		return "MedicationEntity{" +
			(code != 0 ? "code=" + code + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(brand != null ? " brand=" + brand + "," : "") +
			(description != null ? " description=" + description + "," : "") +
			(prescribesList != null ? " prescribesList=" + prescribesList + "," : "") +
			"}";
	}

}