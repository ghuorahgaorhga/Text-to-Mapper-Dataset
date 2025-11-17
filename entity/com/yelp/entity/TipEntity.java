package com.yelp.entity;

import java.io.Serializable;

public class TipEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int tipId;

	private String businessId;

	private String text;

	private String userId;

	private int likes;

	private int year;

	private String month;

	private UserEntity userEntity;

	private BusinessEntity businessEntity;

	public int getTipId() {
		return tipId;
	}

	public void setTipId(int tipId) {
		this.tipId = tipId;
	}

	public String getBusinessId() {
		return businessId;
	}

	public void setBusinessId(String businessId) {
		this.businessId = businessId;
	}

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public int getLikes() {
		return likes;
	}

	public void setLikes(int likes) {
		this.likes = likes;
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
		return "TipEntity{" +
			(tipId != 0 ? "tipId=" + tipId + "," : "") +
			(businessId != null ? " businessId=" + businessId + "," : "") +
			(text != null ? " text=" + text + "," : "") +
			(userId != null ? " userId=" + userId + "," : "") +
			(likes != 0 ? "likes=" + likes + "," : "") +
			(year != 0 ? "year=" + year + "," : "") +
			(month != null ? " month=" + month + "," : "") +
			(userEntity != null ? " userEntity=" + userEntity + "," : "") +
			(businessEntity != null ? " businessEntity=" + businessEntity + "," : "") +
			"}";
	}

}