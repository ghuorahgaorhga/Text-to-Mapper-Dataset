package com.movie1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ReviewerEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int rID;

	private String name;

	private ArrayList<RatingEntity> ratingList;

	public int getRID() {
		return rID;
	}

	public void setRID(int rID) {
		this.rID = rID;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public ArrayList<RatingEntity> getRatingList() {
		return ratingList;
	}

	public void setRatingList(ArrayList<RatingEntity> ratingList) {
		this.ratingList = ratingList;
	}

	@Override
	public String toString() {
		return "ReviewerEntity{" +
			(rID != 0 ? "rID=" + rID + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(ratingList != null ? " ratingList=" + ratingList + "," : "") +
			"}";
	}

}