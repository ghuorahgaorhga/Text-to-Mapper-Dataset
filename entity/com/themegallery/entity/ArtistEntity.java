package com.themegallery.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ArtistEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int artistId;

	private String name;

	private String country;

	private int yearJoin;

	private int age;

	private ArrayList<ExhibitionEntity> exhibitionList;

	public int getArtistId() {
		return artistId;
	}

	public void setArtistId(int artistId) {
		this.artistId = artistId;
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

	public int getYearJoin() {
		return yearJoin;
	}

	public void setYearJoin(int yearJoin) {
		this.yearJoin = yearJoin;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public ArrayList<ExhibitionEntity> getExhibitionList() {
		return exhibitionList;
	}

	public void setExhibitionList(ArrayList<ExhibitionEntity> exhibitionList) {
		this.exhibitionList = exhibitionList;
	}

	@Override
	public String toString() {
		return "ArtistEntity{" +
			(artistId != 0 ? "artistId=" + artistId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(country != null ? " country=" + country + "," : "") +
			(yearJoin != 0 ? "yearJoin=" + yearJoin + "," : "") +
			(age != 0 ? "age=" + age + "," : "") +
			(exhibitionList != null ? " exhibitionList=" + exhibitionList + "," : "") +
			"}";
	}

}