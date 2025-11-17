package com.districtspokesman.entity;

import java.io.Serializable;

public class SpokesmanEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int spokesmanId;

	private String name;

	private int age;

	private String speachTitle;

	private Double rankPosition;

	private Double points;

	private SpokesmanDistrictEntity spokesmanDistrictEntity;

	public int getSpokesmanId() {
		return spokesmanId;
	}

	public void setSpokesmanId(int spokesmanId) {
		this.spokesmanId = spokesmanId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getSpeachTitle() {
		return speachTitle;
	}

	public void setSpeachTitle(String speachTitle) {
		this.speachTitle = speachTitle;
	}

	public Double getRankPosition() {
		return rankPosition;
	}

	public void setRankPosition(Double rankPosition) {
		this.rankPosition = rankPosition;
	}

	public Double getPoints() {
		return points;
	}

	public void setPoints(Double points) {
		this.points = points;
	}

	public SpokesmanDistrictEntity getSpokesmanDistrictEntity() {
		return spokesmanDistrictEntity;
	}

	public void setSpokesmanDistrictEntity(SpokesmanDistrictEntity spokesmanDistrictEntity) {
		this.spokesmanDistrictEntity = spokesmanDistrictEntity;
	}

	@Override
	public String toString() {
		return "SpokesmanEntity{" +
			(spokesmanId != 0 ? "spokesmanId=" + spokesmanId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(age != 0 ? "age=" + age + "," : "") +
			(speachTitle != null ? " speachTitle=" + speachTitle + "," : "") +
			(rankPosition != null ? " rankPosition=" + rankPosition + "," : "") +
			(points != null ? " points=" + points + "," : "") +
			(spokesmanDistrictEntity != null ? " spokesmanDistrictEntity=" + spokesmanDistrictEntity + "," : "") +
			"}";
	}

}