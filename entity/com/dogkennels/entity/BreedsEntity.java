package com.dogkennels.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class BreedsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String breedCode;

	private String breedName;

	private ArrayList<DogsEntity> dogsList;

	public String getBreedCode() {
		return breedCode;
	}

	public void setBreedCode(String breedCode) {
		this.breedCode = breedCode;
	}

	public String getBreedName() {
		return breedName;
	}

	public void setBreedName(String breedName) {
		this.breedName = breedName;
	}

	public ArrayList<DogsEntity> getDogsList() {
		return dogsList;
	}

	public void setDogsList(ArrayList<DogsEntity> dogsList) {
		this.dogsList = dogsList;
	}

	@Override
	public String toString() {
		return "BreedsEntity{" +
			(breedCode != null ? " breedCode=" + breedCode + "," : "") +
			(breedName != null ? " breedName=" + breedName + "," : "") +
			(dogsList != null ? " dogsList=" + dogsList + "," : "") +
			"}";
	}

}