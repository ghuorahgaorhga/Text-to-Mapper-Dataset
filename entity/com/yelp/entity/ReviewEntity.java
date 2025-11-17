package com.yelp.entity;

import java.io.Serializable;

public class ReviewEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int rid;

	private String businessId;

	private String userId;

	private Double rating;

	private String text;

	private int year;

	private String month;

	private UserEntity userEntity;

	private BusinessEntity businessEntity;

	public int getRid() {
		return rid;
	}

	public void setRid(int rid) {
		this.rid = rid;
	}

	public String getBusinessId() {
		return businessId;
	}

	public void setBusinessId(String businessId) {
		this.businessId = businessId;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public Double getRating() {
		return rating;
	}

	public void setRating(Double rating) {
		this.rating = rating;
	}

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}

	public int getYear() {
		return year;
	}

	public void setYear(int year) {
		this.year = year;
	}

	public String getMonth() {
		return month;
	}

	public void setMonth(String month) {
		this.month = month;
	}

	public UserEntity getUserEntity() {
		return userEntity;
	}

	public void setUserEntity(UserEntity userEntity) {
		this.userEntity = userEntity;
	}

	public BusinessEntity getBusinessEntity() {
		return businessEntity;
	}

	public void setBusinessEntity(BusinessEntity businessEntity) {
		this.businessEntity = businessEntity;
	}

	@Override
	public String toString() {
		return "ReviewEntity{" +
			(rid != 0 ? "rid=" + rid + "," : "") +
			(businessId != null ? " businessId=" + businessId + "," : "") +
			(userId != null ? " userId=" + userId + "," : "") +
			(rating != null ? " rating=" + rating + "," : "") +
			(text != null ? " text=" + text + "," : "") +
			(year != 0 ? "year=" + year + "," : "") +
			(month != null ? " month=" + month + "," : "") +
			(userEntity != null ? " userEntity=" + userEntity + "," : "") +
			(businessEntity != null ? " businessEntity=" + businessEntity + "," : "") +
			"}";
	}

}