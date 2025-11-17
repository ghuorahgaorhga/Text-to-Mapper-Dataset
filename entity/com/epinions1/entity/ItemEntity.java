package com.epinions1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ItemEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int iId;

	private String title;

	private ArrayList<ReviewEntity> reviewList;

	public int getIId() {
		return iId;
	}

	public void setIId(int iId) {
		this.iId = iId;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public ArrayList<ReviewEntity> getReviewList() {
		return reviewList;
	}

	public void setReviewList(ArrayList<ReviewEntity> reviewList) {
		this.reviewList = reviewList;
	}

	@Override
	public String toString() {
		return "ItemEntity{" +
			(iId != 0 ? "iId=" + iId + "," : "") +
			(title != null ? " title=" + title + "," : "") +
			(reviewList != null ? " reviewList=" + reviewList + "," : "") +
			"}";
	}

}