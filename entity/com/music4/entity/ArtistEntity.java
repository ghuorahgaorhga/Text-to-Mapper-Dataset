package com.music4.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ArtistEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int artistId;

	private String artist;

	private int age;

	private String famousTitle;

	private String famousReleaseDate;

	private ArrayList<VolumeEntity> volumeList;

	public int getArtistId() {
		return artistId;
	}

	public void setArtistId(int artistId) {
		this.artistId = artistId;
	}

	public String getArtist() {
		return artist;
	}

	public void setArtist(String artist) {
		this.artist = artist;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getFamousTitle() {
		return famousTitle;
	}

	public void setFamousTitle(String famousTitle) {
		this.famousTitle = famousTitle;
	}

	public String getFamousReleaseDate() {
		return famousReleaseDate;
	}

	public void setFamousReleaseDate(String famousReleaseDate) {
		this.famousReleaseDate = famousReleaseDate;
	}

	public ArrayList<VolumeEntity> getVolumeList() {
		return volumeList;
	}

	public void setVolumeList(ArrayList<VolumeEntity> volumeList) {
		this.volumeList = volumeList;
	}

	@Override
	public String toString() {
		return "ArtistEntity{" +
			(artistId != 0 ? "artistId=" + artistId + "," : "") +
			(artist != null ? " artist=" + artist + "," : "") +
			(age != 0 ? "age=" + age + "," : "") +
			(famousTitle != null ? " famousTitle=" + famousTitle + "," : "") +
			(famousReleaseDate != null ? " famousReleaseDate=" + famousReleaseDate + "," : "") +
			(volumeList != null ? " volumeList=" + volumeList + "," : "") +
			"}";
	}

}