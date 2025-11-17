package com.warehouse1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class WarehousesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int code;

	private String location;

	private int capacity;

	private ArrayList<BoxesEntity> boxesList;

	public int getCode() {
		return code;
	}

	public void setCode(int code) {
		this.code = code;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public int getCapacity() {
		return capacity;
	}

	public void setCapacity(int capacity) {
		this.capacity = capacity;
	}

	public ArrayList<BoxesEntity> getBoxesList() {
		return boxesList;
	}

	public void setBoxesList(ArrayList<BoxesEntity> boxesList) {
		this.boxesList = boxesList;
	}

	@Override
	public String toString() {
		return "WarehousesEntity{" +
			(code != 0 ? "code=" + code + "," : "") +
			(location != null ? " location=" + location + "," : "") +
			(capacity != 0 ? "capacity=" + capacity + "," : "") +
			(boxesList != null ? " boxesList=" + boxesList + "," : "") +
			"}";
	}

}