package com.mountainphotos.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class MountainEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int id;

	private String name;

	private Double height;

	private Double prominence;

	private String range;

	private String country;

	private ArrayList<PhotosEntity> photosList;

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

	public Double getHeight() {
		return height;
	}

	public void setHeight(Double height) {
		this.height = height;
	}

	public Double getProminence() {
		return prominence;
	}

	public void setProminence(Double prominence) {
		this.prominence = prominence;
	}

	public String getRange() {
		return range;
	}

	public void setRange(String range) {
		this.range = range;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public ArrayList<PhotosEntity> getPhotosList() {
		return photosList;
	}

	public void setPhotosList(ArrayList<PhotosEntity> photosList) {
		this.photosList = photosList;
	}

	@Override
	public String toString() {
		return "MountainEntity{" +
			(id != 0 ? "id=" + id + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(height != null ? " height=" + height + "," : "") +
			(prominence != null ? " prominence=" + prominence + "," : "") +
			(range != null ? " range=" + range + "," : "") +
			(country != null ? " country=" + country + "," : "") +
			(photosList != null ? " photosList=" + photosList + "," : "") +
			"}";
	}

}