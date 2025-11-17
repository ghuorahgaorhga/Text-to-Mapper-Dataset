package com.store1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class AlbumsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int id;

	private String title;

	private int artistId;

	private ArtistsEntity artistsEntity;

	private ArrayList<TracksEntity> tracksList;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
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

	public ArtistsEntity getArtistsEntity() {
		return artistsEntity;
	}

	public void setArtistsEntity(ArtistsEntity artistsEntity) {
		this.artistsEntity = artistsEntity;
	}

	public ArrayList<TracksEntity> getTracksList() {
		return tracksList;
	}

	public void setTracksList(ArrayList<TracksEntity> tracksList) {
		this.tracksList = tracksList;
	}

	@Override
	public String toString() {
		return "AlbumsEntity{" +
			(id != 0 ? "id=" + id + "," : "") +
			(title != null ? " title=" + title + "," : "") +
			(artistId != 0 ? "artistId=" + artistId + "," : "") +
			(artistsEntity != null ? " artistsEntity=" + artistsEntity + "," : "") +
			(tracksList != null ? " tracksList=" + tracksList + "," : "") +
			"}";
	}

}