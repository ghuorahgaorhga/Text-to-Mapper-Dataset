package com.chinook1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class GenreEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int genreId;

	private String name;

	private ArrayList<TrackEntity> trackList;

	public int getGenreId() {
		return genreId;
	}

	public void setGenreId(int genreId) {
		this.genreId = genreId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public ArrayList<TrackEntity> getTrackList() {
		return trackList;
	}

	public void setTrackList(ArrayList<TrackEntity> trackList) {
		this.trackList = trackList;
	}

	@Override
	public String toString() {
		return "GenreEntity{" +
			(genreId != 0 ? "genreId=" + genreId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(trackList != null ? " trackList=" + trackList + "," : "") +
			"}";
	}

}