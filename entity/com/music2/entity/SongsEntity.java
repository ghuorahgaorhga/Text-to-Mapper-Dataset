package com.music2.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class SongsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int songId;

	private String title;

	private ArrayList<InstrumentsEntity> instrumentsList;

	private ArrayList<PerformanceEntity> performanceList;

	private ArrayList<TracklistsEntity> tracklistsList;

	private ArrayList<VocalsEntity> vocalsList;

	public int getSongId() {
		return songId;
	}

	public void setSongId(int songId) {
		this.songId = songId;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public ArrayList<InstrumentsEntity> getInstrumentsList() {
		return instrumentsList;
	}

	public void setInstrumentsList(ArrayList<InstrumentsEntity> instrumentsList) {
		this.instrumentsList = instrumentsList;
	}

	public ArrayList<PerformanceEntity> getPerformanceList() {
		return performanceList;
	}

	public void setPerformanceList(ArrayList<PerformanceEntity> performanceList) {
		this.performanceList = performanceList;
	}

	public ArrayList<TracklistsEntity> getTracklistsList() {
		return tracklistsList;
	}

	public void setTracklistsList(ArrayList<TracklistsEntity> tracklistsList) {
		this.tracklistsList = tracklistsList;
	}

	public ArrayList<VocalsEntity> getVocalsList() {
		return vocalsList;
	}

	public void setVocalsList(ArrayList<VocalsEntity> vocalsList) {
		this.vocalsList = vocalsList;
	}

	@Override
	public String toString() {
		return "SongsEntity{" +
			(songId != 0 ? "songId=" + songId + "," : "") +
			(title != null ? " title=" + title + "," : "") +
			(instrumentsList != null ? " instrumentsList=" + instrumentsList + "," : "") +
			(performanceList != null ? " performanceList=" + performanceList + "," : "") +
			(tracklistsList != null ? " tracklistsList=" + tracklistsList + "," : "") +
			(vocalsList != null ? " vocalsList=" + vocalsList + "," : "") +
			"}";
	}

}