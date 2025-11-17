package com.companyoffice.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class BuildingsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int id;

	private String name;

	private String city;

	private int height;

	private int stories;

	private String status;

	private ArrayList<OfficeLocationsEntity> officeLocationsList;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public int getHeight() {
		return height;
	}

	public void setHeight(int height) {
		this.height = height;
	}

	public int getStories() {
		return stories;
	}

	public void setStories(int stories) {
		this.stories = stories;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public ArrayList<OfficeLocationsEntity> getOfficeLocationsList() {
		return officeLocationsList;
	}

	public void setOfficeLocationsList(ArrayList<OfficeLocationsEntity> officeLocationsList) {
		this.officeLocationsList = officeLocationsList;
	}

	@Override
	public String toString() {
		return "BuildingsEntity{" +
			(id != 0 ? "id=" + id + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(city != null ? " city=" + city + "," : "") +
			(height != 0 ? "height=" + height + "," : "") +
			(stories != 0 ? "stories=" + stories + "," : "") +
			(status != null ? " status=" + status + "," : "") +
			(officeLocationsList != null ? " officeLocationsList=" + officeLocationsList + "," : "") +
			"}";
	}

}