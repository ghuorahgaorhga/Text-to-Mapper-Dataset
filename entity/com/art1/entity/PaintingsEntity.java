package com.art1.entity;

import java.io.Serializable;

public class PaintingsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int paintingID;

	private String title;

	private int year;

	private int heightMm;

	private int widthMm;

	private String medium;

	private String mediumOn;

	private String location;

	private int painterID;

	private ArtistsEntity artistsEntity;

	public int getPaintingID() {
		return paintingID;
	}

	public void setPaintingID(int paintingID) {
		this.paintingID = paintingID;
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

	public int getHeightMm() {
		return heightMm;
	}

	public void setHeightMm(int heightMm) {
		this.heightMm = heightMm;
	}

	public int getWidthMm() {
		return widthMm;
	}

	public void setWidthMm(int widthMm) {
		this.widthMm = widthMm;
	}

	public String getMedium() {
		return medium;
	}

	public void setMedium(String medium) {
		this.medium = medium;
	}

	public String getMediumOn() {
		return mediumOn;
	}

	public void setMediumOn(String mediumOn) {
		this.mediumOn = mediumOn;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public int getPainterID() {
		return painterID;
	}

	public void setPainterID(int painterID) {
		this.painterID = painterID;
	}

	public ArtistsEntity getArtistsEntity() {
		return artistsEntity;
	}

	public void setArtistsEntity(ArtistsEntity artistsEntity) {
		this.artistsEntity = artistsEntity;
	}

	@Override
	public String toString() {
		return "PaintingsEntity{" +
			(paintingID != 0 ? "paintingID=" + paintingID + "," : "") +
			(title != null ? " title=" + title + "," : "") +
			(year != 0 ? "year=" + year + "," : "") +
			(heightMm != 0 ? "heightMm=" + heightMm + "," : "") +
			(widthMm != 0 ? "widthMm=" + widthMm + "," : "") +
			(medium != null ? " medium=" + medium + "," : "") +
			(mediumOn != null ? " mediumOn=" + mediumOn + "," : "") +
			(location != null ? " location=" + location + "," : "") +
			(painterID != 0 ? "painterID=" + painterID + "," : "") +
			(artistsEntity != null ? " artistsEntity=" + artistsEntity + "," : "") +
			"}";
	}

}