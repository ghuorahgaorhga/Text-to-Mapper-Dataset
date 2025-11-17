package com.imdb.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class DirectorEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int did;

	private String gender;

	private String name;

	private String nationality;

	private String birthCity;

	private int birthYear;

	private ArrayList<DirectedByEntity> directedByList;

	public int getDid() {
		return did;
	}

	public void setDid(int did) {
		this.did = did;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getNationality() {
		return nationality;
	}

	public void setNationality(String nationality) {
		this.nationality = nationality;
	}

	public String getBirthCity() {
		return birthCity;
	}

	public void setBirthCity(String birthCity) {
		this.birthCity = birthCity;
	}

	public int getBirthYear() {
		return birthYear;
	}

	public void setBirthYear(int birthYear) {
		this.birthYear = birthYear;
	}

	public ArrayList<DirectedByEntity> getDirectedByList() {
		return directedByList;
	}

	public void setDirectedByList(ArrayList<DirectedByEntity> directedByList) {
		this.directedByList = directedByList;
	}

	@Override
	public String toString() {
		return "DirectorEntity{" +
			(did != 0 ? "did=" + did + "," : "") +
			(gender != null ? " gender=" + gender + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(nationality != null ? " nationality=" + nationality + "," : "") +
			(birthCity != null ? " birthCity=" + birthCity + "," : "") +
			(birthYear != 0 ? "birthYear=" + birthYear + "," : "") +
			(directedByList != null ? " directedByList=" + directedByList + "," : "") +
			"}";
	}

}