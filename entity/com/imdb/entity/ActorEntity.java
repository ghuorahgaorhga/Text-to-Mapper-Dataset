package com.imdb.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ActorEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int aid;

	private String gender;

	private String name;

	private String nationality;

	private String birthCity;

	private int birthYear;

	private ArrayList<CastEntity> castList;

	public int getAid() {
		return aid;
	}

	public void setAid(int aid) {
		this.aid = aid;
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

	public ArrayList<CastEntity> getCastList() {
		return castList;
	}

	public void setCastList(ArrayList<CastEntity> castList) {
		this.castList = castList;
	}

	@Override
	public String toString() {
		return "ActorEntity{" +
			(aid != 0 ? "aid=" + aid + "," : "") +
			(gender != null ? " gender=" + gender + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(nationality != null ? " nationality=" + nationality + "," : "") +
			(birthCity != null ? " birthCity=" + birthCity + "," : "") +
			(birthYear != 0 ? "birthYear=" + birthYear + "," : "") +
			(castList != null ? " castList=" + castList + "," : "") +
			"}";
	}

}