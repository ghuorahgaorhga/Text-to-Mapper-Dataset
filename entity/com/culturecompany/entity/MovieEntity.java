package com.culturecompany.entity;

import java.io.Serializable;

public class MovieEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int movieId;

	private String title;

	private int year;

	private String director;

	private Double budgetMillion;

	private int grossWorldwide;

	private CultureCompanyEntity cultureCompanyEntity;

	public int getMovieId() {
		return movieId;
	}

	public void setMovieId(int movieId) {
		this.movieId = movieId;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public int getYear() {
		return year;
	}

	public void setYear(int year) {
		this.year = year;
	}

	public String getDirector() {
		return director;
	}

	public void setDirector(String director) {
		this.director = director;
	}

	public Double getBudgetMillion() {
		return budgetMillion;
	}

	public void setBudgetMillion(Double budgetMillion) {
		this.budgetMillion = budgetMillion;
	}

	public int getGrossWorldwide() {
		return grossWorldwide;
	}

	public void setGrossWorldwide(int grossWorldwide) {
		this.grossWorldwide = grossWorldwide;
	}

	public CultureCompanyEntity getCultureCompanyEntity() {
		return cultureCompanyEntity;
	}

	public void setCultureCompanyEntity(CultureCompanyEntity cultureCompanyEntity) {
		this.cultureCompanyEntity = cultureCompanyEntity;
	}

	@Override
	public String toString() {
		return "MovieEntity{" +
			(movieId != 0 ? "movieId=" + movieId + "," : "") +
			(title != null ? " title=" + title + "," : "") +
			(year != 0 ? "year=" + year + "," : "") +
			(director != null ? " director=" + director + "," : "") +
			(budgetMillion != null ? " budgetMillion=" + budgetMillion + "," : "") +
			(grossWorldwide != 0 ? "grossWorldwide=" + grossWorldwide + "," : "") +
			(cultureCompanyEntity != null ? " cultureCompanyEntity=" + cultureCompanyEntity + "," : "") +
			"}";
	}

}