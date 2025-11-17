package com.chinook1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class MediatypeEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int mediaTypeId;

	private String name;

	private ArrayList<TrackEntity> trackList;

	public int getMediaTypeId() {
		return mediaTypeId;
	}

	public void setMediaTypeId(int mediaTypeId) {
		this.mediaTypeId = mediaTypeId;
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
		return "MediatypeEntity{" +
			(mediaTypeId != 0 ? "mediaTypeId=" + mediaTypeId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(trackList != null ? " trackList=" + trackList + "," : "") +
			"}";
	}

}