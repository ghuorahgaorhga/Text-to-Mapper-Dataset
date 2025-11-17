package com.music4.entity;

import java.io.Serializable;

public class VolumeEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int volumeId;

	private String volumeIssue;

	private String issueDate;

	private Double weeksOnTop;

	private String song;

	private int artistId;

	private ArtistEntity artistEntity;

	private MusicFestivalEntity musicFestivalEntity;

	public int getVolumeId() {
		return volumeId;
	}

	public void setVolumeId(int volumeId) {
		this.volumeId = volumeId;
	}

	public String getVolumeIssue() {
		return volumeIssue;
	}

	public void setVolumeIssue(String volumeIssue) {
		this.volumeIssue = volumeIssue;
	}

	public String getIssueDate() {
		return issueDate;
	}

	public void setIssueDate(String issueDate) {
		this.issueDate = issueDate;
	}

	public Double getWeeksOnTop() {
		return weeksOnTop;
	}

	public void setWeeksOnTop(Double weeksOnTop) {
		this.weeksOnTop = weeksOnTop;
	}

	public String getSong() {
		return song;
	}

	public void setSong(String song) {
		this.song = song;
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

	public MusicFestivalEntity getMusicFestivalEntity() {
		return musicFestivalEntity;
	}

	public void setMusicFestivalEntity(MusicFestivalEntity musicFestivalEntity) {
		this.musicFestivalEntity = musicFestivalEntity;
	}

	@Override
	public String toString() {
		return "VolumeEntity{" +
			(volumeId != 0 ? "volumeId=" + volumeId + "," : "") +
			(volumeIssue != null ? " volumeIssue=" + volumeIssue + "," : "") +
			(issueDate != null ? " issueDate=" + issueDate + "," : "") +
			(weeksOnTop != null ? " weeksOnTop=" + weeksOnTop + "," : "") +
			(song != null ? " song=" + song + "," : "") +
			(artistId != 0 ? "artistId=" + artistId + "," : "") +
			(artistEntity != null ? " artistEntity=" + artistEntity + "," : "") +
			(musicFestivalEntity != null ? " musicFestivalEntity=" + musicFestivalEntity + "," : "") +
			"}";
	}

}