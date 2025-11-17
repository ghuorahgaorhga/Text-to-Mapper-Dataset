package com.imdb.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ProducerEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int pid;

	private String gender;

	private String name;

	private String nationality;

	private String birthCity;

	private int birthYear;

	private ArrayList<MadeByEntity> madeByList;

	public int getPid() {
		return pid;
	}

	public void setPid(int pid) {
		this.pid = pid;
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

	public ArrayList<MadeByEntity> getMadeByList() {
		return madeByList;
	}

	public void setMadeByList(ArrayList<MadeByEntity> madeByList) {
		this.madeByList = madeByList;
	}

	@Override
	public String toString() {
		return "ProducerEntity{" +
			(pid != 0 ? "pid=" + pid + "," : "") +
			(gender != null ? " gender=" + gender + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(nationality != null ? " nationality=" + nationality + "," : "") +
			(birthCity != null ? " birthCity=" + birthCity + "," : "") +
			(birthYear != 0 ? "birthYear=" + birthYear + "," : "") +
			(madeByList != null ? " madeByList=" + madeByList + "," : "") +
			"}";
	}

}