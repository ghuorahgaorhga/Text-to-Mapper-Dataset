package com.wine1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class AppellationsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int no;

	private String appelation;

	private String county;

	private String state;

	private String area;

	private String isAVA;

	private ArrayList<WineEntity> wineList;

	public int getNo() {
		return no;
	}

	public void setNo(int no) {
		this.no = no;
	}

	public String getAppelation() {
		return appelation;
	}

	public void setAppelation(String appelation) {
		this.appelation = appelation;
	}

	public String getCounty() {
		return county;
	}

	public void setCounty(String county) {
		this.county = county;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getArea() {
		return area;
	}

	public void setArea(String area) {
		this.area = area;
	}

	public String getIsAVA() {
		return isAVA;
	}

	public void setIsAVA(String isAVA) {
		this.isAVA = isAVA;
	}

	public ArrayList<WineEntity> getWineList() {
		return wineList;
	}

	public void setWineList(ArrayList<WineEntity> wineList) {
		this.wineList = wineList;
	}

	@Override
	public String toString() {
		return "AppellationsEntity{" +
			(no != 0 ? "no=" + no + "," : "") +
			(appelation != null ? " appelation=" + appelation + "," : "") +
			(county != null ? " county=" + county + "," : "") +
			(state != null ? " state=" + state + "," : "") +
			(area != null ? " area=" + area + "," : "") +
			(isAVA != null ? " isAVA=" + isAVA + "," : "") +
			(wineList != null ? " wineList=" + wineList + "," : "") +
			"}";
	}

}