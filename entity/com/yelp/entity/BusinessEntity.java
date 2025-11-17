package com.yelp.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class BusinessEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int bid;

	private String businessId;

	private String name;

	private String fullAddress;

	private String city;

	private String latitude;

	private String longitude;

	private int reviewCount;

	private int isOpen;

	private Double rating;

	private String state;

	private ArrayList<CategoryEntity> categoryList;

	private ArrayList<CheckinEntity> checkinList;

	private ArrayList<NeighbourhoodEntity> neighbourhoodList;

	private ArrayList<ReviewEntity> reviewList;

	private ArrayList<TipEntity> tipList;

	public int getBid() {
		return bid;
	}

	public void setBid(int bid) {
		this.bid = bid;
	}

	public String getBusinessId() {
		return businessId;
	}

	public void setBusinessId(String businessId) {
		this.businessId = businessId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getFullAddress() {
		return fullAddress;
	}

	public void setFullAddress(String fullAddress) {
		this.fullAddress = fullAddress;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getLatitude() {
		return latitude;
	}

	public void setLatitude(String latitude) {
		this.latitude = latitude;
	}

	public String getLongitude() {
		return longitude;
	}

	public void setLongitude(String longitude) {
		this.longitude = longitude;
	}

	public int getReviewCount() {
		return reviewCount;
	}

	public void setReviewCount(int reviewCount) {
		this.reviewCount = reviewCount;
	}

	public int getIsOpen() {
		return isOpen;
	}

	public void setIsOpen(int isOpen) {
		this.isOpen = isOpen;
	}

	public Double getRating() {
		return rating;
	}

	public void setRating(Double rating) {
		this.rating = rating;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public ArrayList<CategoryEntity> getCategoryList() {
		return categoryList;
	}

	public void setCategoryList(ArrayList<CategoryEntity> categoryList) {
		this.categoryList = categoryList;
	}

	public ArrayList<CheckinEntity> getCheckinList() {
		return checkinList;
	}

	public void setCheckinList(ArrayList<CheckinEntity> checkinList) {
		this.checkinList = checkinList;
	}

	public ArrayList<NeighbourhoodEntity> getNeighbourhoodList() {
		return neighbourhoodList;
	}

	public void setNeighbourhoodList(ArrayList<NeighbourhoodEntity> neighbourhoodList) {
		this.neighbourhoodList = neighbourhoodList;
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
		return "BusinessEntity{" +
			(bid != 0 ? "bid=" + bid + "," : "") +
			(businessId != null ? " businessId=" + businessId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(fullAddress != null ? " fullAddress=" + fullAddress + "," : "") +
			(city != null ? " city=" + city + "," : "") +
			(latitude != null ? " latitude=" + latitude + "," : "") +
			(longitude != null ? " longitude=" + longitude + "," : "") +
			(reviewCount != 0 ? "reviewCount=" + reviewCount + "," : "") +
			(isOpen != 0 ? "isOpen=" + isOpen + "," : "") +
			(rating != null ? " rating=" + rating + "," : "") +
			(state != null ? " state=" + state + "," : "") +
			(categoryList != null ? " categoryList=" + categoryList + "," : "") +
			(checkinList != null ? " checkinList=" + checkinList + "," : "") +
			(neighbourhoodList != null ? " neighbourhoodList=" + neighbourhoodList + "," : "") +
			(reviewList != null ? " reviewList=" + reviewList + "," : "") +
			(tipList != null ? " tipList=" + tipList + "," : "") +
			"}";
	}

}