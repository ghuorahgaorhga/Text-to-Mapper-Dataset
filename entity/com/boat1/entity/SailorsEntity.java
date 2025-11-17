package com.boat1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class SailorsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int sid;

	private String name;

	private int rating;

	private int age;

	private ArrayList<ReservesEntity> reservesList;

	public int getSid() {
		return sid;
	}

	public void setSid(int sid) {
		this.sid = sid;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getRating() {
		return rating;
	}

	public void setRating(int rating) {
		this.rating = rating;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public ArrayList<ReservesEntity> getReservesList() {
		return reservesList;
	}

	public void setReservesList(ArrayList<ReservesEntity> reservesList) {
		this.reservesList = reservesList;
	}

	@Override
	public String toString() {
		return "SailorsEntity{" +
			(sid != 0 ? "sid=" + sid + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(rating != 0 ? "rating=" + rating + "," : "") +
			(age != 0 ? "age=" + age + "," : "") +
			(reservesList != null ? " reservesList=" + reservesList + "," : "") +
			"}";
	}

}