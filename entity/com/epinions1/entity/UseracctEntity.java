package com.epinions1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class UseracctEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int uId;

	private String name;

	private ArrayList<ReviewEntity> reviewList;

	private ArrayList<TrustEntity> trustList;

	public int getUId() {
		return uId;
	}

	public void setUId(int uId) {
		this.uId = uId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public ArrayList<ReviewEntity> getReviewList() {
		return reviewList;
	}

	public void setReviewList(ArrayList<ReviewEntity> reviewList) {
		this.reviewList = reviewList;
	}

	public ArrayList<TrustEntity> getTrustList() {
		return trustList;
	}

	public void setTrustList(ArrayList<TrustEntity> trustList) {
		this.trustList = trustList;
	}

	@Override
	public String toString() {
		return "UseracctEntity{" +
			(uId != 0 ? "uId=" + uId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(reviewList != null ? " reviewList=" + reviewList + "," : "") +
			(trustList != null ? " trustList=" + trustList + "," : "") +
			"}";
	}

}