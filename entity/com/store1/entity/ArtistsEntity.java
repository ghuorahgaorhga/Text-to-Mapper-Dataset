package com.store1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ArtistsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int id;

	private String name;

	private ArrayList<AlbumsEntity> albumsList;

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

	public ArrayList<AlbumsEntity> getAlbumsList() {
		return albumsList;
	}

	public void setAlbumsList(ArrayList<AlbumsEntity> albumsList) {
		this.albumsList = albumsList;
	}

	@Override
	public String toString() {
		return "ArtistsEntity{" +
			(id != 0 ? "id=" + id + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(albumsList != null ? " albumsList=" + albumsList + "," : "") +
			"}";
	}

}