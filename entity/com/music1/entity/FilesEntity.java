package com.music1.entity;

import java.io.Serializable;

public class FilesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private Double fId;

	private String artistName;

	private String fileSize;

	private String duration;

	private String formats;

	private ArtistEntity artistEntity;

	private SongEntity songEntity;

	public Double getFId() {
		return fId;
	}

	public void setFId(Double fId) {
		this.fId = fId;
	}

	public String getArtistName() {
		return artistName;
	}

	public void setArtistName(String artistName) {
		this.artistName = artistName;
	}

	public String getFileSize() {
		return fileSize;
	}

	public void setFileSize(String fileSize) {
		this.fileSize = fileSize;
	}

	public String getDuration() {
		return duration;
	}

	public void setDuration(String duration) {
		this.duration = duration;
	}

	public String getFormats() {
		return formats;
	}

	public void setFormats(String formats) {
		this.formats = formats;
	}

	public ArtistEntity getArtistEntity() {
		return artistEntity;
	}

	public void setArtistEntity(ArtistEntity artistEntity) {
		this.artistEntity = artistEntity;
	}

	public SongEntity getSongEntity() {
		return songEntity;
	}

	public void setSongEntity(SongEntity songEntity) {
		this.songEntity = songEntity;
	}

	@Override
	public String toString() {
		return "FilesEntity{" +
			(fId != null ? " fId=" + fId + "," : "") +
			(artistName != null ? " artistName=" + artistName + "," : "") +
			(fileSize != null ? " fileSize=" + fileSize + "," : "") +
			(duration != null ? " duration=" + duration + "," : "") +
			(formats != null ? " formats=" + formats + "," : "") +
			(artistEntity != null ? " artistEntity=" + artistEntity + "," : "") +
			(songEntity != null ? " songEntity=" + songEntity + "," : "") +
			"}";
	}

}