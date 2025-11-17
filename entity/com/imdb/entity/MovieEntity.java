package com.imdb.entity;

import java.io.Serializable;

public class MovieEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int mid;

	private String title;

	private int releaseYear;

	private String titleAka;

	private String budget;

	public int getMid() {
		return mid;
	}

	public void setMid(int mid) {
		this.mid = mid;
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
		return "MovieEntity{" +
			(mid != 0 ? "mid=" + mid + "," : "") +
			(title != null ? " title=" + title + "," : "") +
			(releaseYear != 0 ? "releaseYear=" + releaseYear + "," : "") +
			(titleAka != null ? " titleAka=" + titleAka + "," : "") +
			(budget != null ? " budget=" + budget + "," : "") +
			"}";
	}

}