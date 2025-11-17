package com.chinook1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class AlbumEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int albumId;

	private String title;

	private int artistId;

	private ArtistEntity artistEntity;

	private ArrayList<TrackEntity> trackList;

	public int getAlbumId() {
		return albumId;
	}

	public void setAlbumId(int albumId) {
		this.albumId = albumId;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public int getArtistId() {
		return artistId;
	}

	public void setArtistId(int artistId) {
		this.artistId = artistId;
	}

	public ArtistEntity getArtistEntity() {
		return artistEntity;
	}

	public void setArtistEntity(ArtistEntity artistEntity) {
		this.artistEntity = artistEntity;
	}

	public ArrayList<TrackEntity> getTrackList() {
		return trackList;
	}

	public void setTrackList(ArrayList<TrackEntity> trackList) {
		this.trackList = trackList;
	}

	@Override
	public String toString() {
		return "AlbumEntity{" +
			(albumId != 0 ? "albumId=" + albumId + "," : "") +
			(title != null ? " title=" + title + "," : "") +
			(artistId != 0 ? "artistId=" + artistId + "," : "") +
			(artistEntity != null ? " artistEntity=" + artistEntity + "," : "") +
			(trackList != null ? " trackList=" + trackList + "," : "") +
			"}";
	}

}