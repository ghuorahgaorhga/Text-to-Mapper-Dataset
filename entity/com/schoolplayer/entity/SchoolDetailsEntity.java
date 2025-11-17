package com.schoolplayer.entity;

import java.io.Serializable;

public class SchoolDetailsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int schoolId;

	private String nickname;

	private String colors;

	private String league;

	private String clazz;

	private String division;

	private SchoolEntity schoolEntity;

	public int getSchoolId() {
		return schoolId;
	}

	public void setSchoolId(int schoolId) {
		this.schoolId = schoolId;
	}

	public String getNickname() {
		return nickname;
	}

	public void setNickname(String nickname) {
		this.nickname = nickname;
	}

	public String getColors() {
		return colors;
	}

	public void setColors(String colors) {
		this.colors = colors;
	}

	public String getLeague() {
		return league;
	}

	public void setLeague(String league) {
		this.league = league;
	}

	public String getClazz() {
		return clazz;
	}

	public void setClazz(String clazz) {
		this.clazz = clazz;
	}

	public String getDivision() {
		return division;
	}

	public void setDivision(String division) {
		this.division = division;
	}

	public SchoolEntity getSchoolEntity() {
		return schoolEntity;
	}

	public void setSchoolEntity(SchoolEntity schoolEntity) {
		this.schoolEntity = schoolEntity;
	}

	@Override
	public String toString() {
		return "SchoolDetailsEntity{" +
			(schoolId != 0 ? "schoolId=" + schoolId + "," : "") +
			(nickname != null ? " nickname=" + nickname + "," : "") +
			(colors != null ? " colors=" + colors + "," : "") +
			(league != null ? " league=" + league + "," : "") +
			(clazz != null ? " clazz=" + clazz + "," : "") +
			(division != null ? " division=" + division + "," : "") +
			(schoolEntity != null ? " schoolEntity=" + schoolEntity + "," : "") +
			"}";
	}

}