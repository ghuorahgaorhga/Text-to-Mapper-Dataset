package com.restaurant1.entity;

import java.io.Serializable;

public class VisitsRestaurantEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int stuID;

	private int resID;

	private String time;

	private float spent;

	private RestaurantEntity restaurantEntity;

	private StudentEntity studentEntity;

	public int getStuID() {
		return stuID;
	}

	public void setStuID(int stuID) {
		this.stuID = stuID;
	}

	public int getResID() {
		return resID;
	}

	public void setResID(int resID) {
		this.resID = resID;
	}

	public String getTime() {
		return time;
	}

	public void setTime(String time) {
		this.time = time;
	}

	public float getSpent() {
		return spent;
	}

	public void setSpent(float spent) {
		this.spent = spent;
	}

	public RestaurantEntity getRestaurantEntity() {
		return restaurantEntity;
	}

	public void setRestaurantEntity(RestaurantEntity restaurantEntity) {
		this.restaurantEntity = restaurantEntity;
	}

	public StudentEntity getStudentEntity() {
		return studentEntity;
	}

	public void setStudentEntity(StudentEntity studentEntity) {
		this.studentEntity = studentEntity;
	}

	@Override
	public String toString() {
		return "VisitsRestaurantEntity{" +
			(stuID != 0 ? "stuID=" + stuID + "," : "") +
			(resID != 0 ? "resID=" + resID + "," : "") +
			(time != null ? " time=" + time + "," : "") +
			(spent != 0.0 ? "spent=" + spent + "," : "") +
			(restaurantEntity != null ? " restaurantEntity=" + restaurantEntity + "," : "") +
			(studentEntity != null ? " studentEntity=" + studentEntity + "," : "") +
			"}";
	}

}