package com.swimming.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class SwimmerEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int iD;

	private String name;

	private String nationality;

	private Double meter100;

	private String meter200;

	private String meter300;

	private String meter400;

	private String meter500;

	private String meter600;

	private String meter700;

	private String time;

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

	public String getNationality() {
		return nationality;
	}

	public void setNationality(String nationality) {
		this.nationality = nationality;
	}

	public Double getMeter100() {
		return meter100;
	}

	public void setMeter100(Double meter100) {
		this.meter100 = meter100;
	}

	public String getMeter200() {
		return meter200;
	}

	public void setMeter200(String meter200) {
		this.meter200 = meter200;
	}

	public String getMeter300() {
		return meter300;
	}

	public void setMeter300(String meter300) {
		this.meter300 = meter300;
	}

	public String getMeter400() {
		return meter400;
	}

	public void setMeter400(String meter400) {
		this.meter400 = meter400;
	}

	public String getMeter500() {
		return meter500;
	}

	public void setMeter500(String meter500) {
		this.meter500 = meter500;
	}

	public String getMeter600() {
		return meter600;
	}

	public void setMeter600(String meter600) {
		this.meter600 = meter600;
	}

	public String getMeter700() {
		return meter700;
	}

	public void setMeter700(String meter700) {
		this.meter700 = meter700;
	}

	public String getTime() {
		return time;
	}

	public void setTime(String time) {
		this.time = time;
	}

	public ArrayList<RecordEntity> getRecordList() {
		return recordList;
	}

	public void setRecordList(ArrayList<RecordEntity> recordList) {
		this.recordList = recordList;
	}

	@Override
	public String toString() {
		return "SwimmerEntity{" +
			(iD != 0 ? "iD=" + iD + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(nationality != null ? " nationality=" + nationality + "," : "") +
			(meter100 != null ? " meter100=" + meter100 + "," : "") +
			(meter200 != null ? " meter200=" + meter200 + "," : "") +
			(meter300 != null ? " meter300=" + meter300 + "," : "") +
			(meter400 != null ? " meter400=" + meter400 + "," : "") +
			(meter500 != null ? " meter500=" + meter500 + "," : "") +
			(meter600 != null ? " meter600=" + meter600 + "," : "") +
			(meter700 != null ? " meter700=" + meter700 + "," : "") +
			(time != null ? " time=" + time + "," : "") +
			(recordList != null ? " recordList=" + recordList + "," : "") +
			"}";
	}

}