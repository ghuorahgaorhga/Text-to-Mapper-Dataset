package com.dorm1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class DormEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int dormid;

	private String dormName;

	private int studentCapacity;

	private String gender;

	private ArrayList<DormAmenityEntity> dormAmenityList;

	private ArrayList<LivesInEntity> livesInList;

	public int getDormid() {
		return dormid;
	}

	public void setDormid(int dormid) {
		this.dormid = dormid;
	}

	public String getDormName() {
		return dormName;
	}

	public void setDormName(String dormName) {
		this.dormName = dormName;
	}

	public int getStudentCapacity() {
		return studentCapacity;
	}

	public void setStudentCapacity(int studentCapacity) {
		this.studentCapacity = studentCapacity;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public ArrayList<DormAmenityEntity> getDormAmenityList() {
		return dormAmenityList;
	}

	public void setDormAmenityList(ArrayList<DormAmenityEntity> dormAmenityList) {
		this.dormAmenityList = dormAmenityList;
	}

	public ArrayList<LivesInEntity> getLivesInList() {
		return livesInList;
	}

	public void setLivesInList(ArrayList<LivesInEntity> livesInList) {
		this.livesInList = livesInList;
	}

	@Override
	public String toString() {
		return "DormEntity{" +
			(dormid != 0 ? "dormid=" + dormid + "," : "") +
			(dormName != null ? " dormName=" + dormName + "," : "") +
			(studentCapacity != 0 ? "studentCapacity=" + studentCapacity + "," : "") +
			(gender != null ? " gender=" + gender + "," : "") +
			(dormAmenityList != null ? " dormAmenityList=" + dormAmenityList + "," : "") +
			(livesInList != null ? " livesInList=" + livesInList + "," : "") +
			"}";
	}

}