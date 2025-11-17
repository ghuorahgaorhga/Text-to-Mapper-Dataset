package com.college2.entity;

import java.io.Serializable;

public class TimeSlotEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String timeSlotId;

	private String day;

	private Double startHr;

	private Double startMin;

	private Double endHr;

	private Double endMin;

	public String getTimeSlotId() {
		return timeSlotId;
	}

	public void setTimeSlotId(String timeSlotId) {
		this.timeSlotId = timeSlotId;
	}

	public String getDay() {
		return day;
	}

	public void setDay(String day) {
		this.day = day;
	}

	public Double getStartHr() {
		return startHr;
	}

	public void setStartHr(Double startHr) {
		this.startHr = startHr;
	}

	public Double getStartMin() {
		return startMin;
	}

	public void setStartMin(Double startMin) {
		this.startMin = startMin;
	}

	public Double getEndHr() {
		return endHr;
	}

	public void setEndHr(Double endHr) {
		this.endHr = endHr;
	}

	public Double getEndMin() {
		return endMin;
	}

	public void setEndMin(Double endMin) {
		this.endMin = endMin;
	}

	@Override
	public String toString() {
		return "TimeSlotEntity{" +
			(timeSlotId != null ? " timeSlotId=" + timeSlotId + "," : "") +
			(day != null ? " day=" + day + "," : "") +
			(startHr != null ? " startHr=" + startHr + "," : "") +
			(startMin != null ? " startMin=" + startMin + "," : "") +
			(endHr != null ? " endHr=" + endHr + "," : "") +
			(endMin != null ? " endMin=" + endMin + "," : "") +
			"}";
	}

}