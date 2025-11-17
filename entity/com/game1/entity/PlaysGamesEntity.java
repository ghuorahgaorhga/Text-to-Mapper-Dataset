package com.game1.entity;

import java.io.Serializable;

public class PlaysGamesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int stuID;

	private int gameID;

	private int hoursPlayed;

	private StudentEntity studentEntity;

	private VideoGamesEntity videoGamesEntity;

	public int getStuID() {
		return stuID;
	}

	public void setStuID(int stuID) {
		this.stuID = stuID;
	}

	public int getGameID() {
		return gameID;
	}

	public void setGameID(int gameID) {
		this.gameID = gameID;
	}

	public int getHoursPlayed() {
		return hoursPlayed;
	}

	public void setHoursPlayed(int hoursPlayed) {
		this.hoursPlayed = hoursPlayed;
	}

	public StudentEntity getStudentEntity() {
		return studentEntity;
	}

	public void setStudentEntity(StudentEntity studentEntity) {
		this.studentEntity = studentEntity;
	}

	public VideoGamesEntity getVideoGamesEntity() {
		return videoGamesEntity;
	}

	public void setVideoGamesEntity(VideoGamesEntity videoGamesEntity) {
		this.videoGamesEntity = videoGamesEntity;
	}

	@Override
	public String toString() {
		return "PlaysGamesEntity{" +
			(stuID != 0 ? "stuID=" + stuID + "," : "") +
			(gameID != 0 ? "gameID=" + gameID + "," : "") +
			(hoursPlayed != 0 ? "hoursPlayed=" + hoursPlayed + "," : "") +
			(studentEntity != null ? " studentEntity=" + studentEntity + "," : "") +
			(videoGamesEntity != null ? " videoGamesEntity=" + videoGamesEntity + "," : "") +
			"}";
	}

}