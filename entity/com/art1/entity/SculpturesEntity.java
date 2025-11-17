package com.art1.entity;

import java.io.Serializable;

public class SculpturesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int sculptureID;

	private String title;

	private int year;

	private String medium;

	private String location;

	private int sculptorID;

	private ArtistsEntity artistsEntity;

	public int getSculptureID() {
		return sculptureID;
	}

	public void setSculptureID(int sculptureID) {
		this.sculptureID = sculptureID;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public int getYear() {
		return year;
	}

	public void setYear(int year) {
		this.year = year;
	}

	public String getMedium() {
		return medium;
	}

	public void setMedium(String medium) {
		this.medium = medium;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public int getSculptorID() {
		return sculptorID;
	}

	public void setSculptorID(int sculptorID) {
		this.sculptorID = sculptorID;
	}

	public ArtistsEntity getArtistsEntity() {
		return artistsEntity;
	}

	public void setArtistsEntity(ArtistsEntity artistsEntity) {
		this.artistsEntity = artistsEntity;
	}

	@Override
	public String toString() {
		return "SculpturesEntity{" +
			(sculptureID != 0 ? "sculptureID=" + sculptureID + "," : "") +
			(title != null ? " title=" + title + "," : "") +
			(year != 0 ? "year=" + year + "," : "") +
			(medium != null ? " medium=" + medium + "," : "") +
			(location != null ? " location=" + location + "," : "") +
			(sculptorID != 0 ? "sculptorID=" + sculptorID + "," : "") +
			(artistsEntity != null ? " artistsEntity=" + artistsEntity + "," : "") +
			"}";
	}

}