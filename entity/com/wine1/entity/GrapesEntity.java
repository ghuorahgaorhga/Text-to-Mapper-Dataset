package com.wine1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class GrapesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int iD;

	private String grape;

	private String color;

	private ArrayList<WineEntity> wineList;

	public int getID() {
		return iD;
	}

	public void setID(int iD) {
		this.iD = iD;
	}

	public String getGrape() {
		return grape;
	}

	public void setGrape(String grape) {
		this.grape = grape;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public ArrayList<WineEntity> getWineList() {
		return wineList;
	}

	public void setWineList(ArrayList<WineEntity> wineList) {
		this.wineList = wineList;
	}

	@Override
	public String toString() {
		return "GrapesEntity{" +
			(iD != 0 ? "iD=" + iD + "," : "") +
			(grape != null ? " grape=" + grape + "," : "") +
			(color != null ? " color=" + color + "," : "") +
			(wineList != null ? " wineList=" + wineList + "," : "") +
			"}";
	}

}