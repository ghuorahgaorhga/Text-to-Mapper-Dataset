package com.restaurant1.entity;

import java.io.Serializable;

public class TypeOfRestaurantEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int resID;

	private int resTypeID;

	public int getResID() {
		return resID;
	}

	public void setResID(int resID) {
		this.resID = resID;
	}

	public int getResTypeID() {
		return resTypeID;
	}

	public void setResTypeID(int resTypeID) {
		this.resTypeID = resTypeID;
	}

	@Override
	public String toString() {
		return "TypeOfRestaurantEntity{" +
			(resID != 0 ? "resID=" + resID + "," : "") +
			(resTypeID != 0 ? "resTypeID=" + resTypeID + "," : "") +
			"}";
	}

}