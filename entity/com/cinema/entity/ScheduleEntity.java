package com.cinema.entity;

import java.io.Serializable;

public class ScheduleEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int cinemaId;

	private int filmId;

	private String date;

	private int showTimesPerDay;

	private float price;

	private CinemaEntity cinemaEntity;

	private FilmEntity filmEntity;

	public int getCinemaId() {
		return cinemaId;
	}

	public void setCinemaId(int cinemaId) {
		this.cinemaId = cinemaId;
	}

	public int getFilmId() {
		return filmId;
	}

	public void setFilmId(int filmId) {
		this.filmId = filmId;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public int getShowTimesPerDay() {
		return showTimesPerDay;
	}

	public void setShowTimesPerDay(int showTimesPerDay) {
		this.showTimesPerDay = showTimesPerDay;
	}

	public float getPrice() {
		return price;
	}

	public void setPrice(float price) {
		this.price = price;
	}

	public CinemaEntity getCinemaEntity() {
		return cinemaEntity;
	}

	public void setCinemaEntity(CinemaEntity cinemaEntity) {
		this.cinemaEntity = cinemaEntity;
	}

	public FilmEntity getFilmEntity() {
		return filmEntity;
	}

	public void setFilmEntity(FilmEntity filmEntity) {
		this.filmEntity = filmEntity;
	}

	@Override
	public String toString() {
		return "ScheduleEntity{" +
			(cinemaId != 0 ? "cinemaId=" + cinemaId + "," : "") +
			(filmId != 0 ? "filmId=" + filmId + "," : "") +
			(date != null ? " date=" + date + "," : "") +
			(showTimesPerDay != 0 ? "showTimesPerDay=" + showTimesPerDay + "," : "") +
			(price != 0.0 ? "price=" + price + "," : "") +
			(cinemaEntity != null ? " cinemaEntity=" + cinemaEntity + "," : "") +
			(filmEntity != null ? " filmEntity=" + filmEntity + "," : "") +
			"}";
	}

}