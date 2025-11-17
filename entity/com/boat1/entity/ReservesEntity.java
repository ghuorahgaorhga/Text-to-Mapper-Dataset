package com.boat1.entity;

import java.io.Serializable;

public class ReservesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int sid;

	private int bid;

	private String day;

	private BoatsEntity boatsEntity;

	private SailorsEntity sailorsEntity;

	public int getSid() {
		return sid;
	}

	public void setSid(int sid) {
		this.sid = sid;
	}

	public int getBid() {
		return bid;
	}

	public void setBid(int bid) {
		this.bid = bid;
	}

	public String getDay() {
		return day;
	}

	public void setDay(String day) {
		this.day = day;
	}

	public BoatsEntity getBoatsEntity() {
		return boatsEntity;
	}

	public void setBoatsEntity(BoatsEntity boatsEntity) {
		this.boatsEntity = boatsEntity;
	}

	public SailorsEntity getSailorsEntity() {
		return sailorsEntity;
	}

	public void setSailorsEntity(SailorsEntity sailorsEntity) {
		this.sailorsEntity = sailorsEntity;
	}

	@Override
	public String toString() {
		return "ReservesEntity{" +
			(sid != 0 ? "sid=" + sid + "," : "") +
			(bid != 0 ? "bid=" + bid + "," : "") +
			(day != null ? " day=" + day + "," : "") +
			(boatsEntity != null ? " boatsEntity=" + boatsEntity + "," : "") +
			(sailorsEntity != null ? " sailorsEntity=" + sailorsEntity + "," : "") +
			"}";
	}

}