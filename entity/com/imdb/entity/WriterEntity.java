package com.imdb.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class WriterEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int wid;

	private String gender;

	private int name;

	private int nationality;

	private int numOfEpisodes;

	private String birthCity;

	private int birthYear;

	private ArrayList<WrittenByEntity> writtenByList;

	public int getWid() {
		return wid;
	}

	public void setWid(int wid) {
		this.wid = wid;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public int getName() {
		return name;
	}

	public void setName(int name) {
		this.name = name;
	}

	public int getNationality() {
		return nationality;
	}

	public void setNationality(int nationality) {
		this.nationality = nationality;
	}

	public int getNumOfEpisodes() {
		return numOfEpisodes;
	}

	public void setNumOfEpisodes(int numOfEpisodes) {
		this.numOfEpisodes = numOfEpisodes;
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

	public ArrayList<WrittenByEntity> getWrittenByList() {
		return writtenByList;
	}

	public void setWrittenByList(ArrayList<WrittenByEntity> writtenByList) {
		this.writtenByList = writtenByList;
	}

	@Override
	public String toString() {
		return "WriterEntity{" +
			(wid != 0 ? "wid=" + wid + "," : "") +
			(gender != null ? " gender=" + gender + "," : "") +
			(name != 0 ? "name=" + name + "," : "") +
			(nationality != 0 ? "nationality=" + nationality + "," : "") +
			(numOfEpisodes != 0 ? "numOfEpisodes=" + numOfEpisodes + "," : "") +
			(birthCity != null ? " birthCity=" + birthCity + "," : "") +
			(birthYear != 0 ? "birthYear=" + birthYear + "," : "") +
			(writtenByList != null ? " writtenByList=" + writtenByList + "," : "") +
			"}";
	}

}