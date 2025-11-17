package com.themegallery.entity;

import java.io.Serializable;

public class ExhibitionRecordEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int exhibitionId;

	private String date;

	private int attendance;

	private ExhibitionEntity exhibitionEntity;

	public int getExhibitionId() {
		return exhibitionId;
	}

	public void setExhibitionId(int exhibitionId) {
		this.exhibitionId = exhibitionId;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public int getAttendance() {
		return attendance;
	}

	public void setAttendance(int attendance) {
		this.attendance = attendance;
	}

	public ExhibitionEntity getExhibitionEntity() {
		return exhibitionEntity;
	}

	public void setExhibitionEntity(ExhibitionEntity exhibitionEntity) {
		this.exhibitionEntity = exhibitionEntity;
	}

	@Override
	public String toString() {
		return "ExhibitionRecordEntity{" +
			(exhibitionId != 0 ? "exhibitionId=" + exhibitionId + "," : "") +
			(date != null ? " date=" + date + "," : "") +
			(attendance != 0 ? "attendance=" + attendance + "," : "") +
			(exhibitionEntity != null ? " exhibitionEntity=" + exhibitionEntity + "," : "") +
			"}";
	}

}