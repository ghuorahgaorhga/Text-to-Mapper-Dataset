package com.restaurants.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class GeographicEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String cITYName;

	private String cOUNTY;

	private String rEGION;

	private ArrayList<RestaurantEntity> restaurantList;

	private ArrayList<LocationEntity> locationList;

	public String getCITYName() {
		return cITYName;
	}

	public void setCITYName(String cITYName) {
		this.cITYName = cITYName;
	}

	public String getCOUNTY() {
		return cOUNTY;
	}

	public void setCOUNTY(String cOUNTY) {
		this.cOUNTY = cOUNTY;
	}

	public String getREGION() {
		return rEGION;
	}

	public void setREGION(String rEGION) {
		this.rEGION = rEGION;
	}

	public ArrayList<RestaurantEntity> getRestaurantList() {
		return restaurantList;
	}

	public void setRestaurantList(ArrayList<RestaurantEntity> restaurantList) {
		this.restaurantList = restaurantList;
	}

	public ArrayList<LocationEntity> getLocationList() {
		return locationList;
	}

	public void setLocationList(ArrayList<LocationEntity> locationList) {
		this.locationList = locationList;
	}

	@Override
	public String toString() {
		return "GeographicEntity{" +
			(cITYName != null ? " cITYName=" + cITYName + "," : "") +
			(cOUNTY != null ? " cOUNTY=" + cOUNTY + "," : "") +
			(rEGION != null ? " rEGION=" + rEGION + "," : "") +
			(restaurantList != null ? " restaurantList=" + restaurantList + "," : "") +
			(locationList != null ? " locationList=" + locationList + "," : "") +
			"}";
	}

}