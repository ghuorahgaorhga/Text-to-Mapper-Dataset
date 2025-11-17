package com.chinook1.entity;

import java.io.Serializable;

public class PlaylisttrackEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int playlistId;

	private int trackId;

	public int getPlaylistId() {
		return playlistId;
	}

	public void setPlaylistId(int playlistId) {
		this.playlistId = playlistId;
	}

	public int getTrackId() {
		return trackId;
	}

	public void setTrackId(int trackId) {
		this.trackId = trackId;
	}

	@Override
	public String toString() {
		return "PlaylisttrackEntity{" +
			(playlistId != 0 ? "playlistId=" + playlistId + "," : "") +
			(trackId != 0 ? "trackId=" + trackId + "," : "") +
			"}";
	}

}