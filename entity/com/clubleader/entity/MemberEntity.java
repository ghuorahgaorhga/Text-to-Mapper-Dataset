package com.clubleader.entity;

import java.io.Serializable;

public class MemberEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int memberId;

	private String name;

	private String nationality;

	private int age;

	private ClubLeaderEntity clubLeaderEntity;

	public int getMemberId() {
		return memberId;
	}

	public void setMemberId(int memberId) {
		this.memberId = memberId;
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

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public ClubLeaderEntity getClubLeaderEntity() {
		return clubLeaderEntity;
	}

	public void setClubLeaderEntity(ClubLeaderEntity clubLeaderEntity) {
		this.clubLeaderEntity = clubLeaderEntity;
	}

	@Override
	public String toString() {
		return "MemberEntity{" +
			(memberId != 0 ? "memberId=" + memberId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(nationality != null ? " nationality=" + nationality + "," : "") +
			(age != 0 ? "age=" + age + "," : "") +
			(clubLeaderEntity != null ? " clubLeaderEntity=" + clubLeaderEntity + "," : "") +
			"}";
	}

}