package com.music2.entity;

import java.io.Serializable;

public class TracklistsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int albumId;

	private int position;

	private int songId;

	private AlbumsEntity albumsEntity;

	private SongsEntity songsEntity;

	public int getAlbumId() {
		return albumId;
	}

	public void setAlbumId(int albumId) {
		this.albumId = albumId;
	}

	public int getPosition() {
		return position;
	}

	public void setPosition(int position) {
		this.position = position;
	}

	public int getSongId() {
		return songId;
	}

	public void setSongId(int songId) {
		this.songId = songId;
	}

	public AlbumsEntity getAlbumsEntity() {
		return albumsEntity;
	}

	public void setAlbumsEntity(AlbumsEntity albumsEntity) {
		this.albumsEntity = albumsEntity;
	}

	public SongsEntity getSongsEntity() {
		return songsEntity;
	}

	public void setSongsEntity(SongsEntity songsEntity) {
		this.songsEntity = songsEntity;
	}

	@Override
	public String toString() {
		return "TracklistsEntity{" +
			(albumId != 0 ? "albumId=" + albumId + "," : "") +
			(position != 0 ? "position=" + position + "," : "") +
			(songId != 0 ? "songId=" + songId + "," : "") +
			(albumsEntity != null ? " albumsEntity=" + albumsEntity + "," : "") +
			(songsEntity != null ? " songsEntity=" + songsEntity + "," : "") +
			"}";
	}

}