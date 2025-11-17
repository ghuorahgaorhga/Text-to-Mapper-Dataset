package com.dorm1.entity;

import java.io.Serializable;

public class HasAmenityEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int dormid;

	private int amenid;

	public int getDormid() {
		return dormid;
	}

	public void setDormid(int dormid) {
		this.dormid = dormid;
	}

	public int getAmenid() {
		return amenid;
	}

	public void setAmenid(int amenid) {
		this.amenid = amenid;
	}

	@Override
	public String toString() {
		return "HasAmenityEntity{" +
			(dormid != 0 ? "dormid=" + dormid + "," : "") +
			(amenid != 0 ? "amenid=" + amenid + "," : "") +
			"}";
	}

}