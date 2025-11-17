package com.scientist1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ProjectsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String code;

	private String name;

	private int hours;

	private ArrayList<ScientistsEntity> scientistsList;

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getHours() {
		return hours;
	}

	public void setHours(int hours) {
		this.hours = hours;
	}

	public ArrayList<ScientistsEntity> getScientistsList() {
		return scientistsList;
	}

	public void setScientistsList(ArrayList<ScientistsEntity> scientistsList) {
		this.scientistsList = scientistsList;
	}

	@Override
	public String toString() {
		return "ProjectsEntity{" +
			(code != null ? " code=" + code + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(hours != 0 ? "hours=" + hours + "," : "") +
			(scientistsList != null ? " scientistsList=" + scientistsList + "," : "") +
			"}";
	}

}