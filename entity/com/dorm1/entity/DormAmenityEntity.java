package com.dorm1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class DormAmenityEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int amenid;

	private String amenityName;

	private ArrayList<DormEntity> dormList;

	public int getAmenid() {
		return amenid;
	}

	public void setAmenid(int amenid) {
		this.amenid = amenid;
	}

	public String getAmenityName() {
		return amenityName;
	}

	public void setAmenityName(String amenityName) {
		this.amenityName = amenityName;
	}

	public ArrayList<DormEntity> getDormList() {
		return dormList;
	}

	public void setDormList(ArrayList<DormEntity> dormList) {
		this.dormList = dormList;
	}

	@Override
	public String toString() {
		return "DormAmenityEntity{" +
			(amenid != 0 ? "amenid=" + amenid + "," : "") +
			(amenityName != null ? " amenityName=" + amenityName + "," : "") +
			(dormList != null ? " dormList=" + dormList + "," : "") +
			"}";
	}

}