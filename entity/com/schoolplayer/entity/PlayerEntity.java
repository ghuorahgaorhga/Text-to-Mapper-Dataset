package com.schoolplayer.entity;

import java.io.Serializable;

public class PlayerEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int playerId;

	private String player;

	private String team;

	private int age;

	private String position;

	private int schoolId;

	private SchoolEntity schoolEntity;

	public int getPlayerId() {
		return playerId;
	}

	public void setPlayerId(int playerId) {
		this.playerId = playerId;
	}

	public String getPlayer() {
		return player;
	}

	public void setPlayer(String player) {
		this.player = player;
	}

	public String getTeam() {
		return team;
	}

	public void setTeam(String team) {
		this.team = team;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getPosition() {
		return position;
	}

	public void setPosition(String position) {
		this.position = position;
	}

	public int getSchoolId() {
		return schoolId;
	}

	public void setSchoolId(int schoolId) {
		this.schoolId = schoolId;
	}

	public SchoolEntity getSchoolEntity() {
		return schoolEntity;
	}

	public void setSchoolEntity(SchoolEntity schoolEntity) {
		this.schoolEntity = schoolEntity;
	}

	@Override
	public String toString() {
		return "PlayerEntity{" +
			(playerId != 0 ? "playerId=" + playerId + "," : "") +
			(player != null ? " player=" + player + "," : "") +
			(team != null ? " team=" + team + "," : "") +
			(age != 0 ? "age=" + age + "," : "") +
			(position != null ? " position=" + position + "," : "") +
			(schoolId != 0 ? "schoolId=" + schoolId + "," : "") +
			(schoolEntity != null ? " schoolEntity=" + schoolEntity + "," : "") +
			"}";
	}

}