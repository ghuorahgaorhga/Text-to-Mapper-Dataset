package com.scientist1.entity;

import java.io.Serializable;

public class AssignedtoEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int scientist;

	private String project;

	public int getScientist() {
		return scientist;
	}

	public void setScientist(int scientist) {
		this.scientist = scientist;
	}

	public String getProject() {
		return project;
	}

	public void setProject(String project) {
		this.project = project;
	}

	@Override
	public String toString() {
		return "AssignedtoEntity{" +
			(scientist != 0 ? "scientist=" + scientist + "," : "") +
			(project != null ? " project=" + project + "," : "") +
			"}";
	}

}