package com.orchestra.entity;

import java.io.Serializable;

public class ShowEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int showId;

	private int performanceId;

	private boolean ifFirstShow;

	private String result;

	private Double attendance;

	private PerformanceEntity performanceEntity;

	public int getShowId() {
		return showId;
	}

	public void setShowId(int showId) {
		this.showId = showId;
	}

	public int getPerformanceId() {
		return performanceId;
	}

	public void setPerformanceId(int performanceId) {
		this.performanceId = performanceId;
	}

	public boolean getIfFirstShow() {
		return ifFirstShow;
	}

	public void setIfFirstShow(boolean ifFirstShow) {
		this.ifFirstShow = ifFirstShow;
	}

	public String getResult() {
		return result;
	}

	public void setResult(String result) {
		this.result = result;
	}

	public Double getAttendance() {
		return attendance;
	}

	public void setAttendance(Double attendance) {
		this.attendance = attendance;
	}

	public PerformanceEntity getPerformanceEntity() {
		return performanceEntity;
	}

	public void setPerformanceEntity(PerformanceEntity performanceEntity) {
		this.performanceEntity = performanceEntity;
	}

	@Override
	public String toString() {
		return "ShowEntity{" +
			(showId != 0 ? "showId=" + showId + "," : "") +
			(performanceId != 0 ? "performanceId=" + performanceId + "," : "") +
			(ifFirstShow != false ? "ifFirstShow=" + ifFirstShow + "," : "") +
			(result != null ? " result=" + result + "," : "") +
			(attendance != null ? " attendance=" + attendance + "," : "") +
			(performanceEntity != null ? " performanceEntity=" + performanceEntity + "," : "") +
			"}";
	}

}