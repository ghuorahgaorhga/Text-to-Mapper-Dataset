package com.imdb.entity;

import java.io.Serializable;

public class TvSeriesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int sid;

	private String title;

	private int releaseYear;

	private int numOfSeasons;

	private int numOfEpisodes;

	private String titleAka;

	private String budget;

	public int getSid() {
		return sid;
	}

	public void setSid(int sid) {
		this.sid = sid;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public int getReleaseYear() {
		return releaseYear;
	}

	public void setReleaseYear(int releaseYear) {
		this.releaseYear = releaseYear;
	}

	public int getNumOfSeasons() {
		return numOfSeasons;
	}

	public void setNumOfSeasons(int numOfSeasons) {
		this.numOfSeasons = numOfSeasons;
	}

	public int getNumOfEpisodes() {
		return numOfEpisodes;
	}

	public void setNumOfEpisodes(int numOfEpisodes) {
		this.numOfEpisodes = numOfEpisodes;
	}

	public String getTitleAka() {
		return titleAka;
	}

	public void setTitleAka(String titleAka) {
		this.titleAka = titleAka;
	}

	public String getBudget() {
		return budget;
	}

	public void setBudget(String budget) {
		this.budget = budget;
	}

	@Override
	public String toString() {
		return "TvSeriesEntity{" +
			(sid != 0 ? "sid=" + sid + "," : "") +
			(title != null ? " title=" + title + "," : "") +
			(releaseYear != 0 ? "releaseYear=" + releaseYear + "," : "") +
			(numOfSeasons != 0 ? "numOfSeasons=" + numOfSeasons + "," : "") +
			(numOfEpisodes != 0 ? "numOfEpisodes=" + numOfEpisodes + "," : "") +
			(titleAka != null ? " titleAka=" + titleAka + "," : "") +
			(budget != null ? " budget=" + budget + "," : "") +
			"}";
	}

}