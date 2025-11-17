package com.music2.entity;

import java.io.Serializable;

public class PerformanceEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int songId;

	private int bandmate;

	private String stagePosition;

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

	public String getStagePosition() {
		return stagePosition;
	}

	public void setStagePosition(String stagePosition) {
		this.stagePosition = stagePosition;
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
		return "PerformanceEntity{" +
			(songId != 0 ? "songId=" + songId + "," : "") +
			(bandmate != 0 ? "bandmate=" + bandmate + "," : "") +
			(stagePosition != null ? " stagePosition=" + stagePosition + "," : "") +
			(bandEntity != null ? " bandEntity=" + bandEntity + "," : "") +
			(songsEntity != null ? " songsEntity=" + songsEntity + "," : "") +
			"}";
	}

}