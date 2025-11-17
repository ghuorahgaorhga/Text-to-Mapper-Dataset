package com.chinook1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ArtistEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int artistId;

	private String name;

	private ArrayList<AlbumEntity> albumList;

	public int getArtistId() {
		return artistId;
	}

	public void setArtistId(int artistId) {
		this.artistId = artistId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public ArrayList<AlbumEntity> getAlbumList() {
		return albumList;
	}

	public void setAlbumList(ArrayList<AlbumEntity> albumList) {
		this.albumList = albumList;
	}

	@Override
	public String toString() {
		return "ArtistEntity{" +
			(artistId != 0 ? "artistId=" + artistId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(albumList != null ? " albumList=" + albumList + "," : "") +
			"}";
	}

}