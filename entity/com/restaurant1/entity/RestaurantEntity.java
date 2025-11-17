package com.restaurant1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class RestaurantEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int resID;

	private String resName;

	private String address;

	private int rating;

	private ArrayList<RestaurantTypeEntity> restaurantTypeList;

	private VisitsRestaurantEntity visitsRestaurantEntity;

	public int getResID() {
		return resID;
	}

	public void setResID(int resID) {
		this.resID = resID;
	}

	public String getResName() {
		return resName;
	}

	public void setResName(String resName) {
		this.resName = resName;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public int getRating() {
		return rating;
	}

	public void setRating(int rating) {
		this.rating = rating;
	}

	public ArrayList<RestaurantTypeEntity> getRestaurantTypeList() {
		return restaurantTypeList;
	}

	public void setRestaurantTypeList(ArrayList<RestaurantTypeEntity> restaurantTypeList) {
		this.restaurantTypeList = restaurantTypeList;
	}

	public VisitsRestaurantEntity getVisitsRestaurantEntity() {
		return visitsRestaurantEntity;
	}

	public void setVisitsRestaurantEntity(VisitsRestaurantEntity visitsRestaurantEntity) {
		this.visitsRestaurantEntity = visitsRestaurantEntity;
	}

	@Override
	public String toString() {
		return "RestaurantEntity{" +
			(resID != 0 ? "resID=" + resID + "," : "") +
			(resName != null ? " resName=" + resName + "," : "") +
			(address != null ? " address=" + address + "," : "") +
			(rating != 0 ? "rating=" + rating + "," : "") +
			(restaurantTypeList != null ? " restaurantTypeList=" + restaurantTypeList + "," : "") +
			(visitsRestaurantEntity != null ? " visitsRestaurantEntity=" + visitsRestaurantEntity + "," : "") +
			"}";
	}

}