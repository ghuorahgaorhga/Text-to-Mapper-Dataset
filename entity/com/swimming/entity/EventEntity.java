package com.swimming.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class EventEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int iD;

	private String name;

	private int stadiumId;

	private String year;

	private StadiumEntity stadiumEntity;

	private ArrayList<RecordEntity> recordList;

	public int getID() {
		return iD;
	}

	public void setID(int iD) {
		this.iD = iD;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getStadiumId() {
		return stadiumId;
	}

	public void setStadiumId(int stadiumId) {
		this.stadiumId = stadiumId;
	}

	public String getYear() {
		return year;
	}

	public void setYear(String year) {
		this.year = year;
	}

	public StadiumEntity getStadiumEntity() {
		return stadiumEntity;
	}

	public void setStadiumEntity(StadiumEntity stadiumEntity) {
		this.stadiumEntity = stadiumEntity;
	}

	public ArrayList<RecordEntity> getRecordList() {
		return recordList;
	}

	public void setRecordList(ArrayList<RecordEntity> recordList) {
		this.recordList = recordList;
	}

	@Override
	public String toString() {
		return "EventEntity{" +
			(iD != 0 ? "iD=" + iD + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(stadiumId != 0 ? "stadiumId=" + stadiumId + "," : "") +
			(year != null ? " year=" + year + "," : "") +
			(stadiumEntity != null ? " stadiumEntity=" + stadiumEntity + "," : "") +
			(recordList != null ? " recordList=" + recordList + "," : "") +
			"}";
	}

}