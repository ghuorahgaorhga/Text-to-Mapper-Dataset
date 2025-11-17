package com.network1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class HighschoolerEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int iD;

	private String name;

	private int grade;

	private ArrayList<HighschoolerEntity> highschoolerList;

	public int getID() {
		return iD;
	}

	public void setID(int iD) {
		this.iD = iD;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getGrade() {
		return grade;
	}

	public void setGrade(int grade) {
		this.grade = grade;
	}

	public ArrayList<HighschoolerEntity> getHighschoolerList() {
		return highschoolerList;
	}

	public void setHighschoolerList(ArrayList<HighschoolerEntity> highschoolerList) {
		this.highschoolerList = highschoolerList;
	}

	@Override
	public String toString() {
		return "HighschoolerEntity{" +
			(iD != 0 ? "iD=" + iD + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(grade != 0 ? "grade=" + grade + "," : "") +
			(highschoolerList != null ? " highschoolerList=" + highschoolerList + "," : "") +
			"}";
	}

}