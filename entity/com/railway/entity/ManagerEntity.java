package com.railway.entity;

import java.io.Serializable;

public class ManagerEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int managerId;

	private String name;

	private String country;

	private String workingYearStarts;

	private int age;

	private int level;

	private RailwayManageEntity railwayManageEntity;

	public int getManagerId() {
		return managerId;
	}

	public void setManagerId(int managerId) {
		this.managerId = managerId;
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

	public String getWorkingYearStarts() {
		return workingYearStarts;
	}

	public void setWorkingYearStarts(String workingYearStarts) {
		this.workingYearStarts = workingYearStarts;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public int getLevel() {
		return level;
	}

	public void setLevel(int level) {
		this.level = level;
	}

	public RailwayManageEntity getRailwayManageEntity() {
		return railwayManageEntity;
	}

	public void setRailwayManageEntity(RailwayManageEntity railwayManageEntity) {
		this.railwayManageEntity = railwayManageEntity;
	}

	@Override
	public String toString() {
		return "ManagerEntity{" +
			(managerId != 0 ? "managerId=" + managerId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(country != null ? " country=" + country + "," : "") +
			(workingYearStarts != null ? " workingYearStarts=" + workingYearStarts + "," : "") +
			(age != 0 ? "age=" + age + "," : "") +
			(level != 0 ? "level=" + level + "," : "") +
			(railwayManageEntity != null ? " railwayManageEntity=" + railwayManageEntity + "," : "") +
			"}";
	}

}