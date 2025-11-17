package com.schoolplayer.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class SchoolEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int schoolId;

	private String school;

	private String location;

	private Double enrollment;

	private Double founded;

	private String denomination;

	private String boysOrGirls;

	private String dayOrBoarding;

	private Double yearEnteredCompetition;

	private String schoolColors;

	private SchoolDetailsEntity schoolDetailsEntity;

	private ArrayList<SchoolPerformanceEntity> schoolPerformanceList;

	private ArrayList<PlayerEntity> playerList;

	public int getSchoolId() {
		return schoolId;
	}

	public void setSchoolId(int schoolId) {
		this.schoolId = schoolId;
	}

	public String getSchool() {
		return school;
	}

	public void setSchool(String school) {
		this.school = school;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public Double getEnrollment() {
		return enrollment;
	}

	public void setEnrollment(Double enrollment) {
		this.enrollment = enrollment;
	}

	public Double getFounded() {
		return founded;
	}

	public void setFounded(Double founded) {
		this.founded = founded;
	}

	public String getDenomination() {
		return denomination;
	}

	public void setDenomination(String denomination) {
		this.denomination = denomination;
	}

	public String getBoysOrGirls() {
		return boysOrGirls;
	}

	public void setBoysOrGirls(String boysOrGirls) {
		this.boysOrGirls = boysOrGirls;
	}

	public String getDayOrBoarding() {
		return dayOrBoarding;
	}

	public void setDayOrBoarding(String dayOrBoarding) {
		this.dayOrBoarding = dayOrBoarding;
	}

	public Double getYearEnteredCompetition() {
		return yearEnteredCompetition;
	}

	public void setYearEnteredCompetition(Double yearEnteredCompetition) {
		this.yearEnteredCompetition = yearEnteredCompetition;
	}

	public String getSchoolColors() {
		return schoolColors;
	}

	public void setSchoolColors(String schoolColors) {
		this.schoolColors = schoolColors;
	}

	public SchoolDetailsEntity getSchoolDetailsEntity() {
		return schoolDetailsEntity;
	}

	public void setSchoolDetailsEntity(SchoolDetailsEntity schoolDetailsEntity) {
		this.schoolDetailsEntity = schoolDetailsEntity;
	}

	public ArrayList<SchoolPerformanceEntity> getSchoolPerformanceList() {
		return schoolPerformanceList;
	}

	public void setSchoolPerformanceList(ArrayList<SchoolPerformanceEntity> schoolPerformanceList) {
		this.schoolPerformanceList = schoolPerformanceList;
	}

	public ArrayList<PlayerEntity> getPlayerList() {
		return playerList;
	}

	public void setPlayerList(ArrayList<PlayerEntity> playerList) {
		this.playerList = playerList;
	}

	@Override
	public String toString() {
		return "SchoolEntity{" +
			(schoolId != 0 ? "schoolId=" + schoolId + "," : "") +
			(school != null ? " school=" + school + "," : "") +
			(location != null ? " location=" + location + "," : "") +
			(enrollment != null ? " enrollment=" + enrollment + "," : "") +
			(founded != null ? " founded=" + founded + "," : "") +
			(denomination != null ? " denomination=" + denomination + "," : "") +
			(boysOrGirls != null ? " boysOrGirls=" + boysOrGirls + "," : "") +
			(dayOrBoarding != null ? " dayOrBoarding=" + dayOrBoarding + "," : "") +
			(yearEnteredCompetition != null ? " yearEnteredCompetition=" + yearEnteredCompetition + "," : "") +
			(schoolColors != null ? " schoolColors=" + schoolColors + "," : "") +
			(schoolDetailsEntity != null ? " schoolDetailsEntity=" + schoolDetailsEntity + "," : "") +
			(schoolPerformanceList != null ? " schoolPerformanceList=" + schoolPerformanceList + "," : "") +
			(playerList != null ? " playerList=" + playerList + "," : "") +
			"}";
	}

}