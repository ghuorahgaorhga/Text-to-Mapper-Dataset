package com.movie1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class MovieEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int mID;

	private String title;

	private int year;

	private String director;

	private ArrayList<RatingEntity> ratingList;

	public int getMID() {
		return mID;
	}

	public void setMID(int mID) {
		this.mID = mID;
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

	public ArrayList<RatingEntity> getRatingList() {
		return ratingList;
	}

	public void setRatingList(ArrayList<RatingEntity> ratingList) {
		this.ratingList = ratingList;
	}

	@Override
	public String toString() {
		return "MovieEntity{" +
			(mID != 0 ? "mID=" + mID + "," : "") +
			(title != null ? " title=" + title + "," : "") +
			(year != 0 ? "year=" + year + "," : "") +
			(director != null ? " director=" + director + "," : "") +
			(ratingList != null ? " ratingList=" + ratingList + "," : "") +
			"}";
	}

}