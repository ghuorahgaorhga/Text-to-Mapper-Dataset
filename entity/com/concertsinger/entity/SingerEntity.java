package com.concertsinger.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class SingerEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int singerId;

	private String name;

	private String country;

	private String songName;

	private String songReleaseYear;

	private int age;

	private boolean isMale;

	private ArrayList<ConcertEntity> concertList;

	public int getSingerId() {
		return singerId;
	}

	public void setSingerId(int singerId) {
		this.singerId = singerId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public String getSongName() {
		return songName;
	}

	public void setSongName(String songName) {
		this.songName = songName;
	}

	public String getSongReleaseYear() {
		return songReleaseYear;
	}

	public void setSongReleaseYear(String songReleaseYear) {
		this.songReleaseYear = songReleaseYear;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public boolean getIsMale() {
		return isMale;
	}

	public void setIsMale(boolean isMale) {
		this.isMale = isMale;
	}

	public ArrayList<ConcertEntity> getConcertList() {
		return concertList;
	}

	public void setConcertList(ArrayList<ConcertEntity> concertList) {
		this.concertList = concertList;
	}

	@Override
	public String toString() {
		return "SingerEntity{" +
			(singerId != 0 ? "singerId=" + singerId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(country != null ? " country=" + country + "," : "") +
			(songName != null ? " songName=" + songName + "," : "") +
			(songReleaseYear != null ? " songReleaseYear=" + songReleaseYear + "," : "") +
			(age != 0 ? "age=" + age + "," : "") +
			(isMale != false ? "isMale=" + isMale + "," : "") +
			(concertList != null ? " concertList=" + concertList + "," : "") +
			"}";
	}

}