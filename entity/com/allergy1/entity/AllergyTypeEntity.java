package com.allergy1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class AllergyTypeEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String allergy;

	private String allergyType;

	private ArrayList<StudentEntity> studentList;

	public String getAllergy() {
		return allergy;
	}

	public void setAllergy(String allergy) {
		this.allergy = allergy;
	}

	public String getAllergyType() {
		return allergyType;
	}

	public void setAllergyType(String allergyType) {
		this.allergyType = allergyType;
	}

	public ArrayList<StudentEntity> getStudentList() {
		return studentList;
	}

	public void setStudentList(ArrayList<StudentEntity> studentList) {
		this.studentList = studentList;
	}

	@Override
	public String toString() {
		return "AllergyTypeEntity{" +
			(allergy != null ? " allergy=" + allergy + "," : "") +
			(allergyType != null ? " allergyType=" + allergyType + "," : "") +
			(studentList != null ? " studentList=" + studentList + "," : "") +
			"}";
	}

}