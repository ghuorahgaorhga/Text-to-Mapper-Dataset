package com.climbing.entity;

import java.io.Serializable;

public class ClimberEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int climberId;

	private String name;

	private String country;

	private String time;

	private Double points;

	private int mountainId;

	private MountainEntity mountainEntity;

	public int getClimberId() {
		return climberId;
	}

	public void setClimberId(int climberId) {
		this.climberId = climberId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public String getTime() {
		return time;
	}

	public void setTime(String time) {
		this.time = time;
	}

	public Double getPoints() {
		return points;
	}

	public void setPoints(Double points) {
		this.points = points;
	}

	public int getMountainId() {
		return mountainId;
	}

	public void setMountainId(int mountainId) {
		this.mountainId = mountainId;
	}

	public MountainEntity getMountainEntity() {
		return mountainEntity;
	}

	public void setMountainEntity(MountainEntity mountainEntity) {
		this.mountainEntity = mountainEntity;
	}

	@Override
	public String toString() {
		return "ClimberEntity{" +
			(climberId != 0 ? "climberId=" + climberId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(country != null ? " country=" + country + "," : "") +
			(time != null ? " time=" + time + "," : "") +
			(points != null ? " points=" + points + "," : "") +
			(mountainId != 0 ? "mountainId=" + mountainId + "," : "") +
			(mountainEntity != null ? " mountainEntity=" + mountainEntity + "," : "") +
			"}";
	}

}