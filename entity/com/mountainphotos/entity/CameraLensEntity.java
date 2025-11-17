package com.mountainphotos.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CameraLensEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int id;

	private String brand;

	private String name;

	private Double focalLengthMm;

	private Double maxAperture;

	private ArrayList<PhotosEntity> photosList;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Double getFocalLengthMm() {
		return focalLengthMm;
	}

	public void setFocalLengthMm(Double focalLengthMm) {
		this.focalLengthMm = focalLengthMm;
	}

	public Double getMaxAperture() {
		return maxAperture;
	}

	public void setMaxAperture(Double maxAperture) {
		this.maxAperture = maxAperture;
	}

	public ArrayList<PhotosEntity> getPhotosList() {
		return photosList;
	}

	public void setPhotosList(ArrayList<PhotosEntity> photosList) {
		this.photosList = photosList;
	}

	@Override
	public String toString() {
		return "CameraLensEntity{" +
			(id != 0 ? "id=" + id + "," : "") +
			(brand != null ? " brand=" + brand + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(focalLengthMm != null ? " focalLengthMm=" + focalLengthMm + "," : "") +
			(maxAperture != null ? " maxAperture=" + maxAperture + "," : "") +
			(photosList != null ? " photosList=" + photosList + "," : "") +
			"}";
	}

}