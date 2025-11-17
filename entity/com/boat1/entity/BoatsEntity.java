package com.boat1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class BoatsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int bid;

	private String name;

	private String color;

	private ArrayList<ReservesEntity> reservesList;

	public int getBid() {
		return bid;
	}

	public void setBid(int bid) {
		this.bid = bid;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public ArrayList<ReservesEntity> getReservesList() {
		return reservesList;
	}

	public void setReservesList(ArrayList<ReservesEntity> reservesList) {
		this.reservesList = reservesList;
	}

	@Override
	public String toString() {
		return "BoatsEntity{" +
			(bid != 0 ? "bid=" + bid + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(color != null ? " color=" + color + "," : "") +
			(reservesList != null ? " reservesList=" + reservesList + "," : "") +
			"}";
	}

}