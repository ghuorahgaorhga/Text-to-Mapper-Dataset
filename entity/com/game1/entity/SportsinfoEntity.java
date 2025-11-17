package com.game1.entity;

import java.io.Serializable;

public class SportsinfoEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int stuID;

	private String sportName;

	private int hoursPerWeek;

	private int gamesPlayed;

	private String onScholarship;

	private StudentEntity studentEntity;

	public int getStuID() {
		return stuID;
	}

	public void setStuID(int stuID) {
		this.stuID = stuID;
	}

	public String getSportName() {
		return sportName;
	}

	public void setSportName(String sportName) {
		this.sportName = sportName;
	}

	public int getHoursPerWeek() {
		return hoursPerWeek;
	}

	public void setHoursPerWeek(int hoursPerWeek) {
		this.hoursPerWeek = hoursPerWeek;
	}

	public int getGamesPlayed() {
		return gamesPlayed;
	}

	public void setGamesPlayed(int gamesPlayed) {
		this.gamesPlayed = gamesPlayed;
	}

	public String getOnScholarship() {
		return onScholarship;
	}

	public void setOnScholarship(String onScholarship) {
		this.onScholarship = onScholarship;
	}

	public StudentEntity getStudentEntity() {
		return studentEntity;
	}

	public void setStudentEntity(StudentEntity studentEntity) {
		this.studentEntity = studentEntity;
	}

	@Override
	public String toString() {
		return "SportsinfoEntity{" +
			(stuID != 0 ? "stuID=" + stuID + "," : "") +
			(sportName != null ? " sportName=" + sportName + "," : "") +
			(hoursPerWeek != 0 ? "hoursPerWeek=" + hoursPerWeek + "," : "") +
			(gamesPlayed != 0 ? "gamesPlayed=" + gamesPlayed + "," : "") +
			(onScholarship != null ? " onScholarship=" + onScholarship + "," : "") +
			(studentEntity != null ? " studentEntity=" + studentEntity + "," : "") +
			"}";
	}

}