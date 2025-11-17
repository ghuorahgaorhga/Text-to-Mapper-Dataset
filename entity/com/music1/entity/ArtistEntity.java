package com.music1.entity;

import java.io.Serializable;

public class ArtistEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String artistName;

	private String country;

	private String gender;

	private String preferredGenre;

	private GenreEntity genreEntity;

	private FilesEntity filesEntity;

	private SongEntity songEntity;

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

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getPreferredGenre() {
		return preferredGenre;
	}

	public void setPreferredGenre(String preferredGenre) {
		this.preferredGenre = preferredGenre;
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

	public SongEntity getSongEntity() {
		return songEntity;
	}

	public void setSongEntity(SongEntity songEntity) {
		this.songEntity = songEntity;
	}

	@Override
	public String toString() {
		return "ArtistEntity{" +
			(artistName != null ? " artistName=" + artistName + "," : "") +
			(country != null ? " country=" + country + "," : "") +
			(gender != null ? " gender=" + gender + "," : "") +
			(preferredGenre != null ? " preferredGenre=" + preferredGenre + "," : "") +
			(genreEntity != null ? " genreEntity=" + genreEntity + "," : "") +
			(filesEntity != null ? " filesEntity=" + filesEntity + "," : "") +
			(songEntity != null ? " songEntity=" + songEntity + "," : "") +
			"}";
	}

}