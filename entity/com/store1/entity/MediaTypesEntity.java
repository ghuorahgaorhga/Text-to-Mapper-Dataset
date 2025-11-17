package com.store1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class MediaTypesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int id;

	private String name;

	private ArrayList<TracksEntity> tracksList;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public ArrayList<TracksEntity> getTracksList() {
		return tracksList;
	}

	public void setTracksList(ArrayList<TracksEntity> tracksList) {
		this.tracksList = tracksList;
	}

	@Override
	public String toString() {
		return "MediaTypesEntity{" +
			(id != 0 ? "id=" + id + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(tracksList != null ? " tracksList=" + tracksList + "," : "") +
			"}";
	}

}