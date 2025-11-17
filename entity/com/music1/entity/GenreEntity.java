package com.music1.entity;

import java.io.Serializable;

public class GenreEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String gName;

	private String rating;

	private String mostPopularIn;

	private ArtistEntity artistEntity;

	private SongEntity songEntity;

	public String getGName() {
		return gName;
	}

	public void setGName(String gName) {
		this.gName = gName;
	}

	public String getRating() {
		return rating;
	}

	public void setRating(String rating) {
		this.rating = rating;
	}

	public String getMostPopularIn() {
		return mostPopularIn;
	}

	public void setMostPopularIn(String mostPopularIn) {
		this.mostPopularIn = mostPopularIn;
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
		return "GenreEntity{" +
			(gName != null ? " gName=" + gName + "," : "") +
			(rating != null ? " rating=" + rating + "," : "") +
			(mostPopularIn != null ? " mostPopularIn=" + mostPopularIn + "," : "") +
			(artistEntity != null ? " artistEntity=" + artistEntity + "," : "") +
			(songEntity != null ? " songEntity=" + songEntity + "," : "") +
			"}";
	}

}