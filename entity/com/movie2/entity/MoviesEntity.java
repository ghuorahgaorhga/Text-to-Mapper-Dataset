package com.movie2.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class MoviesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int code;

	private String title;

	private String rating;

	private ArrayList<MovieTheatersEntity> movieTheatersList;

	public int getCode() {
		return code;
	}

	public void setCode(int code) {
		this.code = code;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getRating() {
		return rating;
	}

	public void setRating(String rating) {
		this.rating = rating;
	}

	public ArrayList<MovieTheatersEntity> getMovieTheatersList() {
		return movieTheatersList;
	}

	public void setMovieTheatersList(ArrayList<MovieTheatersEntity> movieTheatersList) {
		this.movieTheatersList = movieTheatersList;
	}

	@Override
	public String toString() {
		return "MoviesEntity{" +
			(code != 0 ? "code=" + code + "," : "") +
			(title != null ? " title=" + title + "," : "") +
			(rating != null ? " rating=" + rating + "," : "") +
			(movieTheatersList != null ? " movieTheatersList=" + movieTheatersList + "," : "") +
			"}";
	}

}