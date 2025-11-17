package com.club1.entity;

import java.io.Serializable;

public class MemberOfClubEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int stuID;

	private int clubID;

	private String position;

	private ClubEntity clubEntity;

	private StudentEntity studentEntity;

	public int getStuID() {
		return stuID;
	}

	public void setStuID(int stuID) {
		this.stuID = stuID;
	}

	public int getClubID() {
		return clubID;
	}

	public void setClubID(int clubID) {
		this.clubID = clubID;
	}

	public String getPosition() {
		return position;
	}

	public void setPosition(String position) {
		this.position = position;
	}

	public ClubEntity getClubEntity() {
		return clubEntity;
	}

	public void setClubEntity(ClubEntity clubEntity) {
		this.clubEntity = clubEntity;
	}

	public StudentEntity getStudentEntity() {
		return studentEntity;
	}

	public void setStudentEntity(StudentEntity studentEntity) {
		this.studentEntity = studentEntity;
	}

	@Override
	public String toString() {
		return "MemberOfClubEntity{" +
			(stuID != 0 ? "stuID=" + stuID + "," : "") +
			(clubID != 0 ? "clubID=" + clubID + "," : "") +
			(position != null ? " position=" + position + "," : "") +
			(clubEntity != null ? " clubEntity=" + clubEntity + "," : "") +
			(studentEntity != null ? " studentEntity=" + studentEntity + "," : "") +
			"}";
	}

}