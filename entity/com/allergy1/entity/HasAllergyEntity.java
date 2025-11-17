package com.allergy1.entity;

import java.io.Serializable;

public class HasAllergyEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int stuID;

	private String allergy;

	public int getStuID() {
		return stuID;
	}

	public void setStuID(int stuID) {
		this.stuID = stuID;
	}

	public String getAllergy() {
		return allergy;
	}

	public void setAllergy(String allergy) {
		this.allergy = allergy;
	}

	@Override
	public String toString() {
		return "HasAllergyEntity{" +
			(stuID != 0 ? "stuID=" + stuID + "," : "") +
			(allergy != null ? " allergy=" + allergy + "," : "") +
			"}";
	}

}