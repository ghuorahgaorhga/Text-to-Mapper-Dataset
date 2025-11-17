package com.music2.entity;

import java.io.Serializable;

public class InstrumentsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int songId;

	private int bandmateId;

	private String instrument;

	private BandEntity bandEntity;

	private SongsEntity songsEntity;

	public int getSongId() {
		return songId;
	}

	public void setSongId(int songId) {
		this.songId = songId;
	}

	public int getBandmateId() {
		return bandmateId;
	}

	public void setBandmateId(int bandmateId) {
		this.bandmateId = bandmateId;
	}

	public String getInstrument() {
		return instrument;
	}

	public void setInstrument(String instrument) {
		this.instrument = instrument;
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
		return "InstrumentsEntity{" +
			(songId != 0 ? "songId=" + songId + "," : "") +
			(bandmateId != 0 ? "bandmateId=" + bandmateId + "," : "") +
			(instrument != null ? " instrument=" + instrument + "," : "") +
			(bandEntity != null ? " bandEntity=" + bandEntity + "," : "") +
			(songsEntity != null ? " songsEntity=" + songsEntity + "," : "") +
			"}";
	}

}