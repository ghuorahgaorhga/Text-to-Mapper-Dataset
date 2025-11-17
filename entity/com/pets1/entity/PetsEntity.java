package com.pets1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class PetsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int petID;

	private String petType;

	private int petAge;

	private Double weight;

	private ArrayList<StudentEntity> studentList;

	public int getPetID() {
		return petID;
	}

	public void setPetID(int petID) {
		this.petID = petID;
	}

	public String getPetType() {
		return petType;
	}

	public void setPetType(String petType) {
		this.petType = petType;
	}

	public int getPetAge() {
		return petAge;
	}

	public void setPetAge(int petAge) {
		this.petAge = petAge;
	}

	public Double getWeight() {
		return weight;
	}

	public void setWeight(Double weight) {
		this.weight = weight;
	}

	public ArrayList<StudentEntity> getStudentList() {
		return studentList;
	}

	public void setStudentList(ArrayList<StudentEntity> studentList) {
		this.studentList = studentList;
	}

	@Override
	public String toString() {
		return "PetsEntity{" +
			(petID != 0 ? "petID=" + petID + "," : "") +
			(petType != null ? " petType=" + petType + "," : "") +
			(petAge != 0 ? "petAge=" + petAge + "," : "") +
			(weight != null ? " weight=" + weight + "," : "") +
			(studentList != null ? " studentList=" + studentList + "," : "") +
			"}";
	}

}