package com.music2.entity;

import java.io.Serializable;

public class VocalsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int songId;

	private int bandmate;

	private String type;

	private BandEntity bandEntity;

	private SongsEntity songsEntity;

	public int getSongId() {
		return songId;
	}

	public void setSongId(int songId) {
		this.songId = songId;
	}

	public int getBandmate() {
		return bandmate;
	}

	public void setBandmate(int bandmate) {
		this.bandmate = bandmate;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public BandEntity getBandEntity() {
		return bandEntity;
	}

	public void setBandEntity(BandEntity bandEntity) {
		this.bandEntity = bandEntity;
	}

	public SongsEntity getSongsEntity() {
		return songsEntity;
	}

	public void setSongsEntity(SongsEntity songsEntity) {
		this.songsEntity = songsEntity;
	}

	@Override
	public String toString() {
		return "VocalsEntity{" +
			(songId != 0 ? "songId=" + songId + "," : "") +
			(bandmate != 0 ? "bandmate=" + bandmate + "," : "") +
			(type != null ? " type=" + type + "," : "") +
			(bandEntity != null ? " bandEntity=" + bandEntity + "," : "") +
			(songsEntity != null ? " songsEntity=" + songsEntity + "," : "") +
			"}";
	}

}