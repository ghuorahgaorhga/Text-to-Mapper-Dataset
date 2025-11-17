package com.scientist1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ScientistsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int sSN;

	private String name;

	private ArrayList<ProjectsEntity> projectsList;

	public int getSSN() {
		return sSN;
	}

	public void setSSN(int sSN) {
		this.sSN = sSN;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public ArrayList<ProjectsEntity> getProjectsList() {
		return projectsList;
	}

	public void setProjectsList(ArrayList<ProjectsEntity> projectsList) {
		this.projectsList = projectsList;
	}

	@Override
	public String toString() {
		return "ScientistsEntity{" +
			(sSN != 0 ? "sSN=" + sSN + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(projectsList != null ? " projectsList=" + projectsList + "," : "") +
			"}";
	}

}