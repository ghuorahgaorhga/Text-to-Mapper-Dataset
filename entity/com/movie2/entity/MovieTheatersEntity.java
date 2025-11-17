package com.movie2.entity;

import java.io.Serializable;

public class MovieTheatersEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int code;

	private String name;

	private int movie;

	private MoviesEntity moviesEntity;

	public int getCode() {
		return code;
	}

	public void setCode(int code) {
		this.code = code;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getMovie() {
		return movie;
	}

	public void setMovie(int movie) {
		this.movie = movie;
	}

	public MoviesEntity getMoviesEntity() {
		return moviesEntity;
	}

	public void setMoviesEntity(MoviesEntity moviesEntity) {
		this.moviesEntity = moviesEntity;
	}

	@Override
	public String toString() {
		return "MovieTheatersEntity{" +
			(code != 0 ? "code=" + code + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(movie != 0 ? "movie=" + movie + "," : "") +
			(moviesEntity != null ? " moviesEntity=" + moviesEntity + "," : "") +
			"}";
	}

}