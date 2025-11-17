package com.yelp.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class UserEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int uid;

	private String userId;

	private String name;

	private ArrayList<ReviewEntity> reviewList;

	private ArrayList<TipEntity> tipList;

	public int getUid() {
		return uid;
	}

	public void setUid(int uid) {
		this.uid = uid;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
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

	public ArrayList<TipEntity> getTipList() {
		return tipList;
	}

	public void setTipList(ArrayList<TipEntity> tipList) {
		this.tipList = tipList;
	}

	@Override
	public String toString() {
		return "UserEntity{" +
			(uid != 0 ? "uid=" + uid + "," : "") +
			(userId != null ? " userId=" + userId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(reviewList != null ? " reviewList=" + reviewList + "," : "") +
			(tipList != null ? " tipList=" + tipList + "," : "") +
			"}";
	}

}