package com.pets1.entity;

import java.io.Serializable;

public class HasPetEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int stuID;

	private int petID;

	public int getStuID() {
		return stuID;
	}

	public void setStuID(int stuID) {
		this.stuID = stuID;
	}

	public int getPetID() {
		return petID;
	}

	public void setPetID(int petID) {
		this.petID = petID;
	}

	@Override
	public String toString() {
		return "HasPetEntity{" +
			(stuID != 0 ? "stuID=" + stuID + "," : "") +
			(petID != 0 ? "petID=" + petID + "," : "") +
			"}";
	}

}