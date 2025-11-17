package com.music1.entity;

import java.io.Serializable;

public class SongEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String songName;

	private String artistName;

	private String country;

	private Double fId;

	private String genreIs;

	private Double rating;

	private String languages;

	private String releasedate;

	private Double resolution;

	private GenreEntity genreEntity;

	private FilesEntity filesEntity;

	private ArtistEntity artistEntity;

	public String getSongName() {
		return songName;
	}

	public void setSongName(String songName) {
		this.songName = songName;
	}

	public String getArtistName() {
		return artistName;
	}

	public void setArtistName(String artistName) {
		this.artistName = artistName;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public Double getFId() {
		return fId;
	}

	public void setFId(Double fId) {
		this.fId = fId;
	}

	public String getGenreIs() {
		return genreIs;
	}

	public void setGenreIs(String genreIs) {
		this.genreIs = genreIs;
	}

	public Double getRating() {
		return rating;
	}

	public void setRating(Double rating) {
		this.rating = rating;
	}

	public String getLanguages() {
		return languages;
	}

	public void setLanguages(String languages) {
		this.languages = languages;
	}

	public String getReleasedate() {
		return releasedate;
	}

	public void setReleasedate(String releasedate) {
		this.releasedate = releasedate;
	}

	public Double getResolution() {
		return resolution;
	}

	public void setResolution(Double resolution) {
		this.resolution = resolution;
	}

	public GenreEntity getGenreEntity() {
		return genreEntity;
	}

	public void setGenreEntity(GenreEntity genreEntity) {
		this.genreEntity = genreEntity;
	}

	public FilesEntity getFilesEntity() {
		return filesEntity;
	}

	public void setFilesEntity(FilesEntity filesEntity) {
		this.filesEntity = filesEntity;
	}

	public ArtistEntity getArtistEntity() {
		return artistEntity;
	}

	public void setArtistEntity(ArtistEntity artistEntity) {
		this.artistEntity = artistEntity;
	}

	@Override
	public String toString() {
		return "SongEntity{" +
			(songName != null ? " songName=" + songName + "," : "") +
			(artistName != null ? " artistName=" + artistName + "," : "") +
			(country != null ? " country=" + country + "," : "") +
			(fId != null ? " fId=" + fId + "," : "") +
			(genreIs != null ? " genreIs=" + genreIs + "," : "") +
			(rating != null ? " rating=" + rating + "," : "") +
			(languages != null ? " languages=" + languages + "," : "") +
			(releasedate != null ? " releasedate=" + releasedate + "," : "") +
			(resolution != null ? " resolution=" + resolution + "," : "") +
			(genreEntity != null ? " genreEntity=" + genreEntity + "," : "") +
			(filesEntity != null ? " filesEntity=" + filesEntity + "," : "") +
			(artistEntity != null ? " artistEntity=" + artistEntity + "," : "") +
			"}";
	}

}