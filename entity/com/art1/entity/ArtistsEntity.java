package com.art1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ArtistsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int artistID;

	private String lname;

	private String fname;

	private int birthYear;

	private int deathYear;

	private ArrayList<PaintingsEntity> paintingsList;

	private ArrayList<SculpturesEntity> sculpturesList;

	public int getArtistID() {
		return artistID;
	}

	public void setArtistID(int artistID) {
		this.artistID = artistID;
	}

	public String getLname() {
		return lname;
	}

	public void setLname(String lname) {
		this.lname = lname;
	}

	public String getFname() {
		return fname;
	}

	public void setFname(String fname) {
		this.fname = fname;
	}

	public int getBirthYear() {
		return birthYear;
	}

	public void setBirthYear(int birthYear) {
		this.birthYear = birthYear;
	}

	public int getDeathYear() {
		return deathYear;
	}

	public void setDeathYear(int deathYear) {
		this.deathYear = deathYear;
	}

	public ArrayList<PaintingsEntity> getPaintingsList() {
		return paintingsList;
	}

	public void setPaintingsList(ArrayList<PaintingsEntity> paintingsList) {
		this.paintingsList = paintingsList;
	}

	public ArrayList<SculpturesEntity> getSculpturesList() {
		return sculpturesList;
	}

	public void setSculpturesList(ArrayList<SculpturesEntity> sculpturesList) {
		this.sculpturesList = sculpturesList;
	}

	@Override
	public String toString() {
		return "ArtistsEntity{" +
			(artistID != 0 ? "artistID=" + artistID + "," : "") +
			(lname != null ? " lname=" + lname + "," : "") +
			(fname != null ? " fname=" + fname + "," : "") +
			(birthYear != 0 ? "birthYear=" + birthYear + "," : "") +
			(deathYear != 0 ? "deathYear=" + deathYear + "," : "") +
			(paintingsList != null ? " paintingsList=" + paintingsList + "," : "") +
			(sculpturesList != null ? " sculpturesList=" + sculpturesList + "," : "") +
			"}";
	}

}