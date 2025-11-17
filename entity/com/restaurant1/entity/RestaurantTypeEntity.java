package com.restaurant1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class RestaurantTypeEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int resTypeID;

	private String resTypeName;

	private String resTypeDescription;

	private ArrayList<RestaurantEntity> restaurantList;

	public int getResTypeID() {
		return resTypeID;
	}

	public void setResTypeID(int resTypeID) {
		this.resTypeID = resTypeID;
	}

	public String getResTypeName() {
		return resTypeName;
	}

	public void setResTypeName(String resTypeName) {
		this.resTypeName = resTypeName;
	}

	public String getResTypeDescription() {
		return resTypeDescription;
	}

	public void setResTypeDescription(String resTypeDescription) {
		this.resTypeDescription = resTypeDescription;
	}

	public ArrayList<RestaurantEntity> getRestaurantList() {
		return restaurantList;
	}

	public void setRestaurantList(ArrayList<RestaurantEntity> restaurantList) {
		this.restaurantList = restaurantList;
	}

	@Override
	public String toString() {
		return "RestaurantTypeEntity{" +
			(resTypeID != 0 ? "resTypeID=" + resTypeID + "," : "") +
			(resTypeName != null ? " resTypeName=" + resTypeName + "," : "") +
			(resTypeDescription != null ? " resTypeDescription=" + resTypeDescription + "," : "") +
			(restaurantList != null ? " restaurantList=" + restaurantList + "," : "") +
			"}";
	}

}