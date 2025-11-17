package com.chinook1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class PlaylistEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int playlistId;

	private String name;

	private ArrayList<TrackEntity> trackList;

	public int getPlaylistId() {
		return playlistId;
	}

	public void setPlaylistId(int playlistId) {
		this.playlistId = playlistId;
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
		return "PlaylistEntity{" +
			(playlistId != 0 ? "playlistId=" + playlistId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(trackList != null ? " trackList=" + trackList + "," : "") +
			"}";
	}

}