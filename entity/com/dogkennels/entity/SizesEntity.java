package com.dogkennels.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class SizesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String sizeCode;

	private String sizeDescription;

	private ArrayList<DogsEntity> dogsList;

	public String getSizeCode() {
		return sizeCode;
	}

	public void setSizeCode(String sizeCode) {
		this.sizeCode = sizeCode;
	}

	public String getSizeDescription() {
		return sizeDescription;
	}

	public void setSizeDescription(String sizeDescription) {
		this.sizeDescription = sizeDescription;
	}

	public ArrayList<DogsEntity> getDogsList() {
		return dogsList;
	}

	public void setDogsList(ArrayList<DogsEntity> dogsList) {
		this.dogsList = dogsList;
	}

	@Override
	public String toString() {
		return "SizesEntity{" +
			(sizeCode != null ? " sizeCode=" + sizeCode + "," : "") +
			(sizeDescription != null ? " sizeDescription=" + sizeDescription + "," : "") +
			(dogsList != null ? " dogsList=" + dogsList + "," : "") +
			"}";
	}

}