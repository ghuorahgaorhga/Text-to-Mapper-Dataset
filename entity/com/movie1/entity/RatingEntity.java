package com.movie1.entity;

import java.io.Serializable;

public class RatingEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int rID;

	private int mID;

	private int stars;

	private String ratingDate;

	private ReviewerEntity reviewerEntity;

	private MovieEntity movieEntity;

	public int getRID() {
		return rID;
	}

	public void setRID(int rID) {
		this.rID = rID;
	}

	public int getMID() {
		return mID;
	}

	public void setMID(int mID) {
		this.mID = mID;
	}

	public int getStars() {
		return stars;
	}

	public void setStars(int stars) {
		this.stars = stars;
	}

	public String getRatingDate() {
		return ratingDate;
	}

	public void setRatingDate(String ratingDate) {
		this.ratingDate = ratingDate;
	}

	public ReviewerEntity getReviewerEntity() {
		return reviewerEntity;
	}

	public void setReviewerEntity(ReviewerEntity reviewerEntity) {
		this.reviewerEntity = reviewerEntity;
	}

	public MovieEntity getMovieEntity() {
		return movieEntity;
	}

	public void setMovieEntity(MovieEntity movieEntity) {
		this.movieEntity = movieEntity;
	}

	@Override
	public String toString() {
		return "RatingEntity{" +
			(rID != 0 ? "rID=" + rID + "," : "") +
			(mID != 0 ? "mID=" + mID + "," : "") +
			(stars != 0 ? "stars=" + stars + "," : "") +
			(ratingDate != null ? " ratingDate=" + ratingDate + "," : "") +
			(reviewerEntity != null ? " reviewerEntity=" + reviewerEntity + "," : "") +
			(movieEntity != null ? " movieEntity=" + movieEntity + "," : "") +
			"}";
	}

}