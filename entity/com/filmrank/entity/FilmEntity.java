package com.filmrank.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class FilmEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int filmId;

	private String title;

	private String studio;

	private String director;

	private int grossInDollar;

	private ArrayList<FilmMarketEstimationEntity> filmMarketEstimationList;

	public int getFilmId() {
		return filmId;
	}

	public void setFilmId(int filmId) {
		this.filmId = filmId;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getStudio() {
		return studio;
	}

	public void setStudio(String studio) {
		this.studio = studio;
	}

	public String getDirector() {
		return director;
	}

	public void setDirector(String director) {
		this.director = director;
	}

	public int getGrossInDollar() {
		return grossInDollar;
	}

	public void setGrossInDollar(int grossInDollar) {
		this.grossInDollar = grossInDollar;
	}

	public ArrayList<FilmMarketEstimationEntity> getFilmMarketEstimationList() {
		return filmMarketEstimationList;
	}

	public void setFilmMarketEstimationList(ArrayList<FilmMarketEstimationEntity> filmMarketEstimationList) {
		this.filmMarketEstimationList = filmMarketEstimationList;
	}

	@Override
	public String toString() {
		return "FilmEntity{" +
			(filmId != 0 ? "filmId=" + filmId + "," : "") +
			(title != null ? " title=" + title + "," : "") +
			(studio != null ? " studio=" + studio + "," : "") +
			(director != null ? " director=" + director + "," : "") +
			(grossInDollar != 0 ? "grossInDollar=" + grossInDollar + "," : "") +
			(filmMarketEstimationList != null ? " filmMarketEstimationList=" + filmMarketEstimationList + "," : "") +
			"}";
	}

}